package org.crpt.tasks.durka.services;

import io.kubernetes.client.PodLogs;
import io.kubernetes.client.openapi.ApiClient;
import io.kubernetes.client.openapi.ApiException;
import io.kubernetes.client.openapi.Configuration;
import io.kubernetes.client.openapi.apis.AppsV1Api;
import io.kubernetes.client.openapi.apis.CoreApi;
import io.kubernetes.client.openapi.apis.CoreV1Api;
import io.kubernetes.client.openapi.models.V1Deployment;
import io.kubernetes.client.openapi.models.V1Pod;
import io.kubernetes.client.openapi.models.V1Scale;
import io.kubernetes.client.openapi.models.V1ScaleSpec;
import io.kubernetes.client.util.ClientBuilder;
import io.kubernetes.client.util.KubeConfig;
import io.kubernetes.client.util.Streams;
import org.crpt.tasks.durka.configs.LogsConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.*;

@Service
public class LogsService {
    LogsConfig logsConfig = new LogsConfig();

    @Value("${jira.logPath}")
    String logPath;

    @Value("${logs.namespace}")
    String namespace;

    @Value("${logs.component}")
    String component;

    @Value("${logs.limit}")
    int limit;

    @Value("${logs.lines}")
    int lines;



   public void getLogs(){
        ApiClient apiClient = logsConfig.getClient();



       CoreV1Api coreV1Api = new CoreV1Api(apiClient);

       V1Pod pod  = null;


       try {
           pod = coreV1Api
                   .listNamespacedPod(namespace,"true",null,null,null,"app="+component,50,null,null,30,false)
                   .getItems()
                   .get(0); //TODO переменка
           String log =
                   coreV1Api.readNamespacedPodLog(
                           pod.getMetadata().getName(),pod.getMetadata().getNamespace(),null,false,true,limit,null,null,null,lines,true);

           PrintWriter pw = new PrintWriter(logPath);
           pw.println(log);
           pw.close();

       } catch (Exception e) {
           e.printStackTrace();
       }

   }

   public void scaleHbaseArchiveCis(String name, int replicas) throws ApiException {
       ApiClient apiClient = logsConfig.getClient();
       AppsV1Api api = new AppsV1Api(apiClient);
       V1Deployment deployment = api.readNamespacedDeployment(name,"rtng-prod01","yes");
       V1Scale scale = new V1Scale();
       scale.setMetadata(deployment.getMetadata());



       V1ScaleSpec spec = new V1ScaleSpec();
       spec.setReplicas(replicas);
       scale.setSpec(spec);

       api.replaceNamespacedDeploymentScale(name,"rtng-prod01",scale,"true",null,null,null);



   }



}
