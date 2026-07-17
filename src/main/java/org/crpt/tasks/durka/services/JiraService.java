package org.crpt.tasks.durka.services;

import com.atlassian.jira.rest.client.api.IssueRestClient;
import com.atlassian.jira.rest.client.api.JiraRestClient;
import com.atlassian.jira.rest.client.api.domain.*;
import com.atlassian.jira.rest.client.api.domain.input.ComplexIssueInputFieldValue;
import com.atlassian.jira.rest.client.api.domain.input.FieldInput;
import com.atlassian.jira.rest.client.api.domain.input.IssueInput;
import com.atlassian.jira.rest.client.api.domain.input.IssueInputBuilder;
import com.atlassian.jira.rest.client.internal.async.AsynchronousJiraRestClientFactory;
import com.atlassian.util.concurrent.Promise;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.crpt.tasks.durka.configs.JiraConfig;
import org.crpt.tasks.durka.dto.AlertDto;
import org.crpt.tasks.durka.dto.FulllDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import javax.management.Query;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@Service
@RequiredArgsConstructor
@Slf4j
public class JiraService  {

    @Autowired    
    JiraConfig jiraConfig;

    @Autowired
    SheetsService sheetsService;

    @Value("${jira.logPath}")
    String logPath;

    Map<String, String> allNicks = new HashMap<>(){{
        put("m.shivykin", "@Mishgan72");
        put("k.dzhigante", "@kdgigante");
        put("v.eliseev", "@CaptainJaack");
        put("d.khindy", "@di1emma");
    }};




    private URI getJiraUri() {
        return URI.create(jiraConfig.getUrl());
    }

    private JiraRestClient getJiraRestClient() {
        return new AsynchronousJiraRestClientFactory()
                .createWithBasicHttpAuthentication(
                        getJiraUri(),
                        jiraConfig.getUsername(),
                        jiraConfig.getPassword()
                );
    }



    public FulllDto createIssue(AlertDto alertDto) throws GeneralSecurityException, IOException {
//        File file = new File(logPath);
        String username =sheetsService.getUsername();
        JiraRestClient jiraRestClient = getJiraRestClient();
        IssueRestClient issueRestClient = jiraRestClient.getIssueClient();
        IssueInputBuilder issueInputBuilder = new IssueInputBuilder();
        issueInputBuilder.setAssigneeName(username);
        issueInputBuilder.setSummary(generateSummary(alertDto));
        issueInputBuilder.setProjectKey(jiraConfig.getProjectKey());
        issueInputBuilder.setPriorityId(3L);
        issueInputBuilder.setDescription(generateDescription(alertDto));
        issueInputBuilder.setIssueTypeId(new Long(jiraConfig.getTypeId()));
        log.info("Алерт по стенду " + alertDto.getLabels().getLandscape());
        if (alertDto.getLabels().getLandscape().contains("sandbox01")){

            issueInputBuilder.setFieldValue("customfield_11612", new CustomFieldOption(14201L, null, "Sandbox", null, null));
        } else {
            issueInputBuilder.setFieldValue("customfield_11612", new CustomFieldOption(14202L, null, "Prod", null, null));
        }
       issueInputBuilder.setFieldValue("customfield_12705", new CustomFieldOption(14208L, null, "Ядро", null, null));
       issueInputBuilder.setFieldValue("customfield_14200", new CustomFieldOption(14218L, null, "Процессинг", null, null));

        IssueInput issueInput = issueInputBuilder.build();
        BasicIssue issue = issueRestClient.createIssue(issueInput).claim();
        log.info("Создана задача" + issue.getKey());
//        issueRestClient.addAttachments(
//                issueRestClient.getIssue(issue.getKey()).claim().getAttachmentsUri(), file
//        ).claim();
        FulllDto fulllDto = new FulllDto();
        fulllDto.setUsername(username);
        fulllDto.setNickname(allNicks.get(username));
        fulllDto.setJirakey(issue.getKey());
        fulllDto.setDescription(generateDescription(alertDto));
        fulllDto.setSummary(generateSummary(alertDto));

       return fulllDto;

    }


    public boolean checkOpenTasks(String summary) {
        JiraRestClient restClient = getJiraRestClient();
        boolean TaskExist = false;
        Promise<SearchResult> result = restClient.getSearchClient().searchJql("project = GISMTOPS AND summary ~ ALERT AND resolution is EMPTY AND cf[12812] is EMPTY and creator = tlgrbot and type = bug");
        for (Issue issue : result.claim().getIssues()){
            if (issue.getSummary().equals(summary)){
                TaskExist = true;
            }
        }
        return TaskExist;

    }

    private String generateSummary(AlertDto alertDto) {
        String alertDate = alertDto.getStartsAt();
        alertDate = alertDate.substring(0,19);
        return "[ALERT] " + alertDto.getLabels().getAlertname() + " " + alertDate;
    }

    private String generateDescription(AlertDto alertDto) {
       return  "На стенде " + alertDto.getLabels().getLandscape() + " " + alertDto.getAnnotations().getDescription();
    }




}
