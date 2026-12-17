package com.training.access_control.child;

import com.training.access_control.parent.Parent;

public class Child extends Parent {

    public void test() {
        print();                    // 1
        this.print();               // 2

        Parent parent = new Parent();
        parent.print();             // 3

        Child child = new Child();
        child.print();              // 4
    }
}
