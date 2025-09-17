package com.cybersoft.demospringboot10.controller;

import com.cybersoft.demospringboot10.entity.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 *  anotation Dùng để khai báo cho SpringBoot biết đây là nơi khai báo đường dẫn và trả về lại giao diện.
 *  @Controller: Khai báo cho SpringBoot biết đây là nơi khai báo đường dẫn, trả về lại giao diện người dùng file (HTML)
 *  @ResponseBody: khai báo cho SpringBoot biết đây là nơi khai báo đường dẫn và trả về dữ liệu (json , xml)
 *  @RestController: khai báo cho SpringBoot biết đây là nơi khai báo đường dẫn và trả về dữ liệu (json , xml)
 *
 * @RequestMapping : Khai báo đường dẫn
 */

@RestController
@RequestMapping("/hello")
public class HelloController {

    private final User user;
    public HelloController(User user) {
        this.user = user;

    }
    @GetMapping //Hello
    public String hello(){
        return "Hello Spring Boot 10 " + user.getFirstName();

    }
    @GetMapping("/bc10") //"/hello/bc10"
    public String helloBC(){
        return "Hello BC 10";
    }
}
