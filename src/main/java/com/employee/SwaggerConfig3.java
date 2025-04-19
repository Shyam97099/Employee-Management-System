package com.employee;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig3 {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                .title("Employee Management System")
                        .version("1.0")
                        .description("This is basic Employee Management System backend Rest API")
                        .contact(new Contact()
                                .name("EMS")
                                .email("shyamkumarsharma069@gmail.com")
                                .url("https://github.com/shyam/employee-management-system"))
                        .license(new License()
                        .name("EMS")));

    }
}
