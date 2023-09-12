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

    @Override
    public String toString(){
        return String.format("%s(width: %d, height: %d)", super.toString(), width, height);
    }

    @Override
    public int hashCode(){
        int hashCode = 0;
        hashCode += 16*Integer.hashCode(width);
        hashCode += 16*Integer.hashCode(height);
        return hashCode;
    }

    @Override
    public boolean equals(Object obj){
        if(!this.getClass().isInstance(obj)) return false;
        return ((SymbolDescription)obj).getHeight() == this.height &&
                ((SymbolDescription)obj).getWidth() == this.width;
    }

}
