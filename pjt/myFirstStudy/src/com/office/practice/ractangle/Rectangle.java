package com.office.practice.ractangle;

public class Rectangle {

	//직사각형의 가로와 세로의 넓이를 저장하고, 넓이와 둘레를 출력
	
	//속성
	int width = 0; // 가로
	int height = 0; // 세로
	
	//기능
	public void area() {
		int areaResult = width * height; // 넓이 
		System.out.println("넓이: " + areaResult);
	} // 이 녀석은. 넓이를 구하고 값을 출력함
	
	public void perimeter() {
		int areaPerimeter = (width + height) * 2; // 둘레
		System.out.println("둘레: " + areaPerimeter);
	}
	
	public void input() {
		area();
		perimeter();
	}
	
}
