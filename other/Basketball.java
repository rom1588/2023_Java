//23AJ119 平塚洸也
import jp.tdu.util.KeyboardReader;
import jp.tdu.util.RandomNumber;
public class Basketball{
	public static String getInputMessage(){
		return "ゴールまでの距離（1～4）を入力してください：";
	}
	public static int getDistance(){
		return KeyboardReader.readInt();
	}
	public static int shot(){
		int a = RandomNumber.nextInt(6);
		a = a - 1;
		return a;
	}
	public static String getMessage(int ball){
		if(ball < 0){
			return "ボールは相手に落とされました";
		}else if(ball == 0){
			return "ボールは真上にあがりました";
		}else {
			return ("ボールが" + ball + "飛びました");
		}
	}
	public static String getResult(int ball, int distance){
		if(ball == distance){
			return "ゴールしました　おめでとう";
		}else{
			return "ゴールしませんでした　残念でした";		}
	}
}
