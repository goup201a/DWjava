package com.office.ex.member;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class MemberDao {

	
	public int insertNewMember(MemberDto memberDto) {
		
		// 회원 정보가 담긴 택배 상자(memberDto)가 도착했군
        //  이제 이 정보를 데이터베이스에 저장하러 가야함
		
		 // DB와 통신하기 위해 필요한 준비물
		
		// MySQL과 대화할 수 있는 통역사
		final String DRIVER = "com.mysql.cj.jdbc.Driver";
		
		// 찾아가야 할 데이터베이스의 주소
		final String URL = "jdbc:mysql://localhost:3306/db_ourmember";
		
		// 데이터베이스에 출입할 때 사용할 계정
		final String USERNAME = "root";
		
		// 출입할 때 필요한 비밀번호
		final String PASSWORD = "1234";
		
		
		// 
		Connection conn = null;
		// 
		PreparedStatement pstmt = null;
		// 보고서 종이 만들기
		int result = 0;
		
		try {
			// 1. 드라이버 로딩 in 메모리 
			// MySQL 통역사야~ 이제 너 좀 필요하니까
            // 메모리로 올라와서 일할 준비 좀 해줘!
			Class.forName(DRIVER);  
			
			// 2. Java app과 database 연결 - Connection 
			// drivermamnager야~ 여기 주소랑 계정, 비밀번호 줄테니까
			// 데이터베이스랑 연결되는 다리를 만들어줘
			// 연결된 다리는 내가 conn이라는 이름으로 관리할게
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			// 3. 작업지시서 - Query
			// 이번에 해야 할 일은  신규 회원 등록이야~
			// tbl_member 테이블의 아이디, 비밀번호, 이메일 칸에 새로운 데이터를 넣어야 해
			// 실제 데이터는 나중에 줄테니까 일단 ?로 비워둬~
			String sql = "insert into tbl_member(memId, memPw, memMail) " // insert를 잘하는 일꾼
						+ "value(?, ?, ?)";
			
			// 4. 작업지시서(Query)를 담당할 일꾼 생성
			// 다리(conn)야~ 내가 이런 작업지시서(sql)를 작성했는데
            // 이 작업을 담당할 일꾼 좀 구해줘!
            // 그 일꾼은 내가 pstmt라는 이름으로 부를게
			pstmt =  conn.prepareStatement(sql);
			
			// 5. 일꾼에게 데이터 주입
			// 일꾼아. 아까 비워둔 물음표 있지?
			// 각각의 물음표에 아이디, 비번, 이메일을 넣어줘~
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			pstmt.setString(3, memberDto.getMemMail());
			
			// 6. 일꾼한테 업무 지시  | int -> 쿼리문이 영향을 끼친 행의 개수
			// 일꾼아~ 이제 필요한 데이터도 전부 받았지?
            // 그럼 다리를 통해서 DB에 작업을 요청해줘
            // 그리고 작업으로 몇 개의 행이 영향을 받았는지
            // 나한테 숫자(int)로 보고해줘
			result = pstmt.executeUpdate(); // 생성한 행 만큼의 정수를 반환함 생성이 안됐으면 0을 반환함
			
			// 등록된 회원이 없음
			if (result <= 0) {
				System.out.println("FAIL");
			} else { // 등록된 회원이 있음
				System.out.println("SUCCESS");
			}
			
			
		} catch (Exception e) {
			
            // 작업 도중에 무슨 문제가 발생했네?
            // 어디서 어떤 문제가 발생했는지 보고서 좀 보여줘!
			e.printStackTrace();
			
		} finally {
			
			// 7. 외부 자원 해제
			// 작업이 성공했든 실패했든 뒷정리는 해야겠지?
			// 사용했던 일꾼과 다리를 정리하고 가라~
			try {
				
				// 8. 외부 자원 객체가 실존하는지 확인하기
				// 9. 생성한 순서의 반대로 외부 자원을 해제함
				
				// 잠깐 일꾼 정상적으로 구했지? (!= null)
				// 일꾼 있으면 이제 작업 끝났으니까 퇴근 시켜야지~ (.close())
				// 근데 잠깐! 다리 위에 일꾼이 있는데 다리 철거하면 죽잖아 순서 바꿔
				if (pstmt != null) pstmt.close();
									
				
				// 다리도 정상적으로 건설됐었지? (!= null)
				// 일꾼 다 퇴근 했으니 다리를 철거해야겠다~ (.close())
				if (conn != null) conn.close(); 
				
			} catch (Exception e2) {
				
				
				// 뒷정리 도중에도 문제 발생했네?
				// 이번에는 자원 해제 과정에서 발생한 오류를 내놔~
				e2.printStackTrace();
				
			}
			
			
		}
		
		// 모든 작업이 끝났으니 요청한 객체에게 보고서를 올려줘야지
		return result;
		
	}

}
