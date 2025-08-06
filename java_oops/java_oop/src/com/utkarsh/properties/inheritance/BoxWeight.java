package com.utkarsh.properties.inheritance;

public class BoxWeight extends Box {
    double weight;

    public BoxWeight(){
        this.weight = -1;
    }

    public BoxWeight(double l, double h, double w, double weight) {
        super(l, h, w);   //what is this the parent class constructor
        // used to initialise value present in parent class

        this.weight = weight;
//        System.out.println(super.weight);  // this will print 0.0 because it is refering parent class weight
    }
}
