package presentation;

import metier.Gestion;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class InstanciationDynamique {

    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("SpringConfig.xml");

        Gestion gestion = (Gestion) context.getBean("gestion");

        System.out.println(gestion.calcul());
    }

}
