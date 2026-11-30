package defpackage;

import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vc3 extends gd3 {
    public static final vc3 c = new vc3();

    public vc3() {
        super(String.class);
    }

    @Override // defpackage.w63
    public Object createInstance(Map map, long j) {
        if (map == null) {
            return null;
        }
        return td2.s(map);
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return xf2Var.E2();
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        return xf2Var.E2();
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        if (collection == null) {
            return null;
        }
        return td2.s(collection);
    }
}
