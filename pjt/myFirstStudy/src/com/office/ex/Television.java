package com.office.ex;

public class Television {
	
	// 속성(무게, 색상, 화면크기)
	int weight = 10; // 무게
	String color = "Black";
	int size = 50;
	int energy = 100;
	
	// 기능(on/off, volume, channel)
	public void switchOnOff() {
		System.out.println("TV ON/OFF");
	}
	
	public void upVolume() {
		System.out.println("Volume Up!");
	}
	
	public void downVolume() {
		System.out.println("Volume Down!");
	}
	
	public void changeChannel() {
		System.out.println("Switch Channel!");
	}
	
}
