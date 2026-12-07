package Empmanagment;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Main {
    static void main() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Ayush kush",3000,"IT",2));
        employees.add(new Employee("Harsh Singh",89000,"Finance",3));
        employees.add(new Employee("Abudhay",100000,"testing",5));
        employees.add(new Employee("Shikhar",220000,"Dev",2));

        Predicate<Employee> predicate = employee -> employee.salary>40000;

       for(Employee emp : employees)
       {
           if(predicate.test(emp))
           {
               System.out.println(emp.name);
           }
       }

        Function<Employee,String> function =  employee -> employee.name.toUpperCase();

       employees.stream().map(function).forEach(System.out::println);


        Consumer<Employee> cons = employee -> {
            System.out.println("Name of employee is : "+employee.name+ " Salary of employe is : "+employee.salary+" department is "+employee.department+" Total no of experience is :"+employee.experience);

        };

       for (Employee emp : employees)
       {
           cons.accept(emp);
       }


       Supplier<String> sup = ()->"Ayush";
        System.out.println(sup.get());

        employees.stream().map(employee -> employee.name).forEach(System.out::println);
    }
}
