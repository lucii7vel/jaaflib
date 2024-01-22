package aliensarray.fo.aaf;

import aliensarray.fo.aaf.junit.GlyphRandomizer;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Supplier;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class SymbolGlyphTest {

    private static final int GENERATE_SIZE = 25;

    private static final BiFunction<Integer, Integer, SymbolDescription> testValue = (width, height) ->
            new SymbolDescription(width.shortValue(), height.shortValue());
    private static final Random random = new Random();

    @Test
    void creationTest(){

        Stream.of(
                testValue.apply(0, 0),
                testValue.apply(12, 20),
                testValue.apply(5, 10),
                testValue.apply(12, 13),
                testValue.apply(1, 1)
        ).forEach(this::creationTest);

    }

    void creationTest(SymbolDescription symbolDescription){

        AtomicReference<SymbolGlyph> glyphRef = new AtomicReference<>();
        assertDoesNotThrow(() -> glyphRef.set(new SymbolGlyph(symbolDescription)));
        assertNotNull(glyphRef.get());
        assertEquals(symbolDescription.getHeight(), glyphRef.get().getHeight());
        assertEquals(symbolDescription.getWidth(), glyphRef.get().getWidth());

    }

    @RepeatedTest(value = 100)
    void resizeTest(){

        SymbolGlyph glyph = new SymbolGlyph(testValue.apply(random.nextInt(5) + 1, random.nextInt(5) + 1));

        int newWidth = random.nextInt(5) + 1;
        int newHeight = random.nextInt(5) + 1;

        assertDoesNotThrow(() -> glyph.setHeight(newHeight));
        assertEquals(newHeight, glyph.getHeight());
        assertDoesNotThrow(() -> glyph.setWidth(newWidth));
        assertEquals(newWidth, glyph.getWidth());

    }

    @RepeatedTest(value = 100)
    void extendTest(){

        Supplier<Integer> sizeGenerator = () -> random.nextInt(GENERATE_SIZE) - GENERATE_SIZE/2;
        BiFunction<Integer, Integer, Integer> expectedSize = (a, b) -> Math.max(a + b, 0);

        SymbolGlyph glyph = new SymbolGlyph(new SymbolDescription((short)(random.nextInt(GENERATE_SIZE) + 1), (short)(random.nextInt(GENERATE_SIZE) + 1)));

        int extendWidthSize = sizeGenerator.get();
        int originalWidth = glyph.getWidth();
        int extendHeightSize = sizeGenerator.get();
        int originalHeight = glyph.getHeight();

        assertDoesNotThrow(() -> glyph.extendDown(extendHeightSize));
        assertEquals(expectedSize.apply(originalHeight, extendHeightSize), glyph.getHeight());
        assertDoesNotThrow(() -> glyph.extendUp(extendHeightSize));
        assertEquals(expectedSize.apply(originalHeight + extendHeightSize, extendHeightSize), glyph.getHeight());
        assertDoesNotThrow(() -> glyph.extendRight(extendWidthSize));
        assertEquals(expectedSize.apply(originalWidth, extendWidthSize), glyph.getWidth());
        assertDoesNotThrow(() -> glyph.extendLeft(extendWidthSize));
        assertEquals(expectedSize.apply(originalWidth + extendWidthSize, extendWidthSize), glyph.getWidth());

    }

    @RepeatedTest(value = 25)
    void setValueTest(){

        System.out.println("---------------------------------");

        SymbolGlyph glyph = new SymbolGlyph(testValue.apply(random.nextInt(9) + 1, random.nextInt(9) + 1));

        System.out.printf("%dx%d\n", glyph.getWidth(), glyph.getHeight());

        IntStream.range(0, 100).boxed()
                .forEach(i -> {
                    int row = random.nextInt(glyph.getHeight());
                    int column = random.nextInt(glyph.getWidth());
                    byte value = (byte)random.nextInt(9);
                    assertDoesNotThrow(() -> glyph.setValue(row, column, value));
                    assertEquals(value, glyph.getBytes()[row * glyph.getWidth() + column]);
                });

        System.out.println(glyph);

    }

    @RepeatedTest(15)
    void getValueTest(){

        GlyphRandomizer glyphRandomizer = new GlyphRandomizer();
        SymbolGlyph glyph = glyphRandomizer.next();

        for(int i = 0; i < glyph.getHeight(); i++){
            for(int j = 0; j < glyph.getWidth(); j++){
                assertEquals(glyphRandomizer.getValue(i, j), glyph.getValue(i, j));
            }
        }

        Random random = new Random();

        for(int i = 0; i < glyph.getHeight(); i++){
            for(int j = 0; j < glyph.getWidth(); j++){
                byte gen = (byte)random.nextInt(10);
                glyph.setValue(i, j, gen);
                assertEquals(gen, glyph.getValue(i, j));
            }
        }

    }

    @RepeatedTest(200)
    void getDescriptionTest(){

        GlyphRandomizer glyphRandomizer = new GlyphRandomizer();
        SymbolGlyph glyph = glyphRandomizer.next();

        assertEquals(glyphRandomizer.getWidth(), glyph.getDescription().getWidth());
        assertEquals(glyphRandomizer.getHeight(), glyph.getDescription().getHeight());

    }

}