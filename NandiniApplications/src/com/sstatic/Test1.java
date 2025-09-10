package com.sstatic;

public class Test1 {
static void n1() {
	int a=10;
	int b=a+a;
	System.out.println(b);
}
static void s1() {
	int s=20;
	int n=s-s;
	System.out.println(n);
}
public static void main(String args[]) {
	Test1.n1();
	Test1.s1();
}
}
