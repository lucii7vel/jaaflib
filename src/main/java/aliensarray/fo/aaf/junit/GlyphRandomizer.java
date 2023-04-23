package aliensarray.fo.aaf.junit;

import aliensarray.fo.aaf.SymbolDescription;
import aliensarray.fo.aaf.SymbolGlyph;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Random glyph generator
 * @author lucii7vel
 */
public class GlyphRandomizer{

    private static final int RAND_HEIGHT_MAX_BOUND = 64;
    private static final int RAND_WIDTH_MAX_BOUND = 64;
    private static final int MAX_PIXEL_BYTE_VALUE = 9;

    private final Random random;

    private int height;
    private int width;

    private Map<String, Byte> generatedValues;

    public GlyphRandomizer(){
        this.random = new Random();
    }

    public SymbolGlyph next(){

        this.height = random.nextInt(RAND_HEIGHT_MAX_BOUND);
        this.width = random.nextInt(RAND_WIDTH_MAX_BOUND);

        this.generatedValues = new HashMap<>();

        SymbolGlyph glyph = new SymbolGlyph(new SymbolDescription((short)this.width, (short)this.height));

        for(int i = 0; i < this.height; i++){
            for(int j = 0; j < this.width; j++){

                byte generated = (byte)random.nextInt(MAX_PIXEL_BYTE_VALUE + 1);
                generatedValues.put(String.format("%dx%d", i, j), generated);
                glyph.setValue(i, j, generated);

            }
        }

        return glyph;

    }

    /**
     * Returns height of last generated glyph
     */
    public int getHeight(){
        return height;
    }

    /**
     * Returns width of last generated glyph
     */
    public int getWidth(){
        return width;
    }

    /**
     * Returns value at i, j indexes of last generated glyph
     */
    public byte getValue(int i, int j){
        return generatedValues.get(String.format("%dx%d", i, j));
    }

}
