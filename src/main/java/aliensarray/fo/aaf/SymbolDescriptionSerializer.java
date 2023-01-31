package aliensarray.fo.aaf;

import aliensarray.fo.aaf.types.AafLong;
import aliensarray.fo.aaf.types.AafShort;
import org.apache.commons.lang3.ArrayUtils;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicLong;

public class SymbolDescriptionSerializer{

    private SymbolDescriptionSerializer(){}

    public static byte[] getBytes(Collection<SymbolDescription> descriptions){

        final AtomicLong offset = new AtomicLong(0L);

        byte[] result = new byte[0];
        for(SymbolDescription description : descriptions){
            result = ArrayUtils.addAll(result, AafShort.getBytes(description.getWidth()));
            result = ArrayUtils.addAll(result, AafShort.getBytes(description.getHeight()));
            result = ArrayUtils.addAll(result, AafLong.getBytes(offset.get()));
            offset.set(offset.get() + description.getHeight() * description.getWidth());
        }

        return result;

    }

}
