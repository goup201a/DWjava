package com.office.ex.map;

import java.util.HashMap;
import java.util.Iterator;

public class MainClass {

	public static void main(String[] args) {
		
		/*
		 * HashMap
		 */
		
		HashMap<String, Integer> hashMap = new HashMap<String, Integer>(); //
		
		// 데이터 추가
		hashMap.put("박찬호", 80);
		hashMap.put("박지성", 90);
		hashMap.put("박세리", 100); // key 값을 넣어주면 옆에 value 값을 반환해줌
		
		// 데이터 조회
		int score = hashMap.get("박찬호");
		System.out.println("score: " + score);
		
		score = hashMap.get("박세리");
		System.out.println("score: " + score);
		
//		score = hashMap.get("손흥민");
//		System.out.println("score: " + score);
		
		// 전체 데이터 조회 // ArrayList는 for문으로 인덱스를 올려 썼었음
		Iterator<String> iter = hashMap.keySet().iterator();	// => "박찬호", "박지성", "박세리"
		while (iter.hasNext()) { //이게 인덱스 for문 역할을 함
			String key = iter.next();
			int value = hashMap.get(key);
			
			System.out.println("key: " + key + ", value: " + value);  //key: 박찬호, value: 80
																	// keyset을 하면 데이터 묶음이 나열되고 그것을 조회해주는게 iterator
		}
		
		
		// 데이터 수정
		System.out.println(hashMap.get("박찬호")); // 80
		hashMap.put("박찬호", 100);
		System.out.println(hashMap.get("박찬호"));
		
		// 데이터 삭제
		hashMap.remove("박찬호");
		
		iter = hashMap.keySet().iterator();
		while (iter.hasNext()) { 
			String key = iter.next();
			int value = hashMap.get(key);
			
			System.out.println("key: " + key + ", value: " + value);
		
		}	
			
	}
	
}
