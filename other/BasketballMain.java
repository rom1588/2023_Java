//23AJ119 平塚洸也
public class BasketballMain{
	public static void main(String[] args){
		System.out.println("バスケットボールゲーム");
		System.out.print(Basketball.getInputMessage());
		int distance = Basketball.getDistance();
		System.out.println("ショット");
		int ball = Basketball.shot();
		System.out.println(Basketball.getMessage(ball));
		System.out.println(Basketball.getResult(ball, distance));
	}
}