package kalai.kumar.vv6OOPs.viiGenerics.Comparables;

import java.util.Arrays;
import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        Student kalai = new Student(14, 95.50f);
        Student kumar = new Student(18, 98.88f);
        Student dhana = new Student(20, 90.88f);
        Student prabu = new Student(26, 80.88f);
        Student virat = new Student(31, 77.88f);



        Student[] list = {kalai,kumar,dhana,prabu,virat};
        System.out.println(Arrays.toString(list));
       // Arrays.sort(list); // sorted based on the marks, coz comparable override method compares marks
        Arrays.sort(list, new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return (int)(o1.marks-o2.marks);
            }
        });
        System.out.println(Arrays.toString(list));
        Arrays.sort(list, (o1, o2) -> -(int)(o1.marks-o2.marks));
        // we can replace the above new comparator<student> to this simple lambda expression
        // -ve makes it sort in descending order
        System.out.println(Arrays.toString(list));




        if(kalai.compareTo(kumar) < 0){ // here java got confused to compare which data rollNo or marks -
                                        // solution is to implement comparable interface in the student class
            System.out.println(kalai.compareTo(kumar)); // gives some negative sigma value
            System.out.println(" kumar has got more marks than kalai ");
        }
        // here we compare the marks of the two students if kumar has got more marks then the diff value will be
        // less than 0 so it will print the output else not means kalai has got more marks than kumar
    }
}
