package aliensarray.fo.aaf;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class AafScannerTest{

    @Test
    void testFileScanner(){

        byte[] origin = TestFilesLoader.getRaw("/FONT1.AAF");

        try{
            AafFile aafFile = AafScanner.read("/FONT1.AAF");
            assertArrayEquals(origin, aafFile.getBytes());

            Optional<URL> testFileUri =  Optional.ofNullable(AafScannerTest.class.getResource(TestFilesLoader.TEST_FILE_1));
            assertFalse(testFileUri.isEmpty());
            File file = new File(testFileUri.get().getFile());
            assertArrayEquals(origin, AafScanner.read(file).getBytes());

        }catch(IOException e){
            e.printStackTrace();
            fail();
        }

    }

}