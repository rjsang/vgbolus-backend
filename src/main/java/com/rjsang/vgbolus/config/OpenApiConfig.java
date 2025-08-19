package com.rjsang.vgbolus.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI vgbolusOpenAPI() {
        Server devServer = new Server();
        devServer.setUrl("http://localhost:8080");
        devServer.setDescription("Development server");

        Server prodServer = new Server();
        prodServer.setUrl("https://api.vgbolus.com");
        prodServer.setDescription("Production server");

        Contact contact = new Contact();
        contact.setEmail("support@vgbolus.com");
        contact.setName("VgBolus API Support");

        License mitLicense = new License()
                .name("MIT License")
                .url("https://opensource.org/licenses/MIT");

        Info info = new Info()
                .title("VgBolus Insulin Calculation API")
                .version("1.0.0")
                .contact(contact)
                .description("""
                        API for calculating insulin bolus recommendations based on carbohydrate, protein, and fat content.
                        
                        **⚠️ Medical Disclaimer:** This API is for educational and demonstration purposes only. 
                        Do not use for actual medical decisions. Always consult healthcare professionals for insulin dosing.
                        
                        ## Available Methods
                        
                        ### Method A (Dual Bolus)
                        - **Use case:** High fat (>40g) and high protein (>25g) meals
                        - **Algorithm:** Increases carb equivalent by 32.5%, delivers 50% upfront and 50% extended over 2.5 hours
                        - **Source:** [Diabetes Educators Calgary](https://www.diabeteseducatorscalgary.ca/medications/insulin/insulin-for-protein-and-fat.html)
                        
                        ### Warsaw Method
                        - **Use case:** General protein/fat calculation for insulin pumps
                        - **Algorithm:** Normal carb bolus + extended bolus based on (protein + fat calories) ÷ 10
                        - **Duration:** 3-8 hours based on protein/fat carb equivalent
                        - **Source:** [Diabetes Educators Calgary](https://www.diabeteseducatorscalgary.ca/medications/insulin/insulin-for-protein-and-fat.html)
                        """)
                .license(mitLicense);

        return new OpenAPI()
                .info(info)
                .servers(List.of(devServer, prodServer));
    }
}