package com.office.constructor;

import java.util.function.ToDoubleBiFunction;

public class Student {

	// 속성(Attribute) - 전역변수
	
	String name; // null
	int grade; //  0
	int age; // 0
	String major; // null
	
	
	 // 생성자 오버로딩(overloading / 과적) - 매개변수를 다르게 하다!
	
//	public Student() {
//		
//	}
	
	public Student(String name, int grade, int age, String major) {
		System.out.println("constructor");
		// 매개변수로 생성된 변수들은 지역변수임 이 생성자 안에서만 쓸 수 있음
		
		this.name = name;
		this.grade = grade;
		this.age = age;
		this.major = major;
		
	}
	
	public Student(String name) {
		System.out.println("constructor");
		
		name = name;
		
	}
	
	
	// 디폴트 생성자(Default Constructor)
//	public Student() {
//		 TODO Auto-generater constructor ~~
//	}
	
	// 기능
	
	public int printInfo(int classNo) { // 선언부
		System.out.println(classNo + "반 학생 정보");
		System.out.println("Name: " + name); 
		System.out.println("Grade: " + grade);
		System.out.println("Age: " + age);
		System.out.println("Major: " + major);
		
		// 데이터를 반환하고 싶을 때
		return 10;
		
	}
	
	//접근 제한자(제어자) 이 기능을 공개형식 판단
	
	// public: 공개, 어떤 패키지든 쓸 수 있음
	// default: 같은 패키지 안에 있는 클래스인 경우에만 공개 (같은 디렉토리)
	// protected: 상속관계에 있을 때만 공개
	// private: 비공개, 오직 이 코드에 적힌 그 클래스 파일에서만 쓸 수 있음
	
	
	// 메서드 이름: 동사 + 목적어 (일반적인 작명 관례)
	// ( ) : 매개변수(파라미터) 받는 곳
	// { ... } : 메서드 실행 구문 (코드 블록 담는 곳)
	// void: 반환되는 데이터의 타입 명시
	
}
