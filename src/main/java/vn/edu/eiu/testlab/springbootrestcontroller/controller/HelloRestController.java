package vn.edu.eiu.testlab.springbootrestcontroller.controller;

import org.springframework.web.bind.annotation.*;
/**
 * @RestController là kết hợp của @Controller và @ResponseBody. Đánh dấu class là một RESTful Controller làm nhiệm vụ lắng nghe các yêu cầu từ client và trả về dữ liệu dạng XML hoặc JSON thông qua @ResponseBody.
 * @RequestMapping: Ánh xạ các request đến một phương thức cụ thể trong class. Có 2 nơi đặt:
 * 1. Trên tên class: để xác định tiền tố đường dẫn chung cho tất cả các phương thức trong class,
 * 2. Trên phương thức để xác định đường dẫn được request, phương thức truy cập (GET, POST, PUT, ...), và được thay thế bằng @GetMapping, @PostMapping,... */

@RestController
@RequestMapping("/api")
public class HelloRestController {

    //@RequestMapping(value = "/hello", method = RequestMethod.GET)
    @GetMapping("hello")
    public String hello(){
        return "hello";
    }

    @GetMapping("xinchao")
    public String xinchao(){
        return "xinchao";
    }

    @PostMapping("konichiwa")
    public String konichiwa(){
        return "konichiwa";
    }
}
