public class A5_5{
	public static void main(String[] args){
		for(int i = 0; i < 4; i++)//このブロックで宣言されたiと下のiは別物。ローカル変数はそのブロック内でしか利用できない。
		{ 
		paint(i + 1);
		}
	}
	public static void paint(int number){
		for(int i = 0; i < number; i++){
			System.out.print("*");
		}
		System.out.println();
	}
}