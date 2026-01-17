package com.heilan;

@SpringBootApplication(scanBasePackages = {"com.heilan.commons"})
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(HeilanHttpSDKApplication.class, args);
    }
}

