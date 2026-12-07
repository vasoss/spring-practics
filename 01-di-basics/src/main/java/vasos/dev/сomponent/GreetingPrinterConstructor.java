package vasos.dev.сomponent;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import vasos.dev.service.GreetingService;

@Component
public class GreetingPrinterConstructor {

    private final GreetingService greetingService;

    @Autowired
    public GreetingPrinterConstructor(
            @Qualifier("friendlyGreetingService") GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    public void print(String name){
        System.out.println(greetingService.greet(name));
    }
}
