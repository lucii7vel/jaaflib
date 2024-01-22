package aliensarray.fo.aaf;

import org.apache.commons.lang3.ArrayUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Pixel data representation for glyph
 * @author lucii7vel
 */
public class SymbolGlyph {

    private final SymbolDescription description;
    private final List<List<Byte>> pixels;

    public SymbolGlyph(SymbolDescription symbolDescription) {

        this.description = new SymbolDescription(symbolDescription.getWidth(), symbolDescription.getHeight());

        pixels = initializedList(
                ArrayList::new,
                () -> initializedList(ArrayList::new, () -> (byte)0, symbolDescription.getWidth()),
                symbolDescription.getHeight()
        );

    }

    public SymbolGlyph(SymbolGlyph symbolGlyph){

        this(symbolGlyph.getDescription());

        for(int i = 0; i < symbolGlyph.getDescription().getHeight(); i++){
            for(int j = 0; j < symbolGlyph.getDescription().getWidth(); j++){
                this.setValue(i, j, symbolGlyph.getValue(i, j));
            }
        }

    }

    public int getWidth(){
        return description.getWidth();
    }

    private void extend(BiConsumer<SymbolDescription, Short> extendDimensionSetter,
                        Function<SymbolDescription, Short> extendDimensionGetter,
                        Consumer<Integer> addConsumer,
                        Consumer<Integer> removeConsumer,
                        int extendSize){
        int originalSize = extendDimensionGetter.apply(description);
        short newSize = (short)(Math.max(originalSize + extendSize, 0));
        int addSize = newSize - originalSize;
        extendDimensionSetter.accept(description, newSize);
        if(addSize < 0) IntStream.range(0, addSize * -1).boxed().forEach(removeConsumer);
        else if(addSize > 0) IntStream.range(0, addSize).boxed().forEach(addConsumer);
    }

    public void extendLeft(int extendSize){
        extend(
                SymbolDescription::setWidth,
                SymbolDescription::getWidth,
                i -> pixels.forEach(row -> row.add(0, (byte)0)),
                i -> pixels.forEach(row -> row.remove(0)),
                extendSize
        );
    }

    public void extendRight(int extendSize){
        extend(
                SymbolDescription::setWidth,
                SymbolDescription::getWidth,
                i -> pixels.forEach(row -> row.add((byte)0)),
                i -> pixels.forEach(row -> row.remove(row.size() - 1)),
                extendSize
        );
    }

    public void setWidth(int width){
        extendRight(width - getWidth());
    }

    public int getHeight(){
        return description.getHeight();
    }

    public void extendUp(int extendSize){
        extend(
                SymbolDescription::setHeight,
                SymbolDescription::getHeight,
                i -> pixels.add(0, initializedList(ArrayList::new, () -> (byte)0, getWidth())),
                i -> pixels.remove(0),
                extendSize
        );
    }

    public void extendDown(int extendSize){
        extend(
                SymbolDescription::setHeight,
                SymbolDescription::getHeight,
                i -> pixels.add(pixels.size(), initializedList(ArrayList::new, () -> (byte)0, getWidth())),
                i -> pixels.remove(pixels.size() - 1),
                extendSize
        );
    }

    public void setHeight(int height){
        extendDown(height - getHeight());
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

    public SymbolDescription getDescription(){
        return new SymbolDescription(description.getWidth(), description.getHeight());
    }

    @Override
    public String toString() {
        return pixels.stream()
                .map(row -> row.stream().map(String::valueOf).collect(Collectors.joining(" ")))
                .collect(Collectors.joining("\n"));
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        SymbolGlyph glyph = (SymbolGlyph) o;
        return Objects.equals(description, glyph.description) && Objects.equals(pixels, glyph.pixels);
    }

    @Override
    public int hashCode(){
        return Objects.hash(description, pixels);
    }

}
