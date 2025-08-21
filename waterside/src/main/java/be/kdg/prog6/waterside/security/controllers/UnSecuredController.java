package be.kdg.prog6.waterside.security.controllers;

import be.kdg.prog6.waterside.security.messages.UnsecuredMessage;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("watersideUnSecuredController")
@RequestMapping("/waterside")
public class UnSecuredController {

    @GetMapping("/unsecured")
    public UnsecuredMessage getUnsecured(){
        return new UnsecuredMessage();
    }

}
