package vasos.dev.сomponent;
//GreetingPrinterField получает GreetingService через поле с @Autowired

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import vasos.dev.service.GreetingService;

@Component
public class GreetingPrinterField {

    @Autowired
    private GreetingService greetingService;

    public void print(String name){
        System.out.println(greetingService.greet(name));
    }
}
