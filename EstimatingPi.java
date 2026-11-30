public class EstimatingPi {
    public static void main(String []args){
        Fraction MILU = new Fraction( 355, 113 );
        
        final double EPSILON = Math.abs( Math.PI - MILU.toDouble() );
        
        
        // initial guess
        Fraction guess = new Fraction(3,1);
        
        //adding and substracting
        while(Math.abs(Math.PI - guess.toDouble()) >= EPSILON){
              if(guess.toDouble() < Math.PI){
             
                 guess.setNum(guess.getNum()+1);
                 
              }else{
				  
                 guess.setDenom(guess.getDenom()+1);
                  
              }
        }
        Fraction Final = new Fraction(guess.getNum(), guess.getDenom());
        System.out.println(Final);
    }
}
