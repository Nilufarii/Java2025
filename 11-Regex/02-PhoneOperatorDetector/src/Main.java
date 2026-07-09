//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Scanner scanner = new Scanner(System.in);
    Pattern pattern = Pattern.compile("^09\\d{9}$");
    Pattern HamrahAval = Pattern.compile("^(091|099[0,4])");
    Pattern Irancell = Pattern.compile("^(093|090[1,5])");
    Pattern Ritel = Pattern.compile("^(092[0-2])");

    while (true) {
        IO.println("Please Enter Your PhoneNumber! (type 'exit' to quit!)");
        String phoneNumber = scanner.nextLine();
        if(phoneNumber.equalsIgnoreCase("exit")){
            break;
        }
        Matcher matcher = pattern.matcher(phoneNumber);
        if (matcher.matches()) {
           // Matcher matcher1 = HamrahAval.matcher(phoneNumber);
            if (HamrahAval.matcher(phoneNumber).find()) {
                IO.println("Your PhoneNumber Is HamrahAval!");
                break;
            } else if (Irancell.matcher(phoneNumber).find()) {
                IO.println("Your PhoneNumber Is Irancell!");
                break;
            } else if (Ritel.matcher(phoneNumber).find()) {
                IO.println("Your PhoneNumber Is Ritel!");
                break;
            }
            else {
                IO.println("Unknown Operator!");
                break;
            }

        } else {
            System.err.println("PhoneNumber is invalid!");
        }

    }


}
