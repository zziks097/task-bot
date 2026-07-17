package org.crpt.tasks.durka.feign;

import org.crpt.tasks.durka.configs.FeignConfig;
import org.crpt.tasks.durka.feign.requests.RequestDto;
import org.crpt.tasks.durka.feign.requests.ResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@FeignClient(value = "Statistic", url="http://elissa01.prod01.gismt.crpt.tech:9200/",configuration = FeignConfig.class)
public interface EsFeign {

    @RequestMapping(method = RequestMethod.POST, value = "codes-ra-v3*/_count", produces = "application/json")
    ResponseDto getCountByGroup(RequestDto requestDto);
}
