package ex02;

public class TestClass02 {
	public static void main(String[] args) {
		int i = 1;
		//for( ; i<=10 ; ) {
		while( i<=10 ) {	
			System.out.println(i);
			i++;
		}
		i = 1;
		//for( ; ; ) {
		while( true ) {
			i++;
			System.out.println(i+".반복");
			if( i == 5 ) {
				break;
			}
		}
		System.out.println("다음 문장들 실행");
		
		i = 0;
		while( i < 5 ) {
			i++;
			System.out.println( i );
		}
	}
}
