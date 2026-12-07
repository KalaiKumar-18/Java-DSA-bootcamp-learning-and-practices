package Rough;
import java.util.*;

class Student implements Comparable<Student>{
    String name;
    int age;
    public Student(String name, int age){
        this.name = name;
        this.age = age;
    }
    public String toString(){
        return "name : " + name + " age : " + age;
    }
    public int compareTo(Student that){
        if(this.age%10 > that.age%10)
            return 1;
        else
            return -1;
    }
}
public class Main {
    public static void main(String[] args){
        Comparator<Student> com = (i, j) -> i.age > j.age ? 1 : -1;
        List<Student> num = new ArrayList<>();
        num.add(new Student("kalai",25));
        num.add(new Student("kumar",50));
        num.add(new Student("dhana",13));
        num.add(new Student("kohli",37));
        num.add(new Student("rajat",33));

        for(Student s : num){
            System.out.println(s.name + " - " + s.age);
        }
        System.out.println();
        Collections.sort(num,com);
        for(Student s : num){
            System.out.println(s.name + " - " + s.age);
        }
        System.out.println();
        Collections.sort(num);
        for(Student s : num){
            System.out.println(s.name + " - " + s.age);
        }
    }
}
