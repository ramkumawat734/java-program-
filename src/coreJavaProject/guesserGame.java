package coreJavaProject;

import java.util.Scanner;

class  gusser{
      int  gusserNum;
      public  int GN(){
          Scanner sc = new Scanner(System.in);
          gusserNum= sc.nextInt();
          return gusserNum;
      }
  }

class  player{
    int  playerNum;
    public  int PN(){
        //System.out.println("please guasse a number:");
        Scanner sc = new Scanner(System.in);
        playerNum= sc.nextInt();
        return playerNum;
    }
}

class  umpire{

    int p1;
    int p2;
    int p3;
    int gusse;

    public  void collectNumFromGusser(){
        gusser gu = new gusser();
        System.out.println("please guasse the number");
        gusse= gu.GN();
    }

    public  void  collectNumFromPlayer(){
        player play1 = new player();
        System.out.println("palyer1 please guasse a number:");
         p1 =play1.PN();


        player play2 = new player();
        System.out.println("palyer2 please guasse a number:");
        p2 =play2.PN();

        player play3 = new player();
        System.out.println("palyer3 please guasse a number:");
        p3 =play3.PN();

    }

    public  void campare(){

        if (gusse==p1){
            if (gusse==p2 && gusse==p3){
                System.out.println("congretulation all player on the match");
            }
            else if (gusse==p2){
                System.out.println("player1 and player2 won the match");
            }
            else if (gusse==p3){
                System.out.println("player1 and player3 won the match");
            }
            else System.out.println("player1 won the match");
        }
        else if (gusse==p2) {
            if (gusse==p3) System.out.println("player2 and player3 won the match");
            else System.out.println("player2 won the match");
        }
        else if (p3==gusse) {
            System.out.println("player3 won the match");
        }
        else System.out.println("all the player lost the match");
    }

}
public class guesserGame {
    public static void main(String[] args) {

        umpire um = new umpire();
        um.collectNumFromGusser();
        um.collectNumFromPlayer();
        um.campare();
    }
}
