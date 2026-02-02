import java.util.*;
import java.util.stream.*;

class Employee {
    int id;
    String name;
    String dept;
    int salary;
    List<String> skills;

    Employee(int id, String name, String dept, int salary, List<String> skills) {
        this.id = id;
        this.name = name;
        this.dept = dept;
        this.salary = salary;
        this.skills = skills;
    }

    public String toString() {
        return name + " | " + dept + " | " + salary;
    }
}

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = List.of(
            new Employee(1, "Aman", "IT", 70000, List.of("Java", "Spring")),
            new Employee(2, "Ravi", "HR", 40000, List.of("Recruitment")),
            new Employee(3, "Neha", "IT", 90000, List.of("Java", "Docker")),
            new Employee(4, "Pooja", "Finance", 60000, List.of("Excel", "Accounts")),
            new Employee(5, "Aman", "IT", 70000, List.of("Java", "Spring"))
        );

        // Task 1 Filter
        List<Employee> t1 = employees.stream()
            .filter(e -> e.salary > 60000)
            .toList();

        // Task 2  Map
        List<String> t2 = employees.stream()
            .map(e -> e.name)
            .toList();

        // Task 3  Distinct
        Set<String> t3 = employees.stream()
            .map(e -> e.name)
            .collect(Collectors.toSet());

        // Task 4 Sorting
        List<Employee> t4 = employees.stream()
            .sorted(Comparator.comparingInt((Employee e) -> e.salary).reversed())
            .toList();

        // Task 5 Skip + Limit
        List<Employee> t5 = employees.stream()
            .sorted(Comparator.comparingInt((Employee e) -> e.salary).reversed())
            .skip(1)
            .limit(2)
            .toList();

        // Task 6 flatMap
        Set<String> t6 = employees.stream()
            .flatMap(e -> e.skills.stream())
            .collect(Collectors.toSet());

        // Task 7 Reduce
        int t7 = employees.stream()
            .map(e -> e.salary)
            .reduce(0, Integer::sum);

        // Task 8  Average Salary
        double t8 = employees.stream()
            .map(e -> e.salary)
            .reduce(0, Integer::sum) / (double) employees.stream().count();

        // Task 9 groupingBy
        Map<String, List<Employee>> t9 = employees.stream()
            .collect(Collectors.groupingBy(e -> e.dept));

        // Task 10 groupingBy + Collector
        Map<String, Employee> t10 = employees.stream()
            .collect(Collectors.groupingBy(
                e -> e.dept,
                Collectors.collectingAndThen(
                    Collectors.maxBy(Comparator.comparingInt(e -> e.salary)),
                    Optional::get
                )
            ));

        // Task 11 Top Skilled High Earners
        List<String> t11 = employees.stream()
            .filter(e -> e.dept.equals("IT"))
            .filter(e -> e.salary > 60000)
            .flatMap(e -> e.skills.stream())
            .distinct()
            .sorted()
            .limit(3)
            .toList();

        // Task 12 Department Salary Report (Complex)
        Map<String, Map<String, Double>> t12 = employees.stream()
            .collect(Collectors.groupingBy(
                e -> e.dept,
                Collectors.collectingAndThen(Collectors.toList(), list -> Map.of(
                    "total", list.stream().mapToDouble(e -> e.salary).sum(),
                    "average", list.stream().mapToDouble(e -> e.salary).average().orElse(0),
                    "count", (double) list.size()
                ))
            ));

        System.out.println("Task1: " + t1);
        System.out.println("Task2: " + t2);
        System.out.println("Task3: " + t3);
        System.out.println("Task4: " + t4);
        System.out.println("Task5: " + t5);
        System.out.println("Task6: " + t6);
        System.out.println("Task7: " + t7);
        System.out.println("Task8: " + t8);
        System.out.println("Task9: " + t9);
        System.out.println("Task10: " + t10);
        System.out.println("Task11: " + t11);
        System.out.println("Task12: " + t12);
    }
}
