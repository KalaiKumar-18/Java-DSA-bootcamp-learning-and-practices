package kalai.kumar.vv1StringStringBuilder;

public class STRINGBUILDER {
    public static void main(String[] args) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            char ch = (char)('a'+i);
            builder.append(ch);
        }
        System.out.println(builder.toString()); // 0(N) time complexity
        System.out.println(builder.length());
        System.out.println(builder.reverse());
        System.out.println(builder.delete(0,25));
        System.out.println(builder.capacity());
    }
}
