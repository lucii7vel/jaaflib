package aliensarray.fo.aaf;

import org.junit.jupiter.api.RepeatedTest;

import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class GlyphFactoryTest{

    private final Random random = new Random();
    private static final int BULK_AREA_SIZE = AafFile.HEADER_LENGTH + 256*AafFile.SYMBOL_DESCRIPTION_BLOCK_LENGTH;

    @RepeatedTest(value = 100)
    void factoryTest(){

        int randWidth = random.nextInt(10) + 1;
        int randHeight = random.nextInt(10) + 1;

        byte[] randTestFile = new byte[BULK_AREA_SIZE + randWidth * randHeight];
        random.nextBytes(randTestFile);

        GlyphFactory glyphFactory = new GlyphFactory(randTestFile);
        SymbolGlyph glyph = glyphFactory.getFromDescription(new SymbolDescription((short)randWidth, (short)randHeight));
        assertArrayEquals(glyph.getBytes(), Arrays.copyOfRange(randTestFile, BULK_AREA_SIZE, BULK_AREA_SIZE + randHeight*randWidth));

    }

}