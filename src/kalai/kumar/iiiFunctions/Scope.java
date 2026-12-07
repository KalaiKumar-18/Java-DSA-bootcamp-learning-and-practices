package kalai.kumar.iiiFunctions;

public class Scope {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        {
            //          int a = 100;//error // cant initialise inside
            a = 100;// can alter inside
            int c = 30;// whatever initialised in this block remains in this block
        }
//        int c = 40;// initialised again outside
        //       c = 111;//error // cant alter outside

    }
}

// a var initialised outside the block cant be initialised inside the block but the variables value can
// be altered inside the block the same applies for loops
//a variable initialised inside the block cant be altered outside the block but can be
// initialised again outside the block the same is for loops