import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner scanner=new Scanner(System.in);

        String secretWord="intelligent";
        int maxAttempts= 10;
        int  attempts= 0;
        boolean isWordGuessed= false;

        char[] guessedLetters= new char[secretWord.length()];

        for (int i = 0; i < guessedLetters.length; i++) {

            guessedLetters[i]='_';

        }
         while (!isWordGuessed && attempts < maxAttempts) {

            System.out.println("Word to guess: " + String.valueOf(guessedLetters) + " ( " + secretWord.length() + " letters)" );

            System.out.println("Please, Write a letter");

            char letter= Character.toLowerCase(scanner.next().charAt(0));

            boolean correctLetter= false;

            for (int i= 0; i< secretWord.length(); i++){

                if(secretWord.charAt(i)== letter){
                    guessedLetters[i]= letter;
                    correctLetter= true;

                }        
            }
            if(!correctLetter){

                attempts ++;

                System.out.println("!The letter is wrong, You have " + (maxAttempts - attempts) + " attempts left");
            }

            if(String.valueOf(guessedLetters).equals(secretWord)){
                isWordGuessed=true;
                System.out.println("!Congrats, You guessed the secret word: "+ secretWord);
            }
                   
        }  

        if(!isWordGuessed){
            System.out.println("You have run out of attempts, Game Over!");
        }
        scanner.close();
          
    }
}
