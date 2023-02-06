package aliensarray.fo.aaf;

import aliensarray.fo.aaf.types.AafShort;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Util for reading AAF files
 */
public class AafScanner {

    private AafScanner(){}

    public static AafFile read(String path) throws IOException{

        Optional<URL> fileUrl = Optional.ofNullable(AafScanner.class.getResource(path));
        if(fileUrl.isEmpty()) throw new IOException("Can't open file");

        try {

            byte[] file = Files.readAllBytes(Path.of(fileUrl.get().toURI()));
            return parseBytes(file);

        }catch(URISyntaxException e){
            throw new IOException("Can't get file URI");
        }

    }

    public static AafFile read(File file) throws IOException{
        try(InputStream fileIs = new FileInputStream(file)){
            return parseBytes(fileIs.readAllBytes());
        }
    }

    private static AafFile parseBytes(byte[] bytes){

        if(Arrays.compare(Arrays.copyOfRange(bytes, 0, 4), AafFile.getSignature()) != 0)
            throw new IllegalArgumentException("Wrong file format");

        AafHeader header = new AafHeader(
                AafShort.get(bytes, 4),
                AafShort.get(bytes, 6),
                AafShort.get(bytes, 8),
                AafShort.get(bytes, 10)
        );

        List<SymbolDescription> symbolDescriptions = new ArrayList<>();
        for(int i = 0; i < 256; i++){
            int blockStart = AafFile.HEADER_LENGTH + i * AafFile.SYMBOL_DESCRIPTION_BLOCK_LENGTH;
            byte[] descriptionBlock = Arrays.copyOfRange(bytes, blockStart, blockStart + AafFile.SYMBOL_DESCRIPTION_BLOCK_LENGTH);
            symbolDescriptions.add(new SymbolDescription(AafShort.get(descriptionBlock, 0), AafShort.get(descriptionBlock, 2)));
        }

        GlyphFactory glyphFactory = new GlyphFactory(bytes);
        List<SymbolGlyph> glyphs = symbolDescriptions.stream()
                .map(glyphFactory::getFromDescription)
                .toList();

        return new AafFile(header, symbolDescriptions, glyphs);

    }

}
