package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bz1$b implements Function {
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Class clsY = bz1.b;
        if (clsY == null) {
            clsY = c55.y("com.google.common.collect.ImmutableList");
            bz1.b = clsY;
        }
        if (clsY == null) {
            he2.a("class not found : com.google.common.collect.ImmutableList");
            return null;
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            Supplier supplierG = bz1.g;
            if (supplierG == null) {
                try {
                    supplierG = ri2.g(bz1.b.getMethod("of", null));
                    bz1.g = supplierG;
                } catch (NoSuchMethodException e) {
                    od2.a("method not found : com.google.common.collect.ImmutableList.of", e);
                    return null;
                }
            }
            return supplierG.get();
        }
        if (list.size() == 1) {
            if (bz1.h == null) {
                try {
                    bz1.h = ri2.d(bz1.b.getMethod("of", Object.class));
                } catch (NoSuchMethodException e2) {
                    od2.a("method not found : com.google.common.collect.ImmutableList.of", e2);
                    return null;
                }
            }
            return bz1.h.apply(list.get(0));
        }
        Function functionD = bz1.i;
        if (functionD == null) {
            try {
                functionD = ri2.d(bz1.b.getMethod("copyOf", Collection.class));
                bz1.i = functionD;
            } catch (NoSuchMethodException e3) {
                od2.a("method not found : com.google.common.collect.ImmutableList.copyOf", e3);
                return null;
            }
        }
        return functionD.apply(list);
    }
}
