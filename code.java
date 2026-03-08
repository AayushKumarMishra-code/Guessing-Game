import java.util.Scanner;
class Guesser{
    int gnum;
    int gussingName() {
        System.out.println("Guesser, please guess a number: ");
        Scanner scan= new Scanner(System.in);
        gnum = scan.nextInt();
        return gnum;
    }
}
class Player{
    int pnum;
    int predictingNum() {
        System.out.println("Player, please guess a number: ");
        Scanner scan = new Scanner(System.in);
        pnum = scan.nextInt();
        return pnum;
    }
}

class Umpire{
    int numFromguesser;
    int numFromplayer1;
    int numFromplayer2;
    int numFromplayer3;
    void collectingNumfromGusser() {
        Guesser g = new Guesser();
        numFromguesser = g.gussingName();
    }
    
    void collectingNumfromPlayers() {
        Player p1 = new Player();
        Player p2 = new Player();
        Player p3 = new Player();
        numFromplayer1 = p1.predictingNum();
        numFromplayer2 = p2.predictingNum();
        numFromplayer3 = p3.predictingNum();
    }
    
    void comparing() {
        if(numFromguesser== numFromplayer1){
            System.out.println("Player1 has won the game");
            
        }
        
        else if(numFromguesser== numFromplayer2){
            System.out.println("Player2 has won the game");
            
        }
        else if(numFromguesser== numFromplayer3){
            System.out.println("Player3 has won the game");
            
        }
        else{
            System.out.println("No one won, game lost. Try Again!!!!");
        }
    }
}

public class GuesserGameApp
{
	public static void main(String[] args) {
		Umpire u= new Umpire();
		u.collectingNumfromGusser();
		u.collectingNumfromPlayers();
		u.comparing();
	}
}

