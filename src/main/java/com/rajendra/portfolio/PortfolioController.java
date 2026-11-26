
package com.rajendra.portfolio;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PortfolioController {

    @GetMapping("/api/portfolio")
    public String getPortfolio() {
        return "Welcome to Rajendra's Portfolio!";
    }
}
