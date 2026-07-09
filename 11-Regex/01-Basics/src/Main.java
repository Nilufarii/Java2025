//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
  String nationalCode = "0123456789";
  if(nationalCode != null && !nationalCode.isEmpty() && nationalCode.matches("\\d{10}")){
      IO.println("valid");
  }else {
      IO.println("invalid");
  }


  String email = "x@x.com";
  if(email != null && !email.isEmpty() && email.matches("\\w+@\\w+\\.\\w{2,4}$")){
      IO.println("valid");
  }else {
      IO.println("invalid");
  }

  String hello = "Hello World!";
  String[] split = hello.split("\\s");
  for (String s:split){
      IO.println(s);
  }
File file = new File("C:\\Users\\www.markazi.co\\IdeaProjects\\Regex\\src\\file.txt");
    try ( FileReader fr = new FileReader(file)){
        Pattern pattern1 = Pattern.compile("\\W|_");
        String s = pattern1.matcher(fr.readAllAsString()).replaceAll(" ");
        Pattern pattern = Pattern.compile("[a-zA-Z]+[_-]*[a-zA-Z]*");
        Matcher matcher = pattern.matcher(s);
        while (matcher.find()){
            System.err.println(matcher.group());
        }

    } catch (FileNotFoundException e) {
        System.err.println("file not found");
    } catch (IOException e) {
        System.err.println("error opening file");
    }

}
