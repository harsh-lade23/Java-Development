package stream;

/*

Challenge 3: The Top Performer (Hard)
Scenario: You have a list of Employee objects. You need to find the name of the employee with the highest salary.
Setup: Create a simple Employee class with String name and int salary, a constructor, and getters.
Data: Create a list of 4-5 Employees in your main method.
Task:

Stream the list of employees.

Use .max() to find the employee with the highest salary. (Hint: .max(Comparator.comparingInt(Employee::getSalary)))

If an employee is found, extract their name and print it: "Top earner: [Name]".

If the list was empty, print "No employees found." (Hint: Use the Optional.ifPresentOrElse() method, or just .map() the optional and use .orElse()!)

 */


import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

class Employee{
    String name;
    int salary;

    Employee(String name, int salary){
        this.name = name;
        this.salary = salary;
    }
    public int getSalary(){
        return salary;
    }
}
public class Challenge3 {
    public static void main(String[] args) {
        List<Employee> list = new LinkedList<>();
        list.add(new Employee("Abhishek", 5));
        list.add(new Employee("Akshat", 43));
        list.add(new Employee("Harsh", 52));
        list.add(new Employee("Abhishek2", 523));

        Optional<Employee> maxSalary = list.stream().max(Comparator.comparingInt(Employee::getSalary));

        maxSalary.map(employee -> employee.name).ifPresentOrElse(
                System.out::println,
                ()->{
                    System.out.println("....");
                }

        );


        //Not getting what to do
    }

}
