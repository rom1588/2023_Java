//23AJ119 •½’ËŸ©–ç
import jp.tdu.util.RandomNumber;
public class Omikuji{
	public static String getWelcomeMessage(String name){
		String welcome_message = name + "‚³‚ñ‚Ì¡“ú‚Ì‰^¨‚Í";
		return welcome_message;
	}
	public static String getMessage(int number){
		String[] omikuji_message = {"‘å‹g","’†‹g","¬‹g","––‹g","‹¥","‘å‹¥"};
		return omikuji_message[number];
	}
	public static String getRandomMessage(){
		int omikuji_number = RandomNumber.nextInt(6);
		String omikuji = (Omikuji.getMessage(omikuji_number) + "‚Å‚·");
		return omikuji;
	}
	public static void consult(String name){
		System.out.println(Omikuji.getWelcomeMessage(name) + Omikuji.getRandomMessage());
	}
}