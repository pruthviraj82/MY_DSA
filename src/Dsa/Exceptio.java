package Dsa;
import java.util.*;

class excp extends Exception {

    @Override
    public String getMessage() {
        return "This is my custom exception";
    }
}

public class Exceptio {

    public static void main(String[] args) {

        try {
            throw new excp();
        }
        catch (excp e) {
            System.out.println(e.getMessage());
        }
    }
}