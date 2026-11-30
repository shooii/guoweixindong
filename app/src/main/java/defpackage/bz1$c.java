package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bz1$c implements Function {
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Class clsY = bz1.c;
        if (clsY == null) {
            clsY = c55.y("com.google.common.collect.ImmutableSet");
            bz1.c = clsY;
        }
        if (clsY == null) {
            he2.a("class not found : com.google.common.collect.ImmutableSet");
            return null;
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            Supplier supplierG = bz1.j;
            if (supplierG == null) {
                try {
                    supplierG = ri2.g(bz1.c.getMethod("of", null));
                    bz1.j = supplierG;
                } catch (NoSuchMethodException e) {
                    od2.a("method not found : com.google.common.collect.ImmutableSet.of", e);
                    return null;
                }
            }
            return supplierG.get();
        }
        if (list.size() == 1) {
            if (bz1.k == null) {
                try {
                    bz1.k = ri2.d(bz1.c.getMethod("of", Object.class));
                } catch (NoSuchMethodException e2) {
                    od2.a("method not found : com.google.common.collect.ImmutableSet.of", e2);
                    return null;
                }
            }
            return bz1.k.apply(list.get(0));
        }
        Function functionD = bz1.l;
        if (functionD == null) {
            try {
                functionD = ri2.d(bz1.c.getMethod("copyOf", Collection.class));
                bz1.l = functionD;
            } catch (NoSuchMethodException e3) {
                od2.a("method not found : com.google.common.collect.ImmutableSet.copyOf", e3);
                return null;
            }
        }
        return functionD.apply(list);
    }
}
