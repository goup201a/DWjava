package com.office.constructor;

public class MainClass01 {

	public static void main(String[] args) {
		
		Student01 student1 = new Student01("홍길동", 1, 20, "컴퓨터공학");
		Student01 student2 = new Student01("박찬호", 1, 20, "야구");
		
		student1.printInfo();
		System.out.println();
		student2.printInfo();
		System.out.println();
		
		
		Student01 student3 = new Student01("박세리", 1, 20);
		student3.printInfo();
		
		System.out.println(student2.name); // O
		System.out.println(student2.grade); // O
//		System.out.println(student2.age); // x
//		System.out.println(student2.major); // x
		
		System.out.println(student2.getAge()); // O: 20
		System.out.println(student2.getMajor()); // O: 야구
		
		student2.setAge(21, "1234");
		System.out.println(student2.getAge()); // 21
		
		
		// 학생의 나이를 변경하는 권한을 특정 사람에게만 부여할 때. 교장님의 key ==> 1234
	}
	
}
