package DataStream;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public class CreateFileAndDir {
    public static void main(String[] args) throws IOException {
        String directory = "testDir";
        File textDir = new File(directory);

        // Create directory if not exists
        if (!textDir.exists()) {
            textDir.mkdir();
        }

        // Create sample files
        File text1 = new File(textDir, "text1.tmp");
        if (text1.createNewFile()) {
            System.out.println("Created: " + text1.getAbsolutePath());
        }
        File text2 = new File(textDir, "text2.txt");
        if (text2.createNewFile()) {
            System.out.println("Created: " + text2.getAbsolutePath());
        }

        // Rename text1 to renamed.tmp
        File renamed = new File(textDir, "renamed.tmp");
        if (text1.renameTo(renamed)) {
            System.out.println("Renamed text1 to: " + renamed.getAbsolutePath());
        }

        // List all files before deletion
        System.out.println("\nFiles before deletion:");
        Arrays.stream(textDir.listFiles())
                .filter(File::isFile)
                .forEach(f -> System.out.println(f.getName()));

        // Delete files ending with .tmp
        Arrays.stream(textDir.listFiles())
                .filter(File::isFile)
                .filter(f -> f.getName().endsWith(".tmp"))
                .forEach(File::delete);

        // List all files after deletion
        System.out.println("\nFiles after deletion:");
        Arrays.stream(textDir.listFiles())
                .filter(File::isFile)
                .forEach(f -> System.out.println(f.getName()));
    }
}
