package com.office.ex;

import com.office.ex.member.MemberController;

public class MainClass {
	
	public static void main(String[] args) {
		
		MemberController memberController = new MemberController();
		memberController.start();
		
	}
}