package kalai.kumar.vv6OOPs.ivAccessControls;

public class A {
    private int num;
    public String name;
    int num1;
    protected int num2;
    int[] arr;

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public A(int num, int num1, int num2, String name) {
        this.num = num;
        this.num1 = num1;
        this.num2 = num2;
        this.name = name;
        this.arr = new int[num];
    }

    public static void main(String[] args) {
        System.out.println(" Hi ");
    }
}
