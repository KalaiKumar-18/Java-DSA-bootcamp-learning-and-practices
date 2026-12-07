package kalai.kumar.vv1StringStringBuilder;

import java.util.Arrays;

public class methods {
    public static void main(String[] args) {
        String name = "kalai kumar hello world";
        System.out.println(Arrays.toString(name.toCharArray()));
        System.out.println(name);
        System.out.println(name.toLowerCase());
        System.out.println(name.toUpperCase());
        System.out.println(name.indexOf('i'));
        System.out.println("    kalai      ".strip());
        System.out.println(Arrays.toString(name.split(" ")));
    }
}
