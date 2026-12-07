package kalai.kumar.vv6OOPs.viiGenerics.Cloning;

public class Human implements Cloneable{
    int age;
    String name;
    int[] arr;

    public Human(int age , String name) {
        this.age = age;
        this.name = name;
        this.arr = new int[]{1,2,3,4,5};
    }


    // if we use clone class this lengthy other method is not needed for making the copy of an object
    public Human(Human other) {
        this.age = other.age;
        this.name = other.name;
    }

    // easier simpler code and faster one to copy an object especially with arrays etc...
    // shallow copying
//    public Object clone() throws CloneNotSupportedException{
//        return super.clone(); // throws should be there in the method definition or else gives error
//        // coz whatever we are using in the return line may throw some exceptions so throws is must
//    }


    // deep copying
    public Object clone() throws CloneNotSupportedException {
        Human twin = (Human) super.clone(); // shallow copy
        twin.arr=new int[twin.arr.length]; // making deep copy
        for (int i = 0; i < twin.arr.length; i++) {
            twin.arr[i] = this.arr[i];
        }
        return twin;
    }
}
