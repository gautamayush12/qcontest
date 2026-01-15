package com.crio.qcontest;

import static com.github.stefanbirkner.systemlambda.SystemLambda.tapSystemOut;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("QContest App Test")
public class AppTest {

    @Test
    public void testAllCommands() throws Exception {

        Path inputPath = Paths.get("src", "test", "resources", "input.txt");
        Path expectedPath = Paths.get("src", "test", "resources", "expectedOutput.txt");
        Path actualPath = Paths.get("src", "test", "resources", "output.txt");

        List<String> input = Files.readAllLines(inputPath);

        String actualOutput = tapSystemOut(() -> {
            new App().run(input);
        });

        Files.write(actualPath, actualOutput.getBytes(StandardCharsets.UTF_8));

        assertTrue(compareFiles(expectedPath, actualPath));
    }

    private boolean compareFiles(Path file1, Path file2) throws IOException {

        try (
                RandomAccessFile raf1 = new RandomAccessFile(file1.toFile(), "r");
                RandomAccessFile raf2 = new RandomAccessFile(file2.toFile(), "r");
        ) {
            FileChannel ch1 = raf1.getChannel();
            FileChannel ch2 = raf2.getChannel();

            if (ch1.size() != ch2.size()) {
                return false;
            }

            long size = ch1.size();
            MappedByteBuffer buf1 = ch1.map(FileChannel.MapMode.READ_ONLY, 0, size);
            MappedByteBuffer buf2 = ch2.map(FileChannel.MapMode.READ_ONLY, 0, size);

            return buf1.equals(buf2);
        }
    }
}
