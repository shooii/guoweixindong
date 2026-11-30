package androidx.media3.exoplayer;

import defpackage.cs2;
import defpackage.cv2;
import defpackage.iz4;
import defpackage.kv2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n$c implements kv2 {
    public final cs2 a;
    public int d;
    public boolean e;
    public final List c = new ArrayList();
    public final Object b = new Object();

    public n$c(cv2 cv2Var, boolean z) {
        this.a = new cs2(cv2Var, z);
    }

    @Override // defpackage.kv2
    public iz4 a() {
        return this.a.U();
    }

    public void b(int i) {
        this.d = i;
        this.e = false;
        this.c.clear();
    }

    @Override // defpackage.kv2
    public Object getUid() {
        return this.b;
    }
}
