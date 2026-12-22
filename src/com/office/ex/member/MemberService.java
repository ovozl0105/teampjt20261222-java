package com.office.ex.member;

public class MemberService {
	
	private MemberDao memberDao = new MemberDao();
	
	public int signup(MemberDto memberDto) {
		
		memberDao.insertNewMember(memberDto)
		
		
	}

}
