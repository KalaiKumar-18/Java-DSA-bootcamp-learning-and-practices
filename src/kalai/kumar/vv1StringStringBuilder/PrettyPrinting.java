package kalai.kumar.vv1StringStringBuilder;

/*
✅ Common Java Placeholders
Placeholder  Meaning  Example
%s	String	"Hello %s"
%d	Integer	"Age: %d"
%f	Floating-point number	"Price: %.2f"
%c	Character	"Grade: %c"
%b	Boolean	"Status: %b"
%%	Prints a percent symbol	"50%% discount"
✅ 1. String Placeholders
Placeholder	Meaning
%s	String (normal text)
%S	Uppercase String
✅ 2. Integer Placeholders (for whole numbers)
Placeholder	Meaning
%d	Integer (decimal)
%x	Hex (lowercase)
%X	Hex (uppercase)
%o	Octal
%n	Newline
✅ 3. Floating-point Placeholders
Placeholder	Meaning
%f	Decimal float (common)
%.2f	Float with 2 decimals
%e	Scientific notation (lowercase)
%E	Scientific notation (uppercase)
%g	Shortest representation
✅ 4. Character Placeholders
Placeholder	Meaning
%c	Character
%C	Uppercase character
✅ 5. Boolean Placeholders
Placeholder	Meaning
%b	Boolean value
%B	Uppercase Boolean
✅ 6. Literal Placeholders
Placeholder	Meaning
%%	Prints % symbol
✅ 7. Date & Time Placeholders
Placeholder	Meaning
%tY	Year (4 digits)
%ty	Year (2 digits)
%tm	Month (2 digits)
%tB	Full Month Name
%tb	Short Month Name
%td	Day of month
%tH	Hours (00–23)
%tI	Hours (01–12)
%tM	Minutes
%tS	Seconds
%tp	am/pm
✅ 8. Width, Alignment & Padding (Modifiers)
Modifier	Meaning
%5d	Width 5 (right aligned)
%-5d	Left aligned
%05d	Zero padding
🎯 Summary Table (Full List)
Type	Format Specifiers
String	%s, %S
Integer	%d, %o, %x, %X
Float	%f, %e, %E, %g
Character	%c, %C
Boolean	%b, %B
Percent	%%
Newline	%n
Date Time	%tY %tB %td %tH %tM %tS etc.
Width / alignment	%5d, %-5d, %05d
Precision	%.2f, %.3f

🎉 FULL CHEAT-SHEET WITH EXAMPLES (SUMMARY)
Placeholder	 Example	        Output
%s	    "Hello %s" → Kalai	  Hello Kalai
%d	    %d → 10	              10
%f	    %.2f → 5.6789	      5.68
%c	    %c → 'A'	          A
%b	    %b → true	          true
%%	    80%%	              80%
%x	    15 → f	              f
%o	    15 → 17               17
%tY	    Year	              2025
%5d	    Width 5	              ___42
%-5d	Left align	          42___
%05d	00042	              00042

(Underscore = spaces)
 */
public class PrettyPrinting {
    public static void main(String[] args) {
        float a = 123.3456f;
        System.out.printf("formatted number is %.2f", a);
        System.out.println();

        System.out.println(Math.PI);
        System.out.println();
        System.out.printf("PI: %.3f", Math.PI);
        System.out.println();

        System.out.printf("My name is %s and I am %s", "kalai", "cool");
    }
}
