package aliensarray.fo.aaf;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class AafHeaderTest {

    @Test
    void toByteTest(){

        try{
            AafFile file = AafScanner.read("/FONT1.AAF");

            Optional<URL> fileUrl = Optional.ofNullable(AafHeaderTest.class.getResource("/FONT1.AAF"));
            if(fileUrl.isEmpty()) throw new IOException();

            byte[] rawFile = Files.readAllBytes(Path.of(fileUrl.get().toURI()));

            assertArrayEquals(Arrays.copyOfRange(rawFile, 0, AafFile.HEADER_LENGTH), file.getHeader().getBytes());

        }catch(IOException | URISyntaxException e){
            e.printStackTrace();
        }

    }

}