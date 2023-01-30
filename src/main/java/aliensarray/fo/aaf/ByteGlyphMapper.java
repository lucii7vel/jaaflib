package aliensarray.fo.aaf;

import java.util.stream.IntStream;

public class ByteGlyphMapper {

    private ByteGlyphMapper(){}

    public static void map(byte[] values, SymbolGlyph glyph){

        if(glyph.getHeight() == 0 || glyph.getWidth() == 0) return;

        int calculatedWidth = values.length/glyph.getHeight();

        if(calculatedWidth != glyph.getWidth())
            throw new IllegalArgumentException("Wrong glyph size");

        IntStream.range(0, values.length).boxed()
                .forEach(i -> glyph.setValue(i/calculatedWidth, i%calculatedWidth, values[i]));

    }

}
