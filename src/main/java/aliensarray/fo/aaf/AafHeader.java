package aliensarray.fo.aaf;

import aliensarray.fo.aaf.types.AafShort;
import org.apache.commons.lang3.ArrayUtils;

/**
 * AAF font format header
 */
public class AafHeader {

    /**
     * Maximum glyph height, including ascenders and descenders
     */
    private short maxHeight;

    /**
     * Horizontal gap (in pixel)
     */
    private short horizontalGap;

    /**
     * Space character width
     */
    private short spaceWidth;

    /**
     * Vertical gap (number of pixels between two lines of glyphs)
     */
    private short verticalGap;

    public AafHeader(short maxHeight, short horizontalGap, short spaceWidth, short verticalGap) {
        this.maxHeight = maxHeight;
        this.horizontalGap = horizontalGap;
        this.spaceWidth = spaceWidth;
        this.verticalGap = verticalGap;
    }

    public short getMaxHeight() {
        return maxHeight;
    }

    public void setMaxHeight(short maxHeight) {
        this.maxHeight = maxHeight;
    }

    public short getHorizontalGap() {
        return horizontalGap;
    }

    public void setHorizontalGap(short horizontalGap) {
        this.horizontalGap = horizontalGap;
    }

    public short getSpaceWidth() {
        return spaceWidth;
    }

    public void setSpaceWidth(short spaceWidth) {
        this.spaceWidth = spaceWidth;
    }

    public short getVerticalGap() {
        return verticalGap;
    }

    public void setVerticalGap(short verticalGap) {
        this.verticalGap = verticalGap;
    }

    public byte[] getBytes(){

        byte[] result;
        result = ArrayUtils.addAll(new byte[0], AafFile.getSignature());
        result = ArrayUtils.addAll(result, AafShort.getBytes(getMaxHeight()));
        result = ArrayUtils.addAll(result, AafShort.getBytes(getHorizontalGap()));
        result = ArrayUtils.addAll(result, AafShort.getBytes(getSpaceWidth()));
        result = ArrayUtils.addAll(result, AafShort.getBytes(getVerticalGap()));
        return result;

    }

}
