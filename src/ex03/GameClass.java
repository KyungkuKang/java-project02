package ex03;

import java.util.Scanner;

public class GameClass {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Player player = new Player("경구", 100, 10);
		
		
		int num = 0;
		while(true) {
			System.out.println("=== 콘솔 RPG ===");
			System.out.println("1. 상태 보기");
			System.out.println("2. 몬스터 사냥");
			System.out.println("3. 휴식");
			System.out.println("4. 종료");
			System.out.print(">>> ");
			num = sc.nextInt();
			switch( num ) {
			case 1:
				System.out.println("=== 플레이어 상태 ===");
			    System.out.println("이름 : " + player.name);
			    System.out.println("체력 : " + player.hp);
			    System.out.println("공격력 : " + player.attack);
			    break;
			case 2:
				Monster monster = new Monster("고블린", 50, 7);
				System.out.println("야생의 몬스터가 나타났다!");
				System.out.println("이름 : " + monster.name);
			    System.out.println("체력 : " + monster.hp);
			    System.out.println("공격력 : " + monster.attack);
				break;
			case 3:
				System.out.println("3. 휴식");
				break;
			case 4:
				System.out.println("4. 종료");
				return;
			}
		}
	}
}
