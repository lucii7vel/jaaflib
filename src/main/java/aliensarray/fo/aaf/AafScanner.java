package aliensarray.fo.aaf;

import aliensarray.fo.aaf.types.AafShort;

import java.io.IOException;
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
            if(Arrays.compare(Arrays.copyOfRange(file, 0, 4), AafFile.getSignature()) != 0)
                throw new IllegalArgumentException("Wrong file format");

            AafHeader header = new AafHeader(
                    AafShort.get(file, 4),
                    AafShort.get(file, 6),
                    AafShort.get(file, 8),
                    AafShort.get(file, 10)
            );

            List<SymbolDescription> symbolDescriptions = new ArrayList<>();
            for(int i = 0; i < 256; i++){
                int blockStart = AafFile.HEADER_LENGTH + i * AafFile.SYMBOL_DESCRIPTION_BLOCK_LENGTH;
                byte[] descriptionBlock = Arrays.copyOfRange(file, blockStart, blockStart + AafFile.SYMBOL_DESCRIPTION_BLOCK_LENGTH);
                symbolDescriptions.add(new SymbolDescription(AafShort.get(descriptionBlock, 0), AafShort.get(descriptionBlock, 2)));
            }

            GlyphFactory glyphFactory = new GlyphFactory(file);
            List<SymbolGlyph> glyphs = symbolDescriptions.stream()
                    .map(glyphFactory::getFromDescription)
                    .toList();

            return new AafFile(header, symbolDescriptions, glyphs);

        }catch(URISyntaxException e){
            throw new IOException("Can't get file URI");
        }

    }

}
