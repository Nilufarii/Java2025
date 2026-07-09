//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
   int [] numbers ={200 , 155, 64, 72 , 100 , 127};

    sort(numbers);
    // swapNumbers(numbers);
    //max(numbers);


}

private static void sort(int[] numbers) {
    int [] original = new int[numbers.length];
    int temp = 0;
    for (int i = 0; i< numbers.length ; ++i){
        original[i] = numbers[i];
    }
    for(int i = 0; i< numbers.length-1 ; ++i){
        for(int j = i+1; j < numbers.length ; ++j){
            if(numbers[i] > numbers[j]){
                temp = numbers[j];
                numbers[j] = numbers[i];
                numbers[i] = temp;
            }
        }

    }
    for(int a : numbers){
        System.out.print(a + " ");
    }
}

private static void swapNumbers(int[] numbers) {
    int [] swaped_numbers = new int[numbers.length];
    //max(numbers);
    System.out.println("Original");
    for(int num: numbers){
        System.out.print(num + " ");
    }
    for (int i = 0; i< numbers.length ; ++i){
        if(i==0){
            swaped_numbers[i] = numbers[i+3];
        } else if (i == 3) {
            swaped_numbers[i] = numbers[i-3];
        }else{
            swaped_numbers[i] = numbers[i];
        }
    }
    System.out.println("\nSwapped");
    for(int num:swaped_numbers){
        System.out.print(num + " ");
    }
}

private static void max(int[] numbers) {
    int max = 0;
    max = numbers[0];
    for(int num : numbers) {
        if (num > max) {
            max = num;
        }
       }
    System.out.println("Maximum Number =" + max);
}

