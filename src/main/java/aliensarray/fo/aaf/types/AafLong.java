package aliensarray.fo.aaf.types;

public class AafLong{

    private AafLong(){}

    /**
     * returns 4-byte representation of long value
     * @param value source value
     * @return 4-byte array generated from value argument
     */
    public static byte[] getBytes(long value){

        byte[] result = new byte[4];
        for(int i = 0; i < 4; i++){
            result[i] = (byte)((value >> (3-i)*8) & 0x0FF);
        }
        return result;

    }

}
