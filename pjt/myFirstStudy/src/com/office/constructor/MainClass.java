package com.office.constructor;

public class MainClass {

	public static void main(String[] args) {
		
		
		// 홍길동
		Student student1 = new Student("홍길동", 1, 20, "computer"); // Student라는 class로 student1 객체 생성
		
//		student1.name = "홍길동";
//		student1.grade = 1;
//		student1.age = 20;
//		student1.major = "computer";
		
		// 박찬호
		Student student2 = new Student("박찬호", 1, 20, "Baseball");
		
		// 박세리
		Student student3 = new Student("박세리", 1, 20, "Golf");
		
		
		student1.printInfo(1);
		student2.printInfo(2);
		student3.printInfo(5);
		
//		 new Student();
//		 new Student("홍길동");
//		 new Student(null, 0, 0, null);
		
		// 호출부
		Student student4 = new Student("강호동", 1, 20, "씨름");
		int rst = student4.printInfo(3); //선언부에서 반환되는 데이터를 호출부에서 반드시 받을 의무는 없다
		System.out.println("rst: " + rst);
		// 강호동
		// 1
		// 20
		// 씨름
		
	}
	
}
