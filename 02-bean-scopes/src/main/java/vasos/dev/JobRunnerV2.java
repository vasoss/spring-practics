package vasos.dev;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Component;
//Во второй версии JobRunner внедри ObjectProvider<TaskContext> и внутри runOnce() получай новый TaskContext через getObject()
@Component
public class JobRunnerV2 {

    private final ObjectProvider<TaskContext> objectProvider;

    public JobRunnerV2(ObjectProvider<TaskContext> objectProvider){
        this.objectProvider = objectProvider;
    }

    public void runOnce() {
        System.out.println(objectProvider.getObject().getId());
    }

}