void main() {
    Scanner input = new Scanner(System.in);
//    System.out.println("Please Enter Salam: ");
//    String string = input.nextLine();
//    System.out.println("The input from scanner is:" + string);

    System.out.print("Please Enter a firstNumber:");

    short firstValue = input.nextShort();
    //short secondValue = Short.parseShort(input.nextLine());
    System.out.print("Please Enter a secondNumber:");
    short secondNumber = input.nextShort();
    int sum = firstValue + secondNumber;
    System.out.println(firstValue + "+" + secondNumber+ "=" + sum);


    input.close();

}