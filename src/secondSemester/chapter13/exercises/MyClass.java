package chapter13.exercises;

import chapter13.Checkable;

public class MyClass extends TopClass implements Testable, Checkable {
    public boolean check(){
       return true;
    }

}
