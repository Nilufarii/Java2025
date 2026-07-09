//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
   //shomarande();
   //getExitOnExit();
   //exitOnDoWhileExit();
   workingWithContinue();


}

private static void getExitOnExit() {
   String input = IO.readln("Enter Exit To Exit From Here!...");
   //input != "exit"
   while(!input.equals("exit")){
      System.out.println(input);
      input = IO.readln("Enter Exit To Exit From Here!...");

   }
}
private static void exitOnDoWhileExit(){
   String input;
   do{
       input = IO.readln("Enter Exit To Exit From Here!...");
       System.out.println(input);
   } while(!(input.equals("exit")));

}

private static void workingWithContinue(){
   int i=0;
   while(i<20){
      ++i;
      if(i==10){
         continue;
      }
      if(i==15){
         break;
      }
      System.out.println(i);


   }
}


private static void shomarande(){
   int i=10;
   while(i>0){
      System.out.println("Nilufar");
      System.out.println(i--);
      System.out.println(--i);

   }

 }
 


