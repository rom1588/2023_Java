//23AJ119 •½’ËŸ©–ç
public class PostMain{
	public static void main(String[] args){
		String boundary1 = Post.getBoundary(8, "=");
		String boundary2 = Post.getBoundary(3, "-");
		String code1 = Post.getCode("100", "0001");
		String code2 = Post.getCode("120", "8551");
	
		System.out.println(boundary1);
		System.out.println(code1);
		System.out.println(boundary2);
		System.out.println(code2);
		System.out.println(boundary1);
	}
}