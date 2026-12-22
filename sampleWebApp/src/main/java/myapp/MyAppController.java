package myapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyAppController {

    @GetMapping("/api/health")
    public String health() {
        return "DeployX API is running!";
    }
}
