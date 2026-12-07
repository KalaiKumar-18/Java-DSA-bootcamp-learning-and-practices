package kalai.kumar.vv6OOPs.viiiCollections.enumsExamples;

public class Basics {
    enum Week implements A{
        Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday;
        // these are enum constants
        // they are public, static and final
        // since they are final we can't create child enums, final can't be inherited
        // their datatype is week

        Week() {
            System.out.println(" Constructor for " + this);
        }
        // we called just Week.Monday in psvm but output was of all the enums, it got executed separately for
        // every enum - why?
        // this not public or protected, they are only private or default - why?
        // coz we don't want to create new objects
        // coz that's what enum is for, constant/fixed no.of objects, no new object creation

        @Override
        public void greet() {
            System.out.println("Hi I'm in enum Class");
        }

    }

    // how to access the enums
    public static void main(String[] args) {
        Week week;
        week = Week.Monday;
        // internally this was: public static final Week Monday = new Week(); - when we call the constructor
        week.greet();
        System.out.println(Week.valueOf("Monday"));
//        for(Week day : Week.values()){
//            System.out.println(day);
//        }

//        System.out.println(week);
//        // ordinal means the position of the enum declarations like Monday in 0th position
//        System.out.println(week.ordinal());
    }
}

// all the enums explicitly extends java.lang.enum class
// in java multiple inheritance is not allowed, a class can extend one parent class only in java
// so enum cannot extend anything else
// enum cannot be a super class
// in the constructor the 'this' is overriding the .toString method and 'this' prints enum values
// it can implement an interface - multiple interfaces also but can't extend a class
// since it can't be inherited, it can't be overridden if it has methods, so abstract methods are not allowed
// methods with body is allowed

