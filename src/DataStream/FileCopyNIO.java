package DataStream;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

public class FileCopyNIO {
    public static void main(String[] args) {
        try (FileChannel sourceChannel = new FileInputStream("source.txt").getChannel();
             FileChannel destinationChannel = new FileOutputStream("destination.txt").getChannel()) {

            long totalBytesCopied = 0;


            ByteBuffer buffer = ByteBuffer.allocate(1024);

            while (sourceChannel.read(buffer) > 0) {
                buffer.flip(); // switch from writing to reading
                totalBytesCopied += destinationChannel.write(buffer);
                buffer.clear(); // prepare buffer for next read
            }

            System.out.println("File copied successfully.");
            System.out.println("Total bytes copied: " + totalBytesCopied);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
