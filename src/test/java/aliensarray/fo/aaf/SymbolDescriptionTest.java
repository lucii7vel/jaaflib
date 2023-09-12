package aliensarray.fo.aaf;

import aliensarray.fo.aaf.junit.GlyphRandomizer;
import org.junit.jupiter.api.RepeatedTest;

import static org.junit.jupiter.api.Assertions.*;

class SymbolDescriptionTest{

    private static final GlyphRandomizer randomizer = new GlyphRandomizer();

    @RepeatedTest(250)
    void equalsTest(){

        SymbolDescription a = randomizer.next().getDescription();

        assertEquals(a, new SymbolDescription(a.getWidth(), a.getHeight()));
        assertNotEquals(a, new SymbolDescription(a.getWidth(), (short)(a.getHeight() + 1)));
        assertNotEquals(a, new SymbolDescription((short)(a.getWidth() + 1), a.getHeight()));
        assertNotEquals(a, new SymbolDescription((short)(a.getWidth() + 1), (short)(a.getHeight() + 1)));

    }

    @RepeatedTest(250)
    void hashCodeTest(){
        SymbolDescription a = randomizer.next().getDescription();
        assertEquals(a.hashCode(), new SymbolDescription(a.getWidth(), a.getHeight()).hashCode());
    }

}