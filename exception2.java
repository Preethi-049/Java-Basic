import java.lang.*;
import java.io.*;

class SampleException extends Exception {
    SampleException(String s) {
        super(s);
    }
}

class exception2{
    public static void main(String args[]) {
        try {
            throw new SampleException("This is my home");
        } 
        catch (SampleException e) {
            System.out.println(e.getMessage());
        }
    }
}
