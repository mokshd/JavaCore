package DataStream;

import java.io.*;

public class PrintCharacterCopiedFromFile {
    public static void main(String[] args) {
        try(BufferedReader br=new BufferedReader(new FileReader("source.txt"));
            PrintWriter pw=new PrintWriter("destination")) {
            String line;
            int charCount=0;
            while ((line= br.readLine()) != null){
                pw.println(line);
                charCount+=line.length();
            }
            System.out.println("charCount :"+charCount);
            System.out.println("file Copied");


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
