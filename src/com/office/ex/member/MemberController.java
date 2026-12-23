package com.office.ex.member;

import java.util.Scanner;

public class MemberController {

	Scanner scanner = new Scanner(System.in);
	private MemberService memberService = new MemberService();
	String loginId = null;

	public void start() {

		while (true) {

			if (loginId == null) {
				System.out.println("1.회원가입   2.로그인   0.종료");

			} else {
				System.out.println(" 3.정보수정    4.회원탈퇴    5.로그아웃    0.종료");
			}

			int menu = scanner.nextInt();

			switch (menu) {

			case 1: // 회원가입

				System.out.println(" 아이디를 입력하세요 ");
				String memId = scanner.next();

				System.out.println(" 비밀번호를 입력하세요 ");
				String memPw = scanner.next();

				System.out.println(" 이메일을 입력하세요 ");
				String memMail = scanner.next();

				System.out.println(" 전화번호를 입력하세요 ");
				String memPhone = scanner.next();

				MemberDto memberDto = new MemberDto(memId, memPw, memMail, memPhone);

				int result = memberService.signup(memberDto);

				if (result > 0) {
					System.out.println(" 회원가입 성공 ");

				} else {
					System.out.println(" 회원가입 실패 ");

				}

				break;

			case 2: // 로그인

				System.out.println(" 아이디를 입력하세요 ");
				String Id = scanner.next();

				System.out.println(" 비밀번호를 입력하세요 ");
				String Pw = scanner.next();

				MemberDto loginDto = new MemberDto(Id, Pw, null, null);
				MemberDto resultDto = memberService.signin(loginDto);

				if (resultDto != null) {
					loginId = resultDto.getMemId();
					System.out.println(" 로그인 성공 ");

				} else {
					System.out.println(" 로그인 실패 ");
				}

				break;

			case 3: // 정보수정

				// loginId를 만든 이유 : 로그인 안했으면 막고, 로그인 했으면 내 정보만 수정
				if (loginId == null) {
					System.out.println(" 먼저 로그인 하세요 ");

					break;

				}

				System.out.println(" 현재 비밀번호를 입력하세요 ");
				String checkPw = scanner.next();
				MemberDto checkDto = memberService.signin(new MemberDto(loginId, checkPw, null, null));

				if (checkDto == null) {
					System.out.println(" 비밀번호가 맞지 않습니다 ");

					break;

				}

				System.out.println(" 1.비밀번호변경    2.이메일변경    3.전화번호번경 ");
				int editMenu = scanner.nextInt();

				if (editMenu == 1) {
					System.out.println(" 새로운 비밀번호를 입력 하세요 ");
					checkDto.setMemPw(scanner.next());

				} else if (editMenu == 2) {
					System.out.println(" 새로운 이메일을 입력 하세요 ");
					checkDto.setMemMail(scanner.next());

				} else if (editMenu == 3) {
					System.out.println(" 새로운 전화번호를 입력 하세요 ");
					checkDto.setMemPhone(scanner.next());

				} else {
					System.out.println(" 잘못된 번호 입니다 ");

					break;
				}

				int updateResult = memberService.update(checkDto);
				if (updateResult > 0) {
					System.out.println(" 정보 수정 성공 ");

				} else {
					System.out.println(" 정보 수정 실패 ");

					break;
				}

				break;

			case 4:
				if (loginId == null) {
					System.out.println(" 먼저 로그인 하세요 ");

					break;

				}

				System.out.println(" 비밀번호를 입력 하세요 ");
				String delPw = scanner.next();
				MemberDto delDto = memberService.signin(new MemberDto(loginId, delPw, null, null));

				if (delDto == null) {
					System.out.println(" 비밀번호가 맞지 않습니다 ");

					break;

				}

				int delResult = memberService.delete(delDto);
				if (delResult > 0) {
					loginId = null;
					System.out.println(" 회원탈퇴 완료");

				} else {
					System.out.println(" 회원탈퇴 실패");

				}

				break;

			case 5:
				if (loginId == null) {
					System.out.println(" 로그인 상태가 아닙니다 ");

					break;
				}
				loginId = null;
				System.out.println(" 로그아웃 되었습니다 ");

				break;

			case 0:
				System.out.println(" 프로그램 종료 ");

				return;

			}

		}

	}

}
