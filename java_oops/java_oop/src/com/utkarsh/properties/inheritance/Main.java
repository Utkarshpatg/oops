package com.utkarsh.properties.inheritance;

public class Main {
    public static void main(String[] args) {
//        Box box1 = new Box(4.6,5.3,2.4);
//        Box box2 = new Box(box1);
//        System.out.printf(box1.l + " " + box1.h + " " + box1.w);


        BoxWeight box3 = new BoxWeight();
        BoxWeight box4 = new BoxWeight(2, 4, 2, 5);
        System.out.printf(box3.h + " " + box3.weight);
    }
}
