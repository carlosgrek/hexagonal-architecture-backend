package be.kdg.prog6.landside.security.controllers;

import be.kdg.prog6.landside.security.messages.UnsecuredMessage;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("landsideUnSecuredController")
@RequestMapping("/landside")
public class UnSecuredController {

    @GetMapping("/unsecured")
    public UnsecuredMessage getUnsecured() {
        return new UnsecuredMessage();
    }

}
