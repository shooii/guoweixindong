package defpackage;

import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class g93 extends gd3 {
    public static final g93 d = new g93(Object.class);
    public final Type c;

    public g93(Type type) {
        super(AtomicReference.class);
        this.c = type;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Z0()) {
            return null;
        }
        return new AtomicReference(xf2Var.r1(this.c));
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Z0()) {
            return null;
        }
        return new AtomicReference(xf2Var.r1(this.c));
    }
}
