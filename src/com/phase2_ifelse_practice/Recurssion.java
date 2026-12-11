package com.phase2_ifelse_practice;

public class Recurssion {

//	static void c() {
//		System.out.println("Method C");
//	}
//	
//	static void b() {
//		c();
//		System.out.println("Method B");
//	}
//	
//	static void a() {
//		b();
//		System.out.println("Method A");
//	}
//	static void n() {
//		int num = 11;
//		System.out.println(num);
//		if(num==10)
//		{
//			return;
//		}
//		System.out.println("Exist from the method");
//	}
	public static void count(int num) {
		if (num==1)
		{
			return;
		}
		
		count(num-1);
		System.out.println(num);
	}

	public static void main(String[] args) {
		
//		a();
//		n();
		count(4);
		int arr[]= {10,20,30,40,50};
		System.out.println("array lenght : "+arr.length);
		System.out.println(arr.length-1);
	}

}
