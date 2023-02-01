package aliensarray.fo.aaf;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class AafFileTest {

    @Test
    void test(){

        try{
            AafFile file = AafScanner.read("/FONT1.AAF");
            System.out.println(file);
        }catch(IOException e){
            e.printStackTrace();
        }

    }

    @Test
    void getBytesTest(){

        Optional<URL> res = Optional.ofNullable(AafFileTest.class.getResource("/FONT1.AAF"));
        assertFalse(res.isEmpty());

        try{
            AafFile file = AafScanner.read("/FONT1.AAF");
            byte[] rawFile = Files.readAllBytes(Path.of(res.get().toURI()));

            assertArrayEquals(rawFile, file.getBytes());

        }catch(IOException | URISyntaxException e){
            e.printStackTrace();
        }

    }

}