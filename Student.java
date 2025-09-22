package com.constructor;

public class Student {
	String name;
	int age;
	float height;
	void setData(String n,int a,float h)
	{
		name=n;
		age=a;
		height=h;
	}
		public static void main(String[] args) {
			Student s1= new Student();
			System.out.println(s1.name);
			System.out.println(s1.age);
			System.out.println(s1.height);
		}
		}