void main() {
 byte b =127;
 short s = 12345;
 int i = 123456789;
 long l = 987654321;

 short bToShort = b;
 int sToInt = s;
 byte lToByte = (byte) l;
 IO.println("Long To Byte is:"+lToByte);

 float f = 2.1234567f;
 double d =2.987654321;

 byte valueNumber1 = 127;
 byte valueNumber2 = 14;
 byte sum = (byte) (valueNumber1+valueNumber2);
 IO.println(sum);

 char c = 'd';
 char ch = (char) (c+3);
 char fa ='ب';

 System.out.println((char)(fa+2));
 System.out.println(ch);



}