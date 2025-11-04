package com.codegnan.oopexamples;

public class Box {
	double width;
	double height;
	double depth;
	//Default constructor
	public Box() {
		System.out.println("Box Constructor");
		width = 20;
		depth = 2.0;
		height = 5.0;
	}
	//parameterized Constructor
	public Box(double width, double height, double depth) {
		this.width = width;
		this.height = height;
		this.depth = depth;
	}
	//copy constructor
	public Box(Box obj) {
		this.width = obj.width;
		this.height = obj.height;
		this.depth = obj.depth;
	}
	public double volume() {
		return width * height * depth;
	}
	public static void main(String[] args) {
		Box mybox1 = new Box();
		System.out.println(mybox1.volume()); // 
		mybox1.width = 5.0;
		mybox1.depth = 3.0;
		mybox1.height = 2.0;
		System.out.println(mybox1.volume());
		
		Box mybox2 = new Box();
		mybox2.width = 7.0;
		mybox2.depth = 4.0;
		mybox2.height = 8.0;
		System.out.println(mybox2.volume());
		
		Box mybox3 = new Box(2.5,2.0,3.0);
		System.out.println(mybox3.volume());
		
		Box mybox4 = new Box(mybox3);
		System.out.println("Copy Constructor: " +mybox4.volume());
	}
}
