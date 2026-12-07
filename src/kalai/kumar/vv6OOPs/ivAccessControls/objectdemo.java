package kalai.kumar.vv6OOPs.ivAccessControls;

public class objectdemo {
    int num;
    float num1;

    public objectdemo(int num) {
        this.num = num;
    }

    public objectdemo(int num, float num1){
        this.num = num;
        this.num1 = num1;
    }

    public objectdemo() {
        super();
    }

    // we will go in details of how to create it in hashmap lecture
    // it gives a number representation of an object which is unique, it is not an address of that object
    // rather a random integer value formed by some algorithms internally
    @Override
    public int hashCode() {
        return super.hashCode();
        // return num; // it gives the number as the output
    }

    @Override
    public boolean equals(Object obj) {
        //return super.equals(obj);
        return this.num == ((objectdemo)obj).num;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    // Already we have seen these two below overrides
    // toString gives String representation
    // finalize gets called when garbage collection hits
    @Override
    public String toString() {
        return super.toString();
    }

//    @Override
//    protected void finalize() throws Throwable {
//        super.finalize();
//    }

    public static void main(String[] args) {
        objectdemo obj = new objectdemo(10);
        objectdemo obj2 = new objectdemo(10);

        // hashcode() examples
        System.out.println(obj.hashCode()); // gives random number if the return type in hashcode() is super.hashcode()
        System.out.println(obj2.hashCode());// gives random number if the return type in hashcode() is super.hashcode()

        objectdemo a = new objectdemo(10);
        objectdemo b = a; // here the both hashcode() numbers will be same i.e. they are the same object
        System.out.println(a.hashCode());
        System.out.println(b.hashCode());


        // equals examples
        objectdemo aa = new objectdemo(12, 12.5f);
        objectdemo bb = new objectdemo(12, 22.5f);

//        if(aa < bb){ // here it is confused to check whether num or num1, so gives error
//            System.out.println(" aa is greater than bb ");
//        }
        if(aa == bb){ // it checks whether the two addresses are same or not like in the strings
            System.out.println(" a is equal to b ");
        }
        if(aa.equals(bb)){ // here it checks the 2 values are same or not like in the strings
            System.out.println(" aa is equal to bb "); //we can modify the values by overriding
        }
        // if the return type in equals() method is this.num == ((objectdemo)obj).num; it returns true for 2nd
        // if condition.
        // if the return type in equals() method is super.equals(obj); then both conditions won't run


        // getClass() example
        System.out.println(aa.getClass()); // we can get data about the class by using
        // aa.getClass().(any methods in-built) like example below
        System.out.println(aa.getClass().arrayType());

    }
}
