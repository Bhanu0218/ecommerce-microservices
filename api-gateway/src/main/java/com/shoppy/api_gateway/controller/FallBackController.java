package com.shoppy.api_gateway.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class FallBackController {

    @RequestMapping("/api/v1/contact-support")
    public Mono<String> getContactSupport() {
        return Mono.just("An error occurred, please contact the support team!");
    }
}
