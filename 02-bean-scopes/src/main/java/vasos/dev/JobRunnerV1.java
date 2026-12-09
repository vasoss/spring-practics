package vasos.dev;

import org.springframework.stereotype.Component;

@Component
public class JobRunnerV1 {

    private final TaskContext taskContext;

    public JobRunnerV1(TaskContext taskContext){
        this.taskContext = taskContext;
    }

    public void runOnce(){
        System.out.println(taskContext.getId());
    }

}
