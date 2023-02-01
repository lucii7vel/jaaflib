package aliensarray.fo.aaf;

import org.apache.commons.lang3.ArrayUtils;
import org.junit.jupiter.api.RepeatedTest;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.*;

class GlyphFactoryTest{

    private final Random random = new Random();

    private static final int GENERATED_VALUES_SIZE = 10;
    private static final int BULK_AREA_SIZE = AafFile.HEADER_LENGTH + 256*AafFile.SYMBOL_DESCRIPTION_BLOCK_LENGTH;

    @RepeatedTest(value = 100)
    void factoryTest(){

        List<SymbolDescription> descriptions = IntStream.range(0, GENERATED_VALUES_SIZE).boxed()
                .map(i -> new SymbolDescription((short)(random.nextInt(10) + 1), (short)(random.nextInt(10) + 1)))
                .toList();

        int datasetSize = descriptions.stream().map(sd -> sd.getWidth()*sd.getHeight()).reduce(Integer::sum).orElse(0);

        byte[] randTestFile = new byte[BULK_AREA_SIZE + datasetSize];
        random.nextBytes(randTestFile);

        GlyphFactory glyphFactory = new GlyphFactory(randTestFile);
        List<SymbolGlyph> glyphs = descriptions.stream().map(glyphFactory::getFromDescription).toList();

        byte[] objectBits = ArrayUtils.toPrimitive(
                glyphs.stream()
                        .flatMap(gd -> Arrays.stream(ArrayUtils.toObject(gd.getBytes())))
                        .toArray(Byte[]::new)
        );

        assertArrayEquals(objectBits, Arrays.copyOfRange(randTestFile, BULK_AREA_SIZE, BULK_AREA_SIZE + datasetSize));

    }

}