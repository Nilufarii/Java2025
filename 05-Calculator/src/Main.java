//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    int firstNumber =Integer.parseInt(IO.readln("Please Enter firstNumber: "));
    int secondNumber =Integer.parseInt(IO.readln("Please Enter secondNumber: "));

    String operation =IO.readln("Please Enter numberOfOperation: " +
            " 1)Sum  2)Minus 3)division 4)multiplication  ");

        switch (operation){
            case("1"):
                System.out.println(firstNumber + "+" + secondNumber + "=" + sum(firstNumber,secondNumber));
                break;
            case("2"):
                System.out.println(firstNumber + "-" + secondNumber + "=" + minus(firstNumber,secondNumber));
                break;
            case("3"):
                System.out.println(firstNumber + "/" + secondNumber + "=" + division(firstNumber , secondNumber));
                System.out.println("Reminder of division is: " + remainder(firstNumber , secondNumber));
                break;
            case("4"):
                System.out.println(firstNumber + "*" + secondNumber + "=" + multiplication(firstNumber,secondNumber));
                break;


    }


}
int sum(int firstNumber , int secondNumber){
   return firstNumber+secondNumber;
}

int minus(int firstNumber , int secondNumber){
    return firstNumber-secondNumber;
}

int division(int firstNumber , int secondNumber){
    return firstNumber / secondNumber;
}

int remainder(int firstNumber , int secondNumber){
    return firstNumber % secondNumber;
}
int multiplication(int firstNumber , int secondNumber){
    return firstNumber * secondNumber;
}


