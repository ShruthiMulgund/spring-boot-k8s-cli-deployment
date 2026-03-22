package com.example.k8s_deployment.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String printHelloWorldUponSuccessfulDeploymentToKubernetes() {
        return "Successfully deployed on Kubernetes!!!";
    }
}
