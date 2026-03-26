import java.util.*;

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        List<Person> persons = new ArrayList<>();
        persons.add(new Person("Alice", 23));
        persons.add(new Person("Bob", 17));
        persons.add(new Person("Charlie", 30));
        persons.add(new Person("Aiana", 25));
        persons.add(new Person("Ethan", 18));
        persons.add(new Person("Fiona", 40));
        persons.add(new Person("George", 15));
        persons.add(new Person("Hannah", 22));
        persons.add(new Person("Ian", 20));
        persons.add(new Person("Julia", 27));

        persons.stream().filter(p->p.getName().charAt(0)== 'A'   ).forEach(p->System.out.println(p.getName()));

    }
}
