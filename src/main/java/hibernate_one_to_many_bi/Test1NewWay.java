package hibernate_one_to_many_bi;

import hibernate_one_to_many_bi.entity.Department;
import hibernate_one_to_many_bi.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@SpringBootApplication
public class Test1NewWay {
    public static void main(String[] args) {
        SpringApplication.run(Test1NewWay.class, args);
    }

    /**
     * Runs once at startup. Uses Spring-managed JPA (Hibernate 6 under the hood).
     * No manual Session/SessionFactory or hibernate.cfg.xml required.
     */
    @Component
    static class DemoRunner implements CommandLineRunner {
        @PersistenceContext
        private EntityManager em;

        @Override
        @Transactional
        public void run(String... args) {
            Department dep = new Department("IT", 1200, 300);
            Employee emp1 = new Employee("Kamil", "Iskhakov", 700);
            Employee emp2 = new Employee("Damir", "Zhemoldinov", 800);

            dep.addEmployeeToDepartment(emp1);
            dep.addEmployeeToDepartment(emp2);

            em.persist(dep); // Employees will be persisted via cascade from Department

            System.out.println("Done!");
        }
    }
}
