package defpackage;

import java.util.Map;
import java.util.Map$Entry;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bz1$e implements Function {
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        if (bz1.m == null) {
            try {
                bz1.m = ri2.a(c55.y("com.google.common.collect.SingletonImmutableBiMap").getDeclaredConstructor(Object.class, Object.class));
            } catch (NoSuchMethodException | SecurityException e) {
                od2.a("method not found : com.google.common.collect.SingletonImmutableBiMap(Object, Object)", e);
                return null;
            }
        }
        Map$Entry map$Entry = (Map$Entry) ((Map) obj).entrySet().iterator().next();
        return bz1.m.apply(map$Entry.getKey(), map$Entry.getValue());
    }
}
