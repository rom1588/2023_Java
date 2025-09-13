import jp.tdu.util.KeyboardReader;
public class A10_5{
	public static void main(String[] args){
		Janken.printIntroduction();
		Janken.printInputMessage();
		System.out.print("0ˆÈã2ˆÈ‰º‚Ì”š‚ğ“ü—Í‚µ‚Ä‚­‚¾‚³‚¢F");
		int player = KeyboardReader.readInt();
		if (player >= 0 && player <= 2){
			String playerHand = Janken.getHandSign(player);
			System.out.println("lŠÔF" + playerHand);
		} else {
			System.out.println("0ˆÈã2ˆÈ‰º‚Å“ü—Í‚µ‚Ä‚­‚¾‚³‚¢");
		}
	}
}