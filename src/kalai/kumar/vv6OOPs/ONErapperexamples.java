package kalai.kumar.vv6OOPs;

public class ONErapperexamples {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        //Integer num = new Integer(10);
        Integer num = 10; // primitive to object which has more functions like num.etc it is called as rapper classes
        Integer num2 = 20;
        swap(a,b);
        swap1(num, num2);
        System.out.println(a+ " " + b); // java is passed by values amd not by reference i.e. here 10 is passed
        // not a=10 and in swap function a and b scope is within that function only and swap happens within it
        System.out.println(num + " " + num2); // here integer is final so it prevents it form any modification
        // in both the places the values are not swapped

//        final int bonus = 2;
//        bonus = 3; // here shows error i.e. final cant be modified
//        final int num; // it will show error coz final should be initialised so always initialise while declaring
        // this final prevents modification of values only if the datatype are PRIMITIVES and not reference
        // types or objects etc... cos in reference types the final will prevent the reference to the
        // object but not the value of the object but we cant reassign the object reference to other one
        // ex: student kalai = new student(); we can do kalai.name = "kumar"; bit not kalai = kumar;

        final A kalai = new A("kalai");
        kalai.name = "other name";
        // when a non-primitive is final, we cannot reassign it
        //kalai = new A("other object "); // it will show error

        A obj;
        for (int i = 0; i < 1000000000; i++) {
            obj = new A(" random name ");
        }
    }
    static void swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;
    }
    static void swap1(Integer a, Integer b){
        Integer temp = a;
        a = b;
        b = temp;
    }

    static class A {
        final int num = 10;
        String name;
        public A(String name) {
            this.name = name;
        }
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println(" Object is destroyed ");
    }
}
