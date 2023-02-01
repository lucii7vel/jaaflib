package aliensarray.fo.aaf;

import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class AafScannerTest{

    @Test
    void testFileScanner(){

        byte[] origin = TestFilesLoader.getRaw("/FONT1.AAF");

        try{
            AafFile file = AafScanner.read("/FONT1.AAF");
            assertArrayEquals(origin, file.getBytes());
        }catch(IOException e){
            fail();
        }

    }

}