package defpackage;

import androidx.media3.exoplayer.q;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jw0$d implements Comparable {
    public final boolean a;
    public final boolean b;

    public jw0$d(zr1 zr1Var, int i) {
        this.a = (zr1Var.e & 1) != 0;
        this.b = q.m(i, false);
    }

    public int a(jw0$d jw0_d) {
        return jg0.k().h(this.b, jw0_d.b).h(this.a, jw0_d.a).j();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return a((jw0$d) obj);
    }
}
