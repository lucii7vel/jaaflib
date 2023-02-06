package aliensarray.fo.aaf.types;

import org.apache.commons.lang3.ArrayUtils;

import java.util.Arrays;
import java.util.stream.IntStream;

/**
 * Utility fore getting supported bytes
 * @author lucii7vel
 */
public class AafBytes{

    private AafBytes(){}

    private static final byte[] SUPPORTED = ArrayUtils.toPrimitive(
            IntStream.range(0, 256).boxed()
            .map(Integer::byteValue)
            .toArray(Byte[]::new)
    );

    public static byte[] supported(){
        return Arrays.copyOf(SUPPORTED, SUPPORTED.length);
    }

}
