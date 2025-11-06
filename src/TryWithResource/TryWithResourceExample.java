package TryWithResource;

import java.io.*;

public class TryWithResourceExample {

    public static void main(String[] args) throws IOException {
        String fileName="Moksh.txt";
        try(BufferedWriter br=new BufferedWriter(new FileWriter(fileName))){
            String line ="You gonna rock buddy";
            br.write(line);
        }

        try(BufferedReader bufferedReader=new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line=bufferedReader.readLine())!=null){
                System.out.println(line);
            }
        }
    }
}
