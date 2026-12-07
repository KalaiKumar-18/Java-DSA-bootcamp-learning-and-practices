package kalai.kumar.vv1StringStringBuilder;

public class Performace {
    public static void main(String[] args) {
        System.out.println("a"+'b');
        String series = "";
        for (int i = 0; i < 26; i++) {
            char ch = (char)('a'+i);
            //System.out.println(ch);
            series = series + ch;
        }
        System.out.println(series);
    }
}
// here the time complexity is the issue i.e. 0(N^2) coz every time the loop runs it modifies the series with
// creating a new object for n times and then after the final one answer rest all n-1 times objects created
// is of waste of storage
// so what is an optimal solution for this is to modify the series without creating new objects so that the
// time complexity will be 0(N) only i.e. called as "STRING_BUILDER"
