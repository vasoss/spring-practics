package vasos.dev;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import vasos.dev.component.AppLogger;
import vasos.dev.config.AppConfig;
import vasos.dev.context.OperationContext;

public class LifecyclePlaygroundApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        AppLogger logger1 = context.getBean(AppLogger.class);
        AppLogger logger2 = context.getBean(AppLogger.class);
        System.out.println("logger1 == logger2 ? " + (logger1 == logger2));

        OperationContext ctx1 = context.getBean(OperationContext.class);
        OperationContext ctx2 = context.getBean(OperationContext.class);
        OperationContext ctx3 = context.getBean(OperationContext.class);
        System.out.println("ctx1 == ctx2 ? " + (ctx1 == ctx2));

        context.close();
    }
}

//Собери маленький проект на Spring Core и сделай 2 бина:
//
//AppLogger (singleton)
//OperationContext (prototype)
//Оба должны иметь:
//
//конструктор с логом
//метод init() с @PostConstruct и логом
//метод shutdown() с @PreDestroy и логом
//
//План
//
//
//Создай конфигурацию AppConfig с двумя @Bean
//
//AppLogger без scope (singleton по умолчанию)
//OperationContext с @Scope("prototype")
//Создай main, который:
//
//поднимает контекст
//2 раза запрашивает AppLogger и печатает logger1 == logger2
//3 раза запрашивает OperationContext и печатает ctx1 == ctx2
//закрывает контекст через context.close()
//Запусти и посмотри логи
//
//убедись, что @PreDestroy сработал у singleton
//убедись, что @PreDestroy НЕ сработал у prototype
//Переключи OperationContext на singleton  и повтори
//
//сравни, что изменилось в логах при закрытии контекста
