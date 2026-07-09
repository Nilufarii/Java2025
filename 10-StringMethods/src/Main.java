//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
  String s = "My Name Is Nilu";

  System.out.println(s);
  System.out.println(s.length());
  System.out.println(Arrays.toString(s.getBytes(StandardCharsets.UTF_8)));
  System.out.println(Arrays.toString(s.toCharArray()));
  System.out.println(s.toLowerCase());
  System.out.println(s.toUpperCase());
  System.out.println(s.charAt(11));
  System.out.println(s.chars().iterator().next());
  System.out.println(s.chars().distinct().count());
  System.out.println(s.codePointAt(11));
  System.out.println(s.compareTo("My Name"));
  System.out.println(s.concat(" And My LastName Is Zare"));
  System.out.println(s.contains("My Name"));
  System.out.println(s.indexOf("Nilu"));
  System.out.println(s.contentEquals("Nilu"));
  System.out.println(s.equals("Nilu"));
  System.out.println("nilu".equalsIgnoreCase("Nilu"));
  System.out.println(s.replace("" , "*"));
  System.out.println(s.replace(" " , "*"));
  System.out.println(Arrays.toString(s.split(" ")));
  System.out.println(s.split(" ")[1]);
  System.out.println("   salam     ");
  System.out.println("   salam     ".trim());
  System.out.println(s.substring(8));
  System.out.println(s.substring(8 , 13));
  System.out.println(s.endsWith("lu"));
  System.out.println(s.startsWith("my"));
  System.out.println(" ".isBlank());
  System.out.println(" ".isEmpty());
  System.out.println(" Hello\t ".strip());
  System.out.println(" \tHello\t ".trim());
  System.out.println(" \tHello\t ".stripLeading());
  System.out.println(" \tHello\t ".stripTrailing());

}
