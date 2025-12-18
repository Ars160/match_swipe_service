package com.example.swipe.util;

import org.springframework.stereotype.Component;

@Component
public class RoutingKeyResolver {

    public String resolveCity(String city) {
        return "swipe.city." + city.toLowerCase();
    }

    public String resolveCountry(String country) {
        return "swipe.country." + country.toLowerCase();
    }

    public String resolveCis() {
        return "swipe.region.cis";
    }
}

