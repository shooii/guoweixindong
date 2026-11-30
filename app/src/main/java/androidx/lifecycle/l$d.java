package androidx.lifecycle;

import defpackage.aj3;
import defpackage.uk2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class l$d {
    public final aj3 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ l d;

    public l$d(l lVar, aj3 aj3Var) {
        this.d = lVar;
        this.a = aj3Var;
    }

    public void a(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        this.d.b(z ? 1 : -1);
        if (this.b) {
            this.d.d(this);
        }
    }

    public boolean c(uk2 uk2Var) {
        return false;
    }

    public abstract boolean d();

    public void b() {
    }
}
