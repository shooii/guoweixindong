package androidx.media3.exoplayer;

import defpackage.cs2;
import defpackage.cv2;
import defpackage.iz4;
import defpackage.kv2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h$f implements kv2 {
    public final Object a;
    public final cv2 b;
    public iz4 c;

    public h$f(Object obj, cs2 cs2Var) {
        this.a = obj;
        this.b = cs2Var;
        this.c = cs2Var.U();
    }

    @Override // defpackage.kv2
    public iz4 a() {
        return this.c;
    }

    public void b(iz4 iz4Var) {
        this.c = iz4Var;
    }

    @Override // defpackage.kv2
    public Object getUid() {
        return this.a;
    }
}
