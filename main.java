import java.util.*;
class Main {
    public static void main(String[] args) {
        Board board=new Board(3);
        Player p1=new Player("Aman",'0');
        Player p2=new Player("Raman",'*');
        Player p[]=new Player[2];
        p[0]=p1;
        p[1]=p2;
        Game game=new Game(board.getGrid(),2,p);
        Scanner sc = new Scanner(System.in);
        String status ="Continue";
        while(status.equals("Continue")){
            System.out.println("Enter row");
            int row=sc.nextInt();
            System.out.println("Enter column");
            int col=sc.nextInt();
            status=game.makeMove(row,col);
            if(status.equals("Continue")){
                continue;
            }
            else{
                break;
            }
        }
       
        System.out.println(status); 
        
    }
}
    class Move{
        int row;
        int col;
        char symbol;
        Move(int row,int col,char symbol){
            this.row=row;
            this.col=col;
            this.symbol=symbol;
        }
        boolean markMove(char board[][]){
            if(board[row][col]!='\u0000'){
                return false;
            }
            board[row][col]=symbol;
            return true;
        }
    }
    class Player{
        String name;
        char symbol;
        Player(String name,char symbol){
            this.name=name;
            this.symbol=symbol;
        }
        char getSymbol(){
            return symbol;
        }
    }
    class Game{
        char mat[][];
        Player player[];
        int currentPlayerIndex;
        WinningStrategy ws;
        int movesPlayed;
        Game(char [][]board,int playersCount,Player player[]){
            mat=board;
            this.player=player;
            currentPlayerIndex=0;
            ws=new WinningStrategy(board.length);
            movesPlayed=0;
        }
        public  String makeMove(int row,int col){
                Move move=new Move(row,col,player[currentPlayerIndex].getSymbol());
                 // ✅ FIX: check invalid move
                    if (!move.markMove(mat)) {
                        return "Invalid move";
                    }
                movesPlayed++;
                int playerValue=currentPlayerIndex==0? 1 : -1;
                boolean win=ws.checkWinner(row,col,playerValue);
                if(win==true){
                    String ans="player ";
                    ans+=player[currentPlayerIndex].name+" won";
                    return ans;
                }
                if(movesPlayed==mat.length * mat.length){
                    return "Draw";
                }
                currentPlayerIndex++;
                currentPlayerIndex=currentPlayerIndex%2;
            // }
            return "Continue";
            
        }
    }
    class WinningStrategy {
    private int[] rows;
    private int[] cols;
    private int diagonal;
    private int antiDiagonal;
    private int size;

    public WinningStrategy(int n) {
        rows = new int[n];
        cols = new int[n];
        size = n;
    }

    public  boolean checkWinner(int row, int col, int playerValue) {
        rows[row] += playerValue;
        cols[col] += playerValue;

        if (row == col) diagonal += playerValue;
        if (row + col == size - 1) antiDiagonal += playerValue;

        if (Math.abs(rows[row]) == size ||
            Math.abs(cols[col]) == size ||
            Math.abs(diagonal) == size ||
            Math.abs(antiDiagonal) == size) {
            return true;
        }

        return false;
    }
}
    class Board{
        char grid[][];
        int size;
        public Board(int size){
            grid=new char[size][size];
        }
        public  char[][] getGrid(){
            return grid;
        }
    }
    
