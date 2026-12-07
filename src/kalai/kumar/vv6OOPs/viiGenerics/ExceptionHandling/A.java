package kalai.kumar.vv6OOPs.viiGenerics.ExceptionHandling;

public class A {
    public static void main(String[] args) {
        int a = 5;
        int b = 0;

        try {
            //divide(a,b);
            // here just mimicking an exception
            //throw new Exception("just for fun"); // only E will run not AE
            String name = "kalai";
            if (name.equals("kalai")) {
                throw new MyException("name is kalai");
            }
        }catch(MyException e){ // creating own exception
            System.out.println(e.getMessage());
        }catch(ArithmeticException e){ // it will run even with exception instead of ArithmeticException
            System.out.println(e.getMessage()); // exception class has ArithmeticException which has getMsg() method
        }catch(Exception e){ // while putting multiple catch make sure that the stricter exception comes first or else
            // it will give error, like exception(it contains AE) 1st then arithmetic exception(subclass of E)
            System.out.println(" normal exception ");
        } finally{ // finally runs either there is an exception or not, we can't create multiple finally
            System.out.println(" I will always run ");
        }
    }
    static int divide(int a, int b) throws ArithmeticException{
        if(b == 0){
            throw new ArithmeticException(" please do not divide by zero ");
        }
        return a/b;
        // throw - we are throwing an exception
        // throws - we are declaring an exception means saying that you are dividing so it may throw an exception
    }
}
