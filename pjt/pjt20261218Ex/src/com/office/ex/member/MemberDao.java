package com.office.ex.member;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class MemberDao {

	public int insertNewMember(MemberDto memberDto) {
		
		final String DRIVER = "com.mysql.cj.jdbc.Driver";
		final String URL = "jdbc:mysql://localhost:3306/db_ourexample";
		final String USERNAME = "root";
		final String PASSWORD = "1234";
		
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		
		try {
			
			// 드라이버 로딩
			Class.forName(DRIVER);
			
			// 자바와 DB 연결
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);            
			
			// 쿼리 만들기
			String sql = "INSERT INTO tbl_member(memId, memPw, memMAil)"
					+ "value(?, ?, ?)";
			
			// 작업 지시서를 담당할 일꾼을 생성
			pstmt = conn.prepareStatement(sql);
			
			//일꾼에게 데이터 주입
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			pstmt.setString(3, memberDto.getMemMail());
			
			result = pstmt.executeUpdate();
			
			if (result <= 0) {
				System.out.println("FAIL");
			} else {
				System.out.println("SUCCESS");
			}
			
			
		} catch (Exception e) {

			e.printStackTrace();
			
		} finally {
			
			try {
				
				if (pstmt != null) pstmt.close();
				
				if (conn != null) conn.close();
				
				
			} catch (Exception e2) {
				
				e2.printStackTrace();
				
			}
			
			
		}
		
		return result;
		
	}

	
	
}
