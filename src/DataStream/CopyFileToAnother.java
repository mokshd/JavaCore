package DataStream;

import java.io.*;

public class CopyFileToAnother {
    public static void main(String[] args) {

        String filename="source.txt";
        try(BufferedOutputStream fos= new BufferedOutputStream(new FileOutputStream(filename))) {

            String line ="""
                    Add a line 
                    Added by moksh 
                    """;

            fos.write(line.getBytes());
            fos.flush();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try(BufferedInputStream bis=new BufferedInputStream(new FileInputStream(filename));
        BufferedOutputStream bos =new BufferedOutputStream(new FileOutputStream("Destination"))) {

            byte[] buffer =new byte[1024];
            int byteread;

            while ((byteread=bis.read(buffer))!=-1){
                bos.write(buffer,0,byteread);
                bos.flush();
            }

            System.out.println("File Successfully copied");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
