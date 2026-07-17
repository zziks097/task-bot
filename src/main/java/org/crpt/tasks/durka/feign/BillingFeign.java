package org.crpt.tasks.durka.feign;

import org.crpt.tasks.durka.configs.BillingFeignConfig;
import org.crpt.tasks.durka.dto.BilingResponseDto;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@FeignClient(value = "Billing", url="https://billing.prod01.rtng.crpt.tech",configuration = BillingFeignConfig.class)
public interface BillingFeign {


    @RequestMapping(method = RequestMethod.POST, value = "/api/v1/contracts/{contractId}/sync", produces = "application/json")
    BilingResponseDto forceSync(@PathVariable Long contractId);
}
