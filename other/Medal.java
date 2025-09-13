import jp.tdu.util.RandomNumber;
public class Medal{
	public static int getNumber(){
		int number = RandomNumber.nextInt(3);
		number = number + 1;
		return number;
	}
	public static String getName(int number){
		String[] name = {"‹à", "‹â", "“º"};
		return name[number];
	}
	public static int getScore(int number){
		number = number * 5;
		return number;
	}
}