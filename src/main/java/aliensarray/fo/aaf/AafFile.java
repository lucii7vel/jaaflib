package aliensarray.fo.aaf;

import org.apache.commons.lang3.ArrayUtils;
import java.util.List;

/**
 * AAF format file
 * FILE STRUCTURE
 * 0x0000 (4 bytes) char[4]="AAFF" - signature of file
 * 0x0004 (2 bytes) unsigned short - maximum glyph height
 * 0x0006 (2 bytes) unsigned short - horizontal gap
 * 0x0008 (2 bytes) unsigned short - width of space
 * 0x000A (2 bytes) unsigned short - vertical gap
 * 0x000C glyphs description of structure
 *     (2 bytes) unsigned short - glyph width
 *     (2 bytes) unsigned short - glyph height
 *     (4 bytes) unsigned long - offset of glyph in file, add 0x080C to get real value
 * 0x080C glyphs pixel data represented in byte sequence with possible values of 0-9
 * @author lucii7vel
 */
public class AafFile {

    public static final int HEADER_LENGTH = 12;
    public static final int SYMBOL_DESCRIPTION_BLOCK_LENGTH = 8;

    private AafHeader header;

    /**
     * @deprecated remove direct usage of SymbolDescription inside class
     */
    @Deprecated(forRemoval = true)
    private List<SymbolDescription> descriptions;
    private List<SymbolGlyph> glyphs;

    /**
     * @deprecated remove direct usage of SymbolDescription inside class
     */
    @Deprecated(forRemoval = true)
    public AafFile(AafHeader header, List<SymbolDescription> descriptions, List<SymbolGlyph> glyphs) {
        this.header = header;
        this.descriptions = descriptions;
        this.glyphs = glyphs;
    }

    public AafFile(AafHeader header, List<SymbolGlyph> glyphs){
        this.header = header;
        this.glyphs = glyphs;
    }

    public AafHeader getHeader() {
        return header;
    }

    public void setHeader(AafHeader header) {
        this.header = header;
    }

    /**
     * @deprecated remove direct usage of SymbolDescription inside class
     */
    @Deprecated(forRemoval = true)
    public List<SymbolDescription> getDescriptions() {
        return glyphs.stream().map(SymbolGlyph::getDescription).toList();
    }

    public void setDescriptions(List<SymbolDescription> descriptions) {
        this.descriptions = descriptions;
    }

    public List<SymbolGlyph> getGlyphs() {
        return glyphs;
    }

    public void setGlyphs(List<SymbolGlyph> glyphs) {
        this.glyphs = glyphs;
    }

    public static byte[] getSignature(){
        return new byte[]{65, 65, 70, 70}; //AAFF(File format signature, not a spelling mistake *_*)
    }

    public byte[] getBytes(){

        byte[] result;

        result = ArrayUtils.addAll(new byte[0], header.getBytes());
        result = ArrayUtils.addAll(
                result,
                SymbolDescriptionSerializer.getBytes(glyphs.stream().map(SymbolGlyph::getDescription).toList())
        );
        for(SymbolGlyph glyph : glyphs){
            result = ArrayUtils.addAll(result, glyph.getBytes());
        }

        return result;

    }

}
