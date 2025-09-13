public class A5_7{
	public static void main(String[] args){
		paint("ğ“ú‚Í", "‰J‚Å‚µ‚½");
		String s = "¡“ú‚Í";
		paint(s, "°‚ê‚Å‚·");
		String s1 = "“Ü‚è‚Å‚·";
		paint("–¾“ú‚Í", s1);
		paint(s, s1);
		
	}
	public static void paint(String message1 , String message2){
		System.out.print(message1);
		System.out.println(message2);
	}
}
	