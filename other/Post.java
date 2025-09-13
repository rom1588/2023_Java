//23AJ119 •½’ËŸ©–ç
public class Post{
	public static String getCode(String str1, String str2){
		String a = str1 + "-" + str2;
		return a;
	}
	public static String getBoundary(int length, String symbol){
		String s = "";
		for(int i = 0; i < length; i++){
			s = s + symbol;
		}
		return s;
	}
}