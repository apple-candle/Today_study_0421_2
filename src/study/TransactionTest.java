package study;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Savepoint;

public class TransactionTest {
	
	public static void main(String[] args) {
		
		String url = "jdbc:oracle:thin:@//localhost:1521/testdb";
		String uid = "green";
		String upw = "1234";
		
		Connection con = null;
		PreparedStatement pstmt = null;
		
		try {
			con = DriverManager.getConnection(url, uid, upw);
			con.setAutoCommit(false); // AUTO COMMIT 해제
			
			//1. A 계좌 등급
			String withdrawSql = "UPDATE account SET balance = balance - ? WHERE acid = ?";
			
			pstmt = con.prepareStatement(withdrawSql);
			pstmt.setInt(1, 300);
			pstmt.setInt(2, 1);
			
			pstmt.executeUpdate();
			
			//SAVEPOINT 설정
			Savepoint sp1 = con.setSavepoint("SP1");
			
			
			//2. B 계좌 등급
			String depositSql = "UPDATE account SET balance = balance + ? WHERE acid = ?";
			
			pstmt = con.prepareStatement(depositSql);
			pstmt.setInt(1, 300);
			pstmt.setInt(2, 2);
			
			//오류 발생
			//int n = 4/0;
			if(true) {
				throw new RuntimeException("강제 오류 발생!");
			}
			
			pstmt.executeUpdate();
			
			con.commit();
			System.out.println("이체 성공");
			//rollback은 어떻게 쓰는 거?
		}catch (Exception e) {
			//e.printStackTrace();
			System.out.println("오류 발생 --> 롤백 수행");
			try {
				if(con != null) {
					con.rollback();
				}	
			} catch (SQLException ex) {
				ex.printStackTrace();
			}
		}finally {
			try {
				if(pstmt != null) pstmt.close();
				if(con != null) con.close();
				
			} catch (SQLException e) {
				e.printStackTrace();
				
			}
		}
	}
}
