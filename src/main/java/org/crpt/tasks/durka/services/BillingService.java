package org.crpt.tasks.durka.services;

import lombok.extern.slf4j.Slf4j;
import org.crpt.tasks.durka.dto.BilingResponseDto;
import org.crpt.tasks.durka.feign.BillingFeign;
import org.crpt.tasks.durka.feign.EsFeign;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class BillingService {

    @Autowired
    private BillingFeign billingApi;

    public Map<Integer,String> syncInOnyma(Long contractId) {
        Map<Integer,String> resp = new HashMap<>();
        try {

            BilingResponseDto bilingResponseDto = billingApi.forceSync(contractId);

            log.info("От билинга получили ответ " + bilingResponseDto.getCode() + " " + bilingResponseDto.getDescription() + " по лицевому счету " + contractId);
            if (bilingResponseDto.getCode() == 0 & bilingResponseDto.getDescription().equals("Ok")){
                resp.put(0,bilingResponseDto.getDescription());
            } else {
                resp.put(null,bilingResponseDto.getDescription());
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            resp.put(null,e.getMessage());

        }

        return resp;
    }
}
