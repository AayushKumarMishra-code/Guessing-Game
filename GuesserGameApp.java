import java.util.Scanner;
/**
 * Using this class you can create a gusser object.
 */
 class Guesser{
    int gnum;
    /**
     * Using gussingName method we can take the number from the guesser.
     * @param    No parameter needed.
     * @return Integer.   
     */
    int gussingName() {
        System.out.println("Guesser, please guess a number: ");
        Scanner scan= new Scanner(System.in);
        gnum = scan.nextInt();
        return gnum;
    }
}

    /**
    Player class help us to create player object.  
     */
 class Player{
    int pnum;

    /**
     * Using predictingNum method we can take the number from the players.
     * @param    No parameter needed.
     * @return Integer.   
     */
    int predictingNum() {
        System.out.println("Player, please guess a number: ");
        Scanner scan = new Scanner(System.in);
        pnum = scan.nextInt();
        return pnum;
    }
}

    /**
     * Using Umpire, a umpire object can compare the numbers given by Guesser and Players .   
     */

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

/**
     * GuesserGameApp is name of the class where the main method is present.
     */

public class GuesserGameApp
{
	public static void main(String[] args) {
		Umpire u= new Umpire();
		u.collectingNumfromGusser();
		u.collectingNumfromPlayers();
		u.comparing();
	}
}

