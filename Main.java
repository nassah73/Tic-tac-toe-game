import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
         String[][]tic=new String[3][3];
          for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tic[i][j]="0";
            }
          }
       
         System.out.println("player 1 : x/o");
         String player1= input.nextLine();
            if (player1.equalsIgnoreCase("x")) {
                System.out.println("you choice x so player 2 (o)");
                String player2="o";

            }else if (player1.equalsIgnoreCase("o")){
               System.out.println("you choice o so player 2 (x)");
                String player2="x";
            }
          /*    while (i<5) {
                System.out.println("player avec x enter pos");
                int x=input.nextInt(); input.nextLine();
                int y=input.nextInt(); input.nextLine();
                if (tic[x][y].equalsIgnoreCase("0")) {
                   tic[x][y]="x" ;
                }else{
                    System.out.println("ah la place est plien");
                }

                 System.out.println("player avec 0 enter pos");
                int w=input.nextInt(); input.nextLine();
                int z=input.nextInt(); input.nextLine();
                if (tic[w][z].equalsIgnoreCase("0")) {
                   tic[w][z]="o" ;
                }else{
                    System.out.println("ah la place est plien");
                }
                
             }*/
             for (int i = 0; i < 5; i++) {
                System.out.println("player avec x enter pos");
                int x=input.nextInt(); input.nextLine();
                int y=input.nextInt(); input.nextLine();
                if (tic[x][y].equalsIgnoreCase("0")) {
                   tic[x][y]="x" ;
                   int k=0;
                   int t=1;
                   int m=2;
                   if (tic[k][0].equalsIgnoreCase("x")&& tic[k][1].equalsIgnoreCase("x") &&tic[k][2].equalsIgnoreCase("x")|| tic[t][0].equalsIgnoreCase("x")&& tic[t][1].equalsIgnoreCase("x") &&tic[t][2].equalsIgnoreCase("x")||tic[m][0].equalsIgnoreCase("x")&& tic[m][1].equalsIgnoreCase("x") &&tic[m][2].equalsIgnoreCase("x")|| tic[k][k].equalsIgnoreCase("x") &&tic[t][t].equalsIgnoreCase("x")|| tic[m][m].equalsIgnoreCase("x")) {
                    System.out.println("player x you wen");
                    break;
                   }
                   if (tic[0][k].equalsIgnoreCase("x")&& tic[1][k].equalsIgnoreCase("x") &&tic[2][k].equalsIgnoreCase("x")|| tic[0][t].equalsIgnoreCase("x")&& tic[1][t].equalsIgnoreCase("x") &&tic[2][t].equalsIgnoreCase("x")||tic[0][m].equalsIgnoreCase("x")&& tic[1][m].equalsIgnoreCase("x") &&tic[2][m].equalsIgnoreCase("x")) {
                    System.out.println("player x you wen");
                    break;
                   }

                }else{
                    System.out.println("ah la place est plien");
                }

                 System.out.println("player avec o enter pos");
                int w=input.nextInt(); input.nextLine();
                int z=input.nextInt(); input.nextLine();
                if (tic[w][z].equalsIgnoreCase("0")) {
                   tic[w][z]="o" ;
                   int k=0;
                   int t=1;
                   int m=2;
                   if (tic[k][0].equalsIgnoreCase("x")&& tic[k][1].equalsIgnoreCase("x") &&tic[k][2].equalsIgnoreCase("x")|| tic[t][0].equalsIgnoreCase("x")&& tic[t][1].equalsIgnoreCase("x") &&tic[t][2].equalsIgnoreCase("x")||tic[m][0].equalsIgnoreCase("x")&& tic[m][1].equalsIgnoreCase("x") &&tic[m][2].equalsIgnoreCase("x")|| tic[k][k].equalsIgnoreCase("x") &&tic[t][t].equalsIgnoreCase("x")|| tic[m][m].equalsIgnoreCase("x")) {
                    System.out.println("player x you wen");
                    break;
                   }
                   if (tic[0][k].equalsIgnoreCase("x")&& tic[1][k].equalsIgnoreCase("x") &&tic[2][k].equalsIgnoreCase("x")|| tic[0][t].equalsIgnoreCase("x")&& tic[1][t].equalsIgnoreCase("x") &&tic[2][t].equalsIgnoreCase("x")||tic[0][m].equalsIgnoreCase("x")&& tic[1][m].equalsIgnoreCase("x") &&tic[2][m].equalsIgnoreCase("x")) {
                    System.out.println("player x you wen");
                    break;
                   }

                }else{
                    System.out.println("ah la place est plien");
                }
             }
    }
}