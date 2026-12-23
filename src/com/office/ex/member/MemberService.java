package com.office.ex.member;

public class MemberService {
	
	private MemberDao memberDao = new MemberDao();
	
	public int signup(MemberDto memberDto) {
		
		int result = memberDao.insertNewMember(memberDto);
		
		
		return result;
	
	}
	
	public MemberDto signin(MemberDto memberDto) {
		
		MemberDto result = memberDao.selectMemberBymemIdANDMemPw(memberDto);
		
		return result;
		
	}
	
	public int update(MemberDto memberDto) {
		
		int result = memberDao.updateMember(memberDto);
		
		
		return result;
		
	}
	
	public int delete(MemberDto memberDto) {
		
		int result = memberDao.deleteMember(memberDto);
		
		
		return result;
		
	}

}
