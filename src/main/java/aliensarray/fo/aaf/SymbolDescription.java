package aliensarray.fo.aaf;

/**
 * Description of one symbol
 * @author lucii7vel
 */
public class SymbolDescription {

    /**
     * width in pixels
     */
    private short width;

    /**
     * height in pixels
     */
    private short height;

    public SymbolDescription(short width, short height) {
        this.width = width;
        this.height = height;
    }

    public short getWidth() {
        return width;
    }

    public void setWidth(short width) {
        this.width = width;
    }

    public short getHeight() {
        return height;
    }

    public void setHeight(short height) {
        this.height = height;
    }

}
