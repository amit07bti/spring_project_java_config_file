package com.edusol;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import resources.SpringConfigFile;

public class Main {
    public static void main(String[] args) {


        ApplicationContext context= new AnnotationConfigApplicationContext(SpringConfigFile.class);

//        Student std= (Student) context.getBean("stdId");
//        std.display();

        Student std= context.getBean(Student.class);
        std.display();
    }
}


//1.   spring-beans-xxx.jar
//2.   spring-core-xxx.jar
//3.   spring-context-xxx.jar
//4.   common-logging-xxx.jar
//5.   spring-expression-xxx.jar
//6.   spring-aop-xxx.jar