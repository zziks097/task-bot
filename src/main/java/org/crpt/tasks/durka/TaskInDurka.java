package org.crpt.tasks.durka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class TaskInDurka {
    public static void main(String[] args) {
        SpringApplication.run(TaskInDurka.class, args);
    }
}
