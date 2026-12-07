package kalai.kumar.vv6OOPs.vAbsrtactDemo;

public class Son extends parent{

    int n = 1;

    public Son(int age) {
        super(age);
    }


    @Override
    void greeting() {
        super.greeting();
    }

    @Override
    void career() {
        System.out.println(" I am going to be a Doctor");
    }

    @Override
    void partner() {
        System.out.println(" She is Amy, she was 24 ");
    }
}
