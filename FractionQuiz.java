import java.util.Scanner;

   //import random? 1-9 or math.random AND RANDOM OPERATOR
   // array[] for  +/ - *S
   //set constructor producing random num&denom
   //import scanner to read user's ans
   // if statment for comparison
   // lowest term is the correct ans
   // calculate the percentage of accuracy
  /* int denom = FractionQuiz.current().nextInt(10); 
   * 1. set the game(4q and 8fr intotal and scanner) 4q 1q method
   * 2. check ans, scanner& comparison*/
   
   // call two fraction
public class FractionQuiz {

      public static void main(String[] args) {
		System.out.print("Let the Fraction Quiz Begin.");
		System.out.println("Answers should be in lowest terms. Good luck!");
        System.out.println();
        
        
        Scanner in = new Scanner(System.in);
        int total = 0;
        int score = 0;
        boolean playing = true;
        
        while(playing){
        
      
        Fraction f1 = new Fraction();
        Fraction f2 = new Fraction();

        String[] operator = {"+", "-", "*", "/"};
        int i = (int)(Math.random() * 4);
        
        System.out.println();
        System.out.print(f1 + " " + operator[i] + " " + f2 +" = ");
        
        
        // Later: calculate correct answer
        Fraction truevalue;
        
        //WRONG: int truevalue;
        
        if (i == 0) {
            
                truevalue = Fraction.add(f1, f2); 
                
        } else if (i == 1) {
            
                truevalue = Fraction.subtract(f1, f2);
                
        } else if (i == 2) {
            
                truevalue = Fraction.multiply(f1, f2);
                
        } else {
            
                truevalue = Fraction.divide(f1, f2);
                
        }
        // Later: read user's answer
          String input = in.next();
          
          
        if(input.equals("quit")){
            
            playing = false;
            
        }else{
			
            Fraction answer = new Fraction(input);
            
                total++;
          // Later: check if correct
            if(truevalue.equals(answer)){
                score++;
                System.out.println("Correct!");
            }else{
              System.out.println("Wrong! This ans was " + truevalue);
            }  
        }
        
        
        
        
    }
        int  finalscore = score/total;
        double percentage = (double) score / total * 100;
        int finalfinal = (int) percentage;
        System.out.printf("You answered correctly %d / %d, for a score %d of percent ", 
        score, total, finalfinal);
}
}
