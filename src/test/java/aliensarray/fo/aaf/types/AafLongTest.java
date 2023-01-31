package aliensarray.fo.aaf.types;

import org.junit.jupiter.api.RepeatedTest;

import java.nio.ByteBuffer;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class AafLongTest{

    private static final Random random = new Random();

    @RepeatedTest(value=100)
    void getByteTest(){

        byte[] randBytes = new byte[4];
        random.nextBytes(randBytes);

        ByteBuffer b = ByteBuffer.wrap(randBytes);
        int value = b.getInt();

        byte[] generated = AafLong.getBytes(value);
        assertArrayEquals(generated, randBytes);

    }

}