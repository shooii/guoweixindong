package defpackage;

import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.Collections;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class kr2 extends jr2 {
    public static Map a(Map map) {
        map.getClass();
        return ((yq2) map).build();
    }

    public static Map b() {
        return new yq2();
    }

    public static Map c(int i) {
        return new yq2(i);
    }

    public static int d(int i) {
        if (i < 0) {
            return i;
        }
        if (i < 3) {
            return i + 1;
        }
        return i < 1073741824 ? (int) ((i / 0.75f) + 1.0f) : Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE;
    }

    public static final Map e(ep3 ep3Var) {
        ep3Var.getClass();
        Map mapSingletonMap = Collections.singletonMap(ep3Var.getFirst(), ep3Var.getSecond());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public static final Map f(Map map) {
        map.getClass();
        Map$Entry map$Entry = (Map$Entry) map.entrySet().iterator().next();
        Map mapSingletonMap = Collections.singletonMap(map$Entry.getKey(), map$Entry.getValue());
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }
}
