package vn.edu.eiu.testlab.springbootrestcontroller;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** @SpringBootApplication bao hàm:
 * 1. @Configuration
 * 2. @ComponentScan: quét và tạo những class có khai báo: @Component, @Service, @Repository, @RestController, @Controller, @EnableAutoConfiguration (tự tạo và thiết lập  cấu hình: Hibernate/JPA, Tomcat, MVC,...
 * */

@SpringBootApplication
public class SpringBootRestcontrollerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootRestcontrollerApplication.class, args);
    }

}
