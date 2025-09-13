public class A6_6{
	public static void main(String[] args){
		String s = getMessage(3,"+");
		System.out.println(s);
		String s1 = getMessage(5,"*");
		System.out.println(s1);
	}
	public static String getMessage(int number, String str){
		String message = "";
		for(int i = 0; i < number; i++){
			message = message + str;//今回連結を指定されたのでこの書き方だが、System.out.println(str);の書き方でも問題ない。ついでにmessage += str;でも動作する。
		}
		return message;
	}
}