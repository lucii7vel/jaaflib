package aliensarray.fo.aaf;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

public class TestFilesLoader {

    public static final String TEST_FILE_1 = "/FONT1.AAF";

    public static AafFile get(String path){
        try{
            return AafScanner.read(path);
        }catch(IOException e){
            e.printStackTrace();
            throw new RuntimeException();
        }
    }

    public static byte[] getRaw(String path){
        try{
            Optional<URL> url = Optional.ofNullable(TestFilesLoader.class.getResource(path));
            if(url.isEmpty()) throw new FileNotFoundException();
            return Files.readAllBytes(Path.of(url.get().toURI()));
        }catch(URISyntaxException | IOException e){
            e.printStackTrace();
            throw new RuntimeException();
        }
    }

}
