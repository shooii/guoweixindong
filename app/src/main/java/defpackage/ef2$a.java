package defpackage;

import java.lang.reflect.Array;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ef2$a implements Function {
    public abstract boolean a(Object obj);

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        if (obj == null) {
            return null;
        }
        int i = 0;
        if (obj instanceof List) {
            List list = (List) obj;
            while (i < list.size()) {
                if (a(list.get(i))) {
                    return Integer.valueOf(i);
                }
                i++;
            }
            return -1;
        }
        if (!obj.getClass().isArray()) {
            return a(obj) ? 0 : null;
        }
        int length = Array.getLength(obj);
        while (i < length) {
            if (a(Array.get(obj, i))) {
                return Integer.valueOf(i);
            }
            i++;
        }
        return -1;
    }
}
