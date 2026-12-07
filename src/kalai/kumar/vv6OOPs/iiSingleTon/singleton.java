package kalai.kumar.vv6OOPs.iiSingleTon;

// a class in which you can create only one object
public class singleton {
    private singleton() { // private means it can only be accessed within this singleton class else nowhere

    }

    private static singleton instance; // this instance is not dependent on the object of the singleton
    // class but returning it somewhere in the getinstance method so we can make it private also

    public static singleton getinstance(){ // returns the singleton type of instance
        // check whether only one object is created or not
        if(instance == null){
            instance = new singleton(); // though singleton is private it is called within the class singleton
        }

        return instance;
    }
}
