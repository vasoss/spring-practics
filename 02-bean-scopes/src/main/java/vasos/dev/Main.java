package vasos.dev;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("vasos.dev");


        JobRunnerV1 jobRunnerV1 = context.getBean(JobRunnerV1.class);
        jobRunnerV1.runOnce();
        jobRunnerV1.runOnce();
        jobRunnerV1.runOnce();

        JobRunnerV2 jobRunnerV2 = context.getBean(JobRunnerV2.class);
        jobRunnerV2.runOnce();
        jobRunnerV2.runOnce();
        jobRunnerV2.runOnce();


    }
}

//Создай бин TaskContext, внутри которого есть уникальный id
//Сделай TaskContext prototype scope
//Создай singleton бин JobRunner, у которого есть метод runOnce()
//В первой версии JobRunner внедри TaskContext напрямую через конструктор и выведи id в runOnce()
//В main() вызови runOnce() несколько раз и проверь, меняется ли id
//Во второй версии JobRunner внедри ObjectProvider<TaskContext> и внутри runOnce() получай новый TaskContext через getObject()
//Снова вызови runOnce() несколько раз и проверь, меняется ли id