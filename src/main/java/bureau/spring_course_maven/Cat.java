package bureau.spring_course_maven;

import org.springframework.stereotype.Component;

//@Component("catBean")
public class Cat implements Pet {

    public Cat() {
        System.out.println("Cat bean is created");
    }

    @Override
    public void say() {
        System.out.println("I am Cat, meow!");
    }
}
