package aliensarray.fo.aaf.types;

import java.nio.ByteBuffer;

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

    /**
     * Get byte[] array from short
     * @param value short value
     * @return byte[] representation of short value
     */
    public static byte[] getBytes(short value){

        byte[] result = new byte[2];
        result[0] = (byte)((value >> 8) & 0xFF);
        result[1] = (byte)(value & 0xFF);
        return result;

    }

}
