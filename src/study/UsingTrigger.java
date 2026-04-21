package study;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UsingTrigger {
	
	public static void main(String args[]) throws Exception{
		
		String url = "jdbc:oracle:thin:@//localhost:1521/testdb";
		String id = "green";
		String pw = "1234";
		
		Connection con = null;
		PreparedStatement pstmt = null;
		con = DriverManager.getConnection(url, id, pw);
		con.setAutoCommit(false);
		//trigger를 사용처는
		//로그인 될 때, 로그아웃 될 때 기록 용도로 사용?
	}
}
