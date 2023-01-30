package aliensarray.fo.aaf;

import org.junit.jupiter.api.Test;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

class ByteGlyphMapperTest {

    @Test
    void mapTest(){

        byte[] testArray = new byte[]{0, 5, 6, 1, 2, 9, 2, 0, 0, 0, 2, 9};

        SymbolGlyph glyph = new SymbolGlyph(new SymbolDescription((short)3, (short)4));

        assertDoesNotThrow(() -> ByteGlyphMapper.map(testArray, glyph));

        IntStream.range(0, testArray.length).boxed()
                .forEach(i -> assertEquals(testArray[i], glyph.getBytes().get(i)));

    }

}