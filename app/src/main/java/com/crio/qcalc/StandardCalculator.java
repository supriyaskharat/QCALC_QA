package com.crio.qcalc;

public class StandardCalculator {

    public static void getVersion(){
        System.out.println("Standard Calculator 1.0");
          //  return 1;
    }
    protected double result;
        
                   
           
public double getResult() {

    return result;

}

public void setResult(int value) {

    this.result = value;
}


      //  System.out.println("Standard Calculator 1.0");
 
public final void add(double num1, double num2){

    double result = num1 + num2;

    if((result == Double.MAX_VALUE) || (result == Double.POSITIVE_INFINITY)){

        throw new ArithmeticException("Double overflow");

    }

    this.result = result;

}




public final void subtract(double num1, double num2){

    double result = num1 - num2;

    if((result == -Double.MAX_VALUE) || (result == Double.NEGATIVE_INFINITY)){

        throw new ArithmeticException("Double overflow");

    }

    this.result = result;

}



public final double multiply(double num1, double num2) {
    double result = num1 * num2;

    if((result == Double.MAX_VALUE) || (result == Double.POSITIVE_INFINITY) ||(result == Double.NEGATIVE_INFINITY) ){

        throw new ArithmeticException("Double overflow");

    }

    return this.result = result;
    
}


public final void divide(double num1, double num2){

    if(num2 == 0.0){

        throw new ArithmeticException("Divide By Zero");

    }

    result = num1 / num2;

}


/*public final void divide(double num1, double num2) {
    double result = num1 / num2;

    if((result == Double.MAX_VALUE) || (result == Double.POSITIVE_INFINITY)){

        throw new ArithmeticException("Double overflow");

    }

    this.result = result;
}*/
    }







