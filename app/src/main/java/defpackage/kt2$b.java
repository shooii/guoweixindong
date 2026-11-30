package defpackage;

import android.os.Build$VERSION;
import androidx.media3.exoplayer.p$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kt2$b implements eh$d {
    public final /* synthetic */ kt2 a;

    public kt2$b(kt2 kt2Var) {
        this.a = kt2Var;
    }

    @Override // defpackage.eh$d
    public void a(long j) {
        kt2.p2(this.a, true);
        kt2.q2(this.a).z(j);
    }

    @Override // defpackage.eh$d
    public void b(int i) {
        if (Build$VERSION.SDK_INT >= 35 && kt2.u2(this.a) != null) {
            kt2.u2(this.a).e(i);
        }
        kt2.q2(this.a).q(i);
    }

    @Override // defpackage.eh$d
    public void c(eh$a eh_a) {
        kt2.q2(this.a).t(eh_a);
    }

    @Override // defpackage.eh$d
    public void d(eh$a eh_a) {
        kt2.q2(this.a).s(eh_a);
    }

    @Override // defpackage.eh$d
    public void e(boolean z) {
        kt2.q2(this.a).A(z);
    }

    @Override // defpackage.eh$d
    public void f(Exception exc) {
        nn2.d("MediaCodecAudioRenderer", "Audio sink error", exc);
        kt2.q2(this.a).r(exc);
    }

    @Override // defpackage.eh$d
    public void g() {
        kt2.o2(this.a, true);
    }

    @Override // defpackage.eh$d
    public void h() {
        p$a p_aS2 = kt2.s2(this.a);
        if (p_aS2 != null) {
            p_aS2.a();
        }
    }

    @Override // defpackage.eh$d
    public void i(int i, long j, long j2) {
        kt2.q2(this.a).B(i, j, j2);
    }

    @Override // defpackage.eh$d
    public void j() {
        kt2.t2(this.a);
    }

    @Override // defpackage.eh$d
    public void k() {
        this.a.D2();
    }

    @Override // defpackage.eh$d
    public void l() {
        p$a p_aR2 = kt2.r2(this.a);
        if (p_aR2 != null) {
            p_aR2.b();
        }
    }

    public /* synthetic */ kt2$b(kt2 kt2Var, kt2$a kt2_a) {
        this(kt2Var);
    }
}
