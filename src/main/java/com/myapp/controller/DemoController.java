package com.myapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo/v1")
public class DemoController {

    @GetMapping("/get-hello")
    public ResponseEntity<String> getHello(){
        return new ResponseEntity<String>("hello, Welcome to demo application...!!!!", HttpStatus.OK);
    }
}
