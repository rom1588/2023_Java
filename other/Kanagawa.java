public class Kanagawa{
	public static int getRainfall(int month){
		int fall = 0;
		if (month == 1){
			fall = 47;
		}else if(month == 2){
			fall = 98;
		}else if(month == 3){
			fall = 219;
		}else if(month == 4){
			fall = 156;
		}else if(month == 5){
			fall = 114;
		}else if(month == 6){
			fall = 114;
		}else if(month == 7){
			fall = 368;
		}else if(month == 8){
			fall = 274;
		}else if(month == 9){
			fall = 198;
		}else if(month == 10){
			fall = 210;
		}else if(month == 11){
			fall = 128;
		}else if(month == 12){
			fall = 135;
		}
		return fall;
	}
}