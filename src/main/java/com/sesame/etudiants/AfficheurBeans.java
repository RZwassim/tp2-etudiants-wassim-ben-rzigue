package com.sesame.etudiants;

import java.util.Arrays;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class AfficheurBeans implements CommandLineRunner {

    private final ApplicationContext applicationContext;

    public AfficheurBeans(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    @Override
    public void run(String... args) {
        Arrays.stream(applicationContext.getBeanDefinitionNames())
                .filter(nom -> nom.contains("etudiant"))
                .forEach(System.out::println);
    }
}
