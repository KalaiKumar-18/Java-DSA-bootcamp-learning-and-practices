package kalai.kumar.vv6OOPs.viiGenerics.Comparables;

import org.jetbrains.annotations.NotNull;

public class Student implements Comparable<Student>{
    int rollNo;
    float marks;

    public Student(int rollNo, float marks) {
        this.rollNo = rollNo;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return marks + "";
    }

    @Override
    public int compareTo(@NotNull Student o) {
        int diff = (int)(this.marks-o.marks); // here we pass which one to compare
        // if diff == 0 means both are equal
        // if diff < 0 means o is bigger else o is smaller
        return diff;
    }
    // below is the original override for the comparable interface
//    @Override
//    public int compareTo(@NotNull Student o) {
//        int diff = (int)(this.marks-o.marks);
//        return diff;
//    }
}
