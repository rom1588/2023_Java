public class A9_5{
	public static void main(String[] args){
	int[] scores = {90,80,60,50};
		//‡Œv‚ğ‹‚ß‚Ü‚·
		int sum = 0;
		for(int i = 0; i < scores.length; i++){
			sum = sum + scores[i];
		}
		int avg = 0;
		avg = sum / scores.length;
		System.out.println("•½‹Ï:" + avg);
	}
}