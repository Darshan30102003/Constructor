package com.constructor;

public class Car 
{
	String color;
	int price;
	String brand;
	Car()
	{
		color=null;
		price=0;
		brand=null;
	}
	Car(String color)
	{
		this.color=color;
	}
	Car(String color,int price)
	{
		this.color=color;
		this.price=price;
	}
	Car(String color,int price,String brand)
	{
		this.color=color;
		this.price=price;
		this.brand=brand;
	}
	public static void main(String[] args) {
		Car c1=new Car();
		System.out.println(c1.color+" "+c1.price+" "+c1.brand);
		Car c2=new Car("red");
		System.out.println(c2.color+" "+c2.price+" "+c2.brand);
		Car c3=new Car("red",150000);
		System.out.println(c3.color+" "+c3.price+" "+c3.brand);
		Car c4=new Car("red",114444,"BMW");
		System.out.println(c4.color+" "+c4.price+" "+c4.brand);
		
	}
}
