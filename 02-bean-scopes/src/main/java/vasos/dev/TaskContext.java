package vasos.dev;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import java.util.concurrent.ThreadLocalRandom;

@Component
@Scope("prototype")
public class TaskContext {

    private final int id = ThreadLocalRandom.current().nextInt();

    public int getId() {
        return id;
    }
}
