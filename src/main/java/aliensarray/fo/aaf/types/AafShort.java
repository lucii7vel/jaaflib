package aliensarray.fo.aaf.types;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/**
 * Util for creating short from AAF 2-byte value
 * @author lucii7vel
 */
public class AafShort {

    private AafShort(){}

    /**
     * Get short value from source byte array
     * @param src Source array
     * @param start Start index from wich 2 bytes will be retrieved and converted to short
     * @return short value at given index
     */
    public static short get(byte[] src, int start){

        if(start + 2 > src.length) throw new IllegalArgumentException();

        ByteBuffer buffer = ByteBuffer.wrap(src, start, 2);

        return buffer.getShort();

    }

}
