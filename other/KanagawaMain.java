public class KanagawaMain{
	public static void main(String[] args){
		for(int i = 0; i < 12; i++){
			int month = i + 1;
			int rainfall = Kanagawa.getRainfall(month);
			System.out.println(month + "ŒŽ" + rainfall + "mm");
		}
	}
}