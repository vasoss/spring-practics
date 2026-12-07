package vasos.dev.service;

import org.springframework.stereotype.Service;

@Service
//@Primary
public class FriendlyGreetingService implements GreetingService {

    @Override
    public String greet(String name){
        return "Hi dear " + name;
    }

}