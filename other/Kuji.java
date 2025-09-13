import jp.tdu.util.RandomNumber;
public class Kuji{
	public static int getNumber(){
		int number = RandomNumber.nextInt(4);
		return number;
	}
	public static String getPrize(int number){
		String[] prize = {"ストラップ", "おかし", "ぬいぐるみ", "フィギュア"};
		return prize[number];
	}
}