//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //IO.println("Please Enter FileName:");
    String name = IO.readln("Please Enter YourName:");
    IO.println(name);

    int firstNumber = Integer.parseInt(IO.readln("Please Enter First Number:"));
    int secondNumber = Integer.parseInt(IO.readln("Please Enter Second Number:"));

    int sum = firstNumber + secondNumber;
    IO.println("Sum is:" + sum);


}
