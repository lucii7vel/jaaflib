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

class SymbolDescriptionSerializerTest{

    @Test
    void test(){

        try{
            Optional<URL> res = Optional.ofNullable(SymbolDescriptionSerializer.class.getResource("/FONT1.AAF"));
            if(res.isEmpty()) throw new IOException();
            byte[] rawFile = Files.readAllBytes(Path.of(res.get().toURI()));

            AafFile file = AafScanner.read("/FONT1.AAF");
            byte[] generated = SymbolDescriptionSerializer.getBytes(file.getGlyphs().stream().map(SymbolGlyph::getDescription).toList());

            assertArrayEquals(Arrays.copyOfRange(rawFile, AafFile.HEADER_LENGTH,  AafFile.HEADER_LENGTH + AafFile.SYMBOL_DESCRIPTION_BLOCK_LENGTH*256), generated);

        }catch(IOException | URISyntaxException e){
            e.printStackTrace();
        }

    }

}