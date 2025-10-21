import java.util.*;
public class Main {
    public static void main(String[] args) {
        String[][]tic=new String[3][3] ;
   Scanner input=new Scanner(System.in);
     
    System.out.println("player 1 X or o");
    String player1= input.nextLine();

    if (player1.equalsIgnoreCase("X")) {
       System.out.println("tu choiser x donc l'autre player est (o)");
        String player2="o";
    }else if (player1.equalsIgnoreCase("o")){
        System.out.println("tu choiser o donc l'autre player est (x)");
        String player2="x";
    }else{
        do {
            System.out.println("tu doit choiser x ou o");
             player1= input.nextLine();

             if (player1.equalsIgnoreCase("X")) {
       System.out.println("tu choiser x donc l'autre player est (o)");
        String player2="o";
    }else if (player1.equalsIgnoreCase("o")){
        System.out.println("tu choiser o donc l'autre player est (x)");
        String player2="x";
    }

        } while (!player1.equalsIgnoreCase("X")&& !player1.equalsIgnoreCase("o") );
        
    }

      for (int i = 0; i < 5; i++) {
        System.out.println("player avec x enter position que vous voullez");
        int x=input.nextInt();
        input.nextLine();
        int y=input.nextInt();
        input.nextLine();
        while(tic[x][y] != null && tic[x][y].equals("")){
        tic[x][y]="x";
        }
            System.out.println("player avec 0 enter position que vous voullez");
           int  w=input.nextInt();
            input.nextLine(); 
            int z=input.nextInt();
            input.nextLine();
            if(tic[x][y] != null && tic[w][z].equals("")){
            tic[w][z]="o";
            }
       
         
      }
              if (tic[0][0].equalsIgnoreCase("x")&&tic[0][1].equalsIgnoreCase("x")&&tic[0][2].equalsIgnoreCase("x")) {
            System.out.println("player with x is win");
        }
    }
}