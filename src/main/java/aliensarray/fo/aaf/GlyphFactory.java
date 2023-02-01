package aliensarray.fo.aaf;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * SymbolGlyph factory
 */
public class GlyphFactory{

    /**
     * Current position in AAF file
     * initial value = 12(header length) + 256(ASCII tables size) * 8(symbol description block length)
     */
    private final AtomicInteger currentPixelPosition;

    /**
     * Source byte array from which glyphs pixel information will be received
     */
    private final byte[] src;

    /**
     * Creates new factory from AAF byte array
     * @param src - source file as byte array
     */
    public GlyphFactory(byte[] src){
        this.src = src;
        this.currentPixelPosition = new AtomicInteger(AafFile.HEADER_LENGTH + 256 * AafFile.SYMBOL_DESCRIPTION_BLOCK_LENGTH);
    }

    /**
     * Returns SymbolGlyph object based on description and shifts current position in file to the size of created glyph
     * @param description description of glyph
     * @return SymbolGlyph based on given description
     */
    public SymbolGlyph getFromDescription(SymbolDescription description){
        SymbolGlyph glyph = new SymbolGlyph(description);
        ByteGlyphMapper.map(Arrays.copyOfRange(src, currentPixelPosition.get(), currentPixelPosition.getAndAdd(glyph.size()) + glyph.size()), glyph);
        return glyph;
    }

}
