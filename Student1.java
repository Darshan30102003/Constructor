package com.constructor;

public class Student1 {
	String name;
	int age;
	float height;
	Student1()
	{
		name=null;
		age=0;
		height=0.0f;
	}
	void setData(String n, int a, float h)
	{
		name=n;
		age=a;
		height=h;
	}
}