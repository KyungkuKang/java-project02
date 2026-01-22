package ex03;

import java.util.ArrayList;
import java.util.Scanner;

public class Quiz02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<String> nameList = new ArrayList<>();
		ArrayList<String> phoneList = new ArrayList<>();
		while ( true ) {
			System.out.println("1. 연락처 등록");
			System.out.println("2. 이름 검색");
			System.out.println("3. 연락처 삭제");
			System.out.println("4. 모든 연락처 보기");
			System.out.println("5. 종료");
			System.out.print(">>> ");
			int menu = sc.nextInt();
			if (menu == 1) {
				System.out.println("이름 : ");
				String name = sc.nextLine();
				
				if (nameList.contains(name)) {
					System.out.println("이미 등록된 이름입니다.");
				}else {
					System.out.print("전화번호 : ");
					String phone = sc.nextLine();
					
					nameList.add(name);
					phoneList.add(phone);
					
					System.out.println("등록 완료");
				}
			}else if (menu ==2) {
				System.out.println("검색할 이름 : ");
				String name = sc.nextLine();
				
				int index = nameList.indexOf(name);
				
				if(index == -1) {
					System.out.println("목록에 없습니다.");
				}else {
					System.out.println("이름 : " + nameList.get(index));
					System.out.println("전화번호 : " + phoneList.get(index));
				}
			}else if (menu ==3) {
				System.out.println("삭제할 이름 : ");
				String name = sc.nextLine();
				
				int index = nameList.indexOf(name);
				
				if (index == -1) {
					System.out.println("목록에 없습니다.");
				}else {
					nameList.remove(index);
					phoneList.remove(index);
					System.out.println("삭제 완료");
				}
			}else if (menu ==4) {
				if (nameList.isEmpty()) {
					System.out.println("등록된 연락처가 없습니다.");
				}else{
					for (int i = 0; i < nameList.size(); i++) {
						System.out.println(
								(i+1) + "." +
								nameList.get(i) + "/" +
								phoneList.get(i)
								);
					}
				}
			}else if (menu ==5) {
				System.out.println("프로그램 종료");
				break;
			}
		}
	}
}
