import jp.tdu.util.RandomNumber;
public class Janken{
	public static String getHandSign(int number){
		String[] handSigns = {"グー","チョキ","パー"};
		return handSigns[ number ];
	}
	public static void printIntroduction(){
		for (int i = 0; i < 3; i++){
			System.out.println(Janken.getHandSign(i) + ":" + i);
		}
	}
	public static void printInputMessage(){
		System.out.print("ジャンケンの番号を入力してください：");
	}
	public static void printResultMessage(int player, int computer){
		int gu = 0;
		int choki = 1;
		int pa = 2;
		String message = "";
		if(player == computer){
			message = "あいこ";
		}else if((player == gu)&&(computer == choki)){
			message = "人間の勝ち";
		}else if((player == gu)&&(computer == pa)){
			message = "計算機の勝ち";
		}else if((player == choki)&&(computer == gu)){
			message = "計算機の勝ち";
		}else if((player == choki)&&(computer == pa)){
			message = "人間の勝ち";
		}else if((player == pa)&&(computer == gu)){
			message = "人間の勝ち";
		}else if((player == pa)&&(computer == choki)){
			message = "計算機の勝ち";
		}
		System.out.print(message);
	}
	public static void pon(int player){
		if((player >= 0)&&(player <= 2)){
			String playerHand = Janken.getHandSign(player);
			System.out.println("人間：" + playerHand);
			int computer = RandomNumber.nextInt(3);
			String computerHand = Janken.getHandSign(computer);
			System.out.println("計算機：" + computerHand);
			Janken.printResultMessage(player,computer);
		}else{
			System.out.println("0以上、2以下を入力してください");
		}
	}
}