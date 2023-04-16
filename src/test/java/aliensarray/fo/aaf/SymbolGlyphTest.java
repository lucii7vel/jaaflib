package aliensarray.fo.aaf;

import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class SymbolGlyphTest {

    private static final BiFunction<Integer, Integer, SymbolDescription> testValue = (width, height) ->
            new SymbolDescription(width.shortValue(), height.shortValue());
    private static final Random random = new Random();

    private static AtomicReference<SymbolGlyph> updateTestObjContainer;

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

    @RepeatedTest(value =  25)
    void getValueTest(){

        int testHeight = random.nextInt(9) + 1;
        int testWidth = random.nextInt(9) + 1;
        SymbolGlyph testGlyph = new SymbolGlyph(testValue.apply(testWidth, testHeight));

        for(int i = 0; i < testHeight; i++){
            for(int j = 0; j < testWidth; j++){

                byte testPixel = (byte) random.nextInt(10);
                testGlyph.setValue(i, j, testPixel);
                assertEquals(testPixel, testGlyph.getValue(i, j));

            }
        }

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

    @RepeatedTest(value = 100)
    void updateTest(){

        if(updateTestObjContainer == null){
            int width = random.nextInt(15) + 5;
            int height = random.nextInt(15) + 5;
            updateTestObjContainer = new AtomicReference<>(new SymbolGlyph(testValue.apply(width, height)));
        }

        int width = updateTestObjContainer.get().getWidth();
        int height = updateTestObjContainer.get().getHeight();

        int x = random.nextInt(width + 5);
        int y = random.nextInt(height + 5);

        byte testValue = (byte)random.nextInt(10);

        SymbolGlyph testObj = updateTestObjContainer.get();

        if(x >= width || y >= height)
            assertThrows(IndexOutOfBoundsException.class, () -> testObj.update(x, y, testValue));
        else{
            assertDoesNotThrow(() -> testObj.update(x, y, testValue));
            assertEquals(testValue, testObj.getBytes()[y * testObj.getWidth() + x]);
        }
    }

}