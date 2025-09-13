public class A5_9{
	public static void main(String[] args){
		paint(3, "*");
		paint(5, "+");
	}
	public static void paint(int number, String message){
		for(int i = 0; i < number; i++){
			System.out.print(message);
		}
		System.out.println();
	}
}