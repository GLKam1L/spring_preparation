package bureau.spring_course_maven;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

//@Component
//dog id
public class Dog implements Pet {

    //private String name;
    public Dog() {
        System.out.println("Dog bean is created");
    }

    @Override
    public void say() {
        System.out.println("Bow-wow");
    }

//    @PostConstruct
//    protected void init() {
//        System.out.println("Dog init method");
//    }
//
//    @PreDestroy
//    private void destroy() {
//        System.out.println("Dog destroy method");
//    }
}
