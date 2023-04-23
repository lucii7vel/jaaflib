package aliensarray.fo.aaf.junit;

import aliensarray.fo.aaf.SymbolGlyph;
import org.junit.jupiter.api.RepeatedTest;

import static org.junit.jupiter.api.Assertions.*;

class GlyphRandomizerTest{

    @RepeatedTest(value = 30)
    void generateTest(){

        GlyphRandomizer randomizer = new GlyphRandomizer();
        SymbolGlyph generatedGlyph = randomizer.next();

        assertEquals(randomizer.getHeight(), generatedGlyph.getHeight());
        assertEquals(randomizer.getWidth(), generatedGlyph.getWidth());

        for(int i = 0; i < randomizer.getHeight(); i++){
            for(int j = 0; j < randomizer.getWidth(); j++){
                assertEquals(randomizer.getValue(i, j), generatedGlyph.getValue(i, j));
            }
        }

    }

}