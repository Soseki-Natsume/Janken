package janken;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Janken {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] hands = {"グー","チョキ","パー"};
        int playerHand;
        while (true) {
            System.out.println("じゃんけん…");
            System.out.println("グー:0, チョキ:1, パー:2");
            try {
            	playerHand = sc.nextInt();
            } catch (InputMismatchException e) {
            	System.out.println("整数値で入力してください");
            	sc.nextLine();
            	continue;
            }
            int computerHand = (int)(Math.random()*3);
            Judge judge = new Judge(playerHand, computerHand);
            Result result = judge.result();
	        if (result == Result.INVALID) {
	            System.out.println(Result.INVALID);
	            continue;
	        }
            System.out.println("プレイヤー:" + hands[playerHand]);
            System.out.println("コンピューター:" + hands[computerHand]);
            System.out.println("結果:" + result);
    	    //if (result != Result.DRAW) break; じゃんけんを1回のみにする。
            sc.close();
        }
    }
}

