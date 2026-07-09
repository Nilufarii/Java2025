// Linux/macOS/Unix /home/nilufar
// windows c:\sers\nilufar

import com.sun.source.tree.BreakTree;

void main() throws IOException {
    String dirPath = path();
    File dir = new File(dirPath);

    //ls(dir);
    //readingFromFile(file);
    //writeToFile(dirPath);
    File file = new File(dirPath , "run.exe");
    try{
    if(!file.exists()){
        file.createNewFile();
        file.setExecutable(true);
        FileWriter fw = new FileWriter(file);
        fw.write("echo \"Hello I am Nilufar\"\n");
        fw.write("echo \"This File is created and run with java!\"\n");
        fw.close();
    }
    Process process = new ProcessBuilder("bash" , file.getAbsolutePath()).start();
    Scanner in = new Scanner(process.getInputStream());
    while(in.hasNextLine()){
        System.out.println(in.nextLine());
    }
    in.close();
    int exitCode = process.waitFor();
        System.out.println("Exit Code" + exitCode);

} catch (IOException | InterruptedException e) {
        e.printStackTrace();
        System.out.println(e.getMessage());
    }


}

private static void writeToFile(String dirPath) {
    String fileName = "1";
    File file = new File(dirPath , "savegame"+fileName+".txt");
    try {
        while(file.exists()){
            fileName = String.valueOf(Integer.parseInt(fileName)+1);
            file = new File(dirPath, "savegame"+ fileName + ".txt");

        }
        FileWriter fw = new FileWriter(file);
        fw.write("Hello World!");
        fw.append("Hello World2!");
        fw.close();
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
}

private static void readingFromFile(File file) {
    try {
      Scanner  sc = new Scanner(file);
        while (sc.hasNextLine()){
            System.out.println(sc.nextLine());
        }
    } catch (FileNotFoundException e) {
        System.err.println(e.getMessage());
    }
}

private static void ls(File dir) {
    File[] files = dir.listFiles();
    for (File file : files) {
        System.out.println(file.getName());
    }
}

String path() {
    String os = System.getProperty("os.name");
    return switch (os) {
        case "Linux", "Mac" -> "/home/www.markazi.co/IdeaProjects/WorkingWithFiles/src/ExerciseFiles";
        case "Windows 11" -> "C:\\Users\\www.markazi.co\\IdeaProjects\\WorkingWithFiles\\src\\ExerciseFiles";
        default -> "";
    };

}
