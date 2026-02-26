package Victor_Bank;

import Victor_Bank.config.SpringConfig;
import Victor_Bank.ui.Homepage;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(SpringConfig.class);

        Homepage homepage = context.getBean(Homepage.class);

        Scanner scanner = new Scanner(System.in);
        homepage.showMenu(scanner);

        scanner.close();
        context.close();
    }
}
