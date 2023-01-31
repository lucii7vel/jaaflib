package aliensarray.fo.aaf.types;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AafShortTest {

    @Test
    void valueConvertTest(){

        assertEquals(9, AafShort.get(new byte[]{0, 9}, 0));
        assertEquals(152, AafShort.get(new byte[]{0, -104}, 0));
        assertEquals(256, AafShort.get(new byte[]{1, 0}, 0));

    }

    @Test
    void toByteConvertTest(){

        assertArrayEquals(new byte[]{0, 9}, AafShort.getBytes((short)9));
        assertArrayEquals(new byte[]{0, -104}, AafShort.getBytes((short)152));
        assertArrayEquals(new byte[]{1, 0}, AafShort.getBytes((short)256));

    }

}