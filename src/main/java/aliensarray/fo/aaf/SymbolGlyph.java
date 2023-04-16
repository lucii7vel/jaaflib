package aliensarray.fo.aaf;

import org.apache.commons.lang3.ArrayUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Pixel data representation for glyph
 * @author lucii7vel
 */
public class SymbolGlyph {
    private final List<List<Byte>> pixels;

    public SymbolGlyph(SymbolDescription symbolDescription) {

        pixels = initializedList(
                ArrayList::new,
                () -> initializedList(ArrayList::new, () -> (byte)0, symbolDescription.getWidth()),
                symbolDescription.getHeight()
        );

    }

    public int getWidth(){
        if(pixels.isEmpty()) return 0;
        return pixels.get(0).size();
    }

    public void setWidth(int width){
        int dif = width - getWidth();
        if(dif < 0) IntStream.range(0, dif*(-1)).boxed().forEach(i -> pixels.forEach(row -> row.remove(row.size() - 1)));
        else if(dif > 0) IntStream.range(0, dif).boxed().forEach(i -> pixels.forEach(row -> row.add((byte)0)));
    }

    public int getHeight(){
        if(pixels.isEmpty()) return 0;
        return pixels.size();
    }

    public void setHeight(int height){
        int dif = height - getHeight();
        if(dif < 0) IntStream.range(0, dif*(-1)).boxed().forEach(i -> pixels.remove(pixels.size() - 1));
        else if(dif > 0) IntStream.range(0, dif).boxed()
                .forEach(i -> pixels.add(pixels.size(), initializedList(ArrayList::new, () -> (byte)0, getWidth())));
    }

    private static <T>List<T> initializedList(IntFunction<List<T>> listFactory, Supplier<T> initValue, int size){
        List<T> list = listFactory.apply(size);
        IntStream.range(0, size).boxed().forEach(i -> list.add(initValue.get()));
        return list;
    }

    /**
     * Returns pixel value at given position
     */
    public Byte getValue(int row, int column){

        final int glyphHeight = this.getHeight();
        final int glyphWidth = this.getWidth();

        if(row < 0 || column < 0 || row >= glyphHeight || column >= glyphWidth)
            throw new IndexOutOfBoundsException(
                    String.format("Indexes[%d, %d] are out of bounds for [%d, %d]", row, column, glyphHeight, glyphWidth)
            );

        return pixels.get(row).get(column);

    }

    public void setValue(int row, int column, byte value){
        if(row > getHeight() || column > getWidth()) throw new IllegalArgumentException();
        pixels.get(row).set(column, value);
    }

    public byte[] getBytes(){
        return ArrayUtils.toPrimitive(pixels.stream().flatMap(List::stream).toArray(Byte[]::new));
    }

    public int size(){
        return getHeight()*getWidth();
    }

    public void update(int x, int y, byte value){
        try{
            pixels.get(y).set(x, value);
        }catch(IndexOutOfBoundsException e){
            throw new IndexOutOfBoundsException(String.format("Symbol [%d, %d] is out of bounds%n", x, y));
        }
    }

    @Override
    public String toString() {
        return pixels.stream()
                .map(row -> row.stream().map(String::valueOf).collect(Collectors.joining(" ")))
                .collect(Collectors.joining("\n"));
    }

}
