package aliensarray.fo.aaf;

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

}
