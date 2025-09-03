package bureau.spring_course_maven;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ScopeTest {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext3.xml");

        Dog myDog = context.getBean("dog", Dog.class);
        myDog.say();
//        Dog yourDog = (Dog) context.getBean("dog", Dog.class);
//
//        System.out.println(myDog);
//        System.out.println(yourDog);
//        System.out.println(myDog == yourDog);

        context.close();
    }
}
