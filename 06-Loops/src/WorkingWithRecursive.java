void main() {
    System.out.println(sum(10 , 0));
    //System.out.println(sum(1 , 0));

}
//int sum(int i , int sum){
//    if(i<=10)return sum;
//    System.out.println(sum);
//    return sum(i+1 , sum)+i;
//
//}
int sum(int i , int sum){
    if(i<=0)return sum;
    return sum(i-1 , sum)+i;

}