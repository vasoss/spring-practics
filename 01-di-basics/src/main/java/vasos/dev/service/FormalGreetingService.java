package vasos.dev.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class FormalGreetingService implements GreetingService {

    @Override
    public String greet(String name){
        return "Hello " + name;
    }
}
