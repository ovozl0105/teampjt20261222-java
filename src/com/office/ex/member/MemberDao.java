package com.office.ex.member;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MemberDao { // SQL연동

	final public String DRIVER = "com.mysql.cj.jdbc.Driver";
	final public String URL = "jdbc:mysql://localhost:3306/db_pjt1222";
	final public String USERNAME = "root";
	final public String PASSWORD = "1234";

	public int insertNewMember(MemberDto memberDto) { // 회원가입

		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;

		try {

			Class.forName(DRIVER);

			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			String sql = "insert into tbl_member(memId, memPw, memMail, memPhone) " + "value(?, ?, ?, ?)";

			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			pstmt.setString(3, memberDto.getMemMail());
			pstmt.setString(4, memberDto.getMemPhone());

			result = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();

		} finally {

			try {

				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();

			} catch (Exception e2) {
				e2.printStackTrace();

			}

		}
		return result;
	}

	public MemberDto selectMemberBymemIdANDMemPw(MemberDto memberDto) { // 로그인 - 조회

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null; // 조회결과 표를 받는다
		MemberDto resultDto = null; // 회원 정보를 담을 상자

		try {

			Class.forName(DRIVER);

			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			String sql = "select * from tbl_member " + "where memId = ? and memPw = ? ";

			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());

			rs = pstmt.executeQuery();

			if (rs.next()) {// 찾은 회원이 한줄이라도 있으면

				resultDto = new MemberDto(rs.getString("memId"), 
										  rs.getString("memPw"), 
										  rs.getString("memMail"),
										  rs.getString("memPhone"));

			}

		} catch (Exception e) {
			e.printStackTrace();
			

		} finally {
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return resultDto;

	}
	public int updateMember(MemberDto memberDto) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;

		try {

			Class.forName(DRIVER);

			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			String sql = "update tbl_member "
						+ "set memPw = ?, memMail = ?, memPhone = ? "
						+ "where memId = ?";
						

			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, memberDto.getMemPw());
			pstmt.setString(2, memberDto.getMemMail());
			pstmt.setString(3, memberDto.getMemPhone());
			pstmt.setString(4, memberDto.getMemId());

			result = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();

		} finally {

			try {

				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();

			} catch (Exception e2) {
				e2.printStackTrace();

			} 

		}
		
		return result;
		
	}
	public int deleteMember(MemberDto memberDto) {		// 회원탈퇴
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			Class.forName(DRIVER);

			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			String sql = "delete from tbl_member where memId = ?";
			
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setString(1,memberDto.getMemId());
			
			result = pstmt.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			try {
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
			
			}

		}
		return result;
		
	}
		

}
