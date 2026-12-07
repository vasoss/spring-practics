package vasos.dev;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import vasos.dev.сomponent.GreetingPrinterConstructor;
import vasos.dev.сomponent.GreetingPrinterField;
import vasos.dev.сomponent.GreetingPrinterSetter;
import vasos.dev.configuration.AppConfiguration;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfiguration.class);

        context.getBean(GreetingPrinterConstructor.class).print("Ivan");
        context.getBean(GreetingPrinterField.class).print("Ivan");
        context.getBean(GreetingPrinterSetter.class).print("Ivan");

    }
}


//Закрепить три способа DI и научиться решать конфликт двух реализаций интерфейса через @Primary и @Qualifier.
//
//Постановка
//Нужно сделать маленькое приложение на Spring Core, которое печатает приветствие в консоль.
// У тебя будет интерфейс сервиса приветствия, две реализации, и три класса, которые используют сервис
// тремя способами DI.
//
//Шаги
//Создай интерфейс GreetingService с методом String greet(String name)
//
//Создай две реализации GreetingService
//
//FriendlyGreetingService возвращает дружелюбное приветствие
//FormalGreetingService возвращает формальное приветствие
//Создай три класса, которые печатают приветствие в консоль
//
//GreetingPrinterConstructor получает GreetingService через конструктор
//GreetingPrinterField получает GreetingService через поле с @Autowired
//GreetingPrinterSetter получает GreetingService через сеттер
//Создай Java конфигурацию Spring Core
//
//Сделай класс с @Configuration
//Подключи @ComponentScan на пакет, где лежат компоненты
//Подними контекст через AnnotationConfigApplicationContext, достань из контекста каждый принтер
// и вызови метод print("Pasha")
//
//Разрули конфликт двух реализаций GreetingService
//
//Один раз реши через @Primary на одной реализации
//Один раз реши через @Qualifier в точке внедрения в одном из принтеров
