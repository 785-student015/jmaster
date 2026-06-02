package lecture1.algorithm;
import java.util.Scanner;
public class starts {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		int num;
	
	while(true) {
		System.out.println("1～5の数字を入力してください：");
		num = sc.nextInt();
		if(num>0 && num<6) {
			break;
		}System.out.println("エラー：1～5を入力してください");
	}System.out.println(makeStar(num));
	sc.close();
	}
	public static String makeStar(int num) {
		String result="";
		for(int i=0;i<num;i++) {
			result += "★";
		}for(int i=num;i<5;i++){
			result = result+"☆";
		}
		return result;
	}
}
