package defpackage;

import java.lang.reflect.Method;
import java.util.Map;
import java.util.Map$Entry;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bz1$d implements Function {
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Class clsY = bz1.a;
        if (clsY == null) {
            clsY = c55.y("com.google.common.collect.ImmutableMap");
            bz1.a = clsY;
        }
        if (clsY == null) {
            he2.a("class not found : com.google.common.collect.ImmutableMap");
            return null;
        }
        Map map = (Map) obj;
        if (map.size() == 0) {
            Supplier supplierG = bz1.d;
            if (supplierG == null) {
                try {
                    supplierG = ri2.g(bz1.a.getMethod("of", null));
                    bz1.d = supplierG;
                } catch (NoSuchMethodException e) {
                    od2.a("method not found : com.google.common.collect.ImmutableMap.of", e);
                    return null;
                }
            }
            return supplierG.get();
        }
        if (map.size() != 1) {
            Function functionD = bz1.f;
            if (functionD == null) {
                try {
                    functionD = ri2.d(bz1.a.getMethod("copyOf", Map.class));
                    bz1.f = functionD;
                } catch (NoSuchMethodException e2) {
                    od2.a("method not found : com.google.common.collect.ImmutableBiMap.copyOf", e2);
                    return null;
                }
            }
            return functionD.apply(map);
        }
        if (bz1.e == null) {
            try {
                Method method = bz1.a.getMethod("of", Object.class, Object.class);
                method.setAccessible(true);
                bz1.e = ri2.b(method);
            } catch (NoSuchMethodException e3) {
                od2.a("method not found : com.google.common.collect.ImmutableBiMap.of", e3);
                return null;
            }
        }
        Map$Entry map$Entry = (Map$Entry) map.entrySet().iterator().next();
        return bz1.e.apply(map$Entry.getKey(), map$Entry.getValue());
    }
}
