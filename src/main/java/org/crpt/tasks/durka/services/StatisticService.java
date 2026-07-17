package org.crpt.tasks.durka.services;

import org.bouncycastle.cert.ocsp.Req;
import org.crpt.tasks.durka.dto.StatisticDto;
import org.crpt.tasks.durka.feign.EsFeign;
import org.crpt.tasks.durka.feign.requests.RequestDto;
import org.crpt.tasks.durka.feign.requests.es.BoolDto;
import org.crpt.tasks.durka.feign.requests.es.MustDto;
import org.crpt.tasks.durka.feign.requests.es.PgDto;
import org.crpt.tasks.durka.feign.requests.es.TermDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StatisticService {

    @Autowired
    private EsFeign esApi;

    public StatisticDto getStatistic(){
        StatisticDto statisticDto = new StatisticDto();
        statisticDto.setLp(esApi.getCountByGroup(generateRequestBody("1")).getCount());
        statisticDto.setShoes(esApi.getCountByGroup(generateRequestBody("2")).getCount());
        statisticDto.setTobacco(esApi.getCountByGroup(generateRequestBody("3")).getCount());
        statisticDto.setPerfumery(esApi.getCountByGroup(generateRequestBody("4")).getCount());
        statisticDto.setTires(esApi.getCountByGroup(generateRequestBody("5")).getCount());
        statisticDto.setTires(esApi.getCountByGroup(generateRequestBody("5")).getCount());
        statisticDto.setElectronics(esApi.getCountByGroup(generateRequestBody("6")).getCount());
        statisticDto.setPharma(esApi.getCountByGroup(generateRequestBody("7")).getCount());
        statisticDto.setMilk(esApi.getCountByGroup(generateRequestBody("8")).getCount());
        statisticDto.setBicycle(esApi.getCountByGroup(generateRequestBody("9")).getCount());
        statisticDto.setWheelchairs(esApi.getCountByGroup(generateRequestBody("10")).getCount());
        statisticDto.setAlcohol(esApi.getCountByGroup(generateRequestBody("11")).getCount());
        statisticDto.setOtp(esApi.getCountByGroup(generateRequestBody("12")).getCount());
        statisticDto.setWater(esApi.getCountByGroup(generateRequestBody("13")).getCount());
        statisticDto.setFurs(esApi.getCountByGroup(generateRequestBody("14")).getCount());
        statisticDto.setBeer(esApi.getCountByGroup(generateRequestBody("15")).getCount());
        statisticDto.setNcp(esApi.getCountByGroup(generateRequestBody("16")).getCount());
        statisticDto.setBio(esApi.getCountByGroup(generateRequestBody("17")).getCount());
        statisticDto.setAppliances(esApi.getCountByGroup(generateRequestBody("18")).getCount());
        statisticDto.setAntiseptic(esApi.getCountByGroup(generateRequestBody("19")).getCount());
        statisticDto.setPetfood(esApi.getCountByGroup(generateRequestBody("20")).getCount());
        statisticDto.setSeafood(esApi.getCountByGroup(generateRequestBody("21")).getCount());
        statisticDto.setNabeer(esApi.getCountByGroup(generateRequestBody("22")).getCount());
        statisticDto.setSoftdrinks(esApi.getCountByGroup(generateRequestBody("23")).getCount());
        statisticDto.setVegs(esApi.getCountByGroup(generateRequestBody("24")).getCount());
        statisticDto.setMeat(esApi.getCountByGroup(generateRequestBody("25")).getCount());
        statisticDto.setVetpharma(esApi.getCountByGroup(generateRequestBody("26")).getCount());
        statisticDto.setToys(esApi.getCountByGroup(generateRequestBody("27")).getCount());
        statisticDto.setRadio(esApi.getCountByGroup(generateRequestBody("28")).getCount());
        statisticDto.setTitan(esApi.getCountByGroup(generateRequestBody("31")).getCount());
        statisticDto.setConserve(esApi.getCountByGroup(generateRequestBody("32")).getCount());
        statisticDto.setVegetableoi(esApi.getCountByGroup(generateRequestBody("33")).getCount());
        statisticDto.setOpticfiber(esApi.getCountByGroup(generateRequestBody("34")).getCount());
        statisticDto.setChemistry(esApi.getCountByGroup(generateRequestBody("35")).getCount());
        statisticDto.setBooks(esApi.getCountByGroup(generateRequestBody("36")).getCount());
        statisticDto.setGrocery(esApi.getCountByGroup(generateRequestBody("37")).getCount());
        statisticDto.setPharmaraw(esApi.getCountByGroup(generateRequestBody("38")).getCount());
        statisticDto.setConstruction(esApi.getCountByGroup(generateRequestBody("39")).getCount());
        statisticDto.setFire(esApi.getCountByGroup(generateRequestBody("40")).getCount());
        statisticDto.setHeater(esApi.getCountByGroup(generateRequestBody("41")).getCount());
        statisticDto.setCableraw(esApi.getCountByGroup(generateRequestBody("42")).getCount());
        statisticDto.setPolymerrow(esApi.getCountByGroup(generateRequestBody("44")).getCount());
        statisticDto.setLaptops(esApi.getCountByGroup(generateRequestBody("29")).getCount());
        statisticDto.setTelephones(esApi.getCountByGroup(generateRequestBody("30")).getCount());
        statisticDto.setFluidsauto(esApi.getCountByGroup(generateRequestBody("43")).getCount());
        return statisticDto;
    }

    private RequestDto generateRequestBody(String pg) {
        TermDto termDto = new TermDto(
                new PgDto(pg)
        );
        ArrayList<TermDto> termDtos = new ArrayList<>();
        termDtos.add(termDto);
        return new RequestDto(
                new BoolDto(
                        new MustDto(
                                termDtos
                        )
                )
        );
    }
}
