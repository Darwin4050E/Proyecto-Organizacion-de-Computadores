package ec.edu.espol;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static int[] createBoard(int size) {
        return new int[size];
    }

    public static void putTreasures(int[] board){
        double sliceBoard = Math.floor(board.length * 0.3);
        int count = (int) sliceBoard;
        while(count > 0){
            int randomNumber = (int) (Math.random() * sliceBoard);
            if(board[randomNumber] == 0){
                board[randomNumber] = -1;
            }
            count -= 1;
        }
    }

    public static void fillBoard(int[] board){
        for(int i = 0; i < board.length; i++){
            if(board[i] == 0){
                board[i] = (int) ((Math.random() * 91) + 10);
            }
        }
    }

    public static int[] createInitializeBoard(int size){
        int[] board = createBoard(size);
        putTreasures(board);
        fillBoard(board);
        return board;
    }

    public static boolean validateBoardSize(int size){
        if(size > 20 && size < 120){
            return true;
        }
        return false;
    }

    public static boolean validateMovement(int boxes){
        if(boxes >= 1 && boxes <= 6){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        int turno = 1;

        System.out.println("Bienvenido al juego de las casillas!");

        System.out.println("Ingresa el tamaño del tablero [20-120]: ");
        int sizeBoard = sc.nextInt();

        while(!validateBoardSize(sizeBoard)){
            System.out.println("Ingresa un tamaño correcto [20-120]: ");
            sizeBoard = sc.nextInt();
        }

        int[] board = createInitializeBoard(sizeBoard);

        while(true){
            if(turno == 1){
                System.out.println("Ingresa un movimiento[1-6]: ");
                int userMovement = sc.nextInt();
                while (!validateMovement(userMovement)) {
                    System.out.println("Ingresa un tamaño correcto [20-120]: ");
                    sizeBoard = sc.nextInt();
                }
                turno += 1;
            }else{


                turno -= 1;
            }

        }

    }
}