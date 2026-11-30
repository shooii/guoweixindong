package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class jx4$a extends ix4 {
    public final /* synthetic */ jx4 a;

    public jx4$a(jx4 jx4Var) {
        this.a = jx4Var;
    }

    @Override // defpackage.ix4
    public void a(int i) {
        jx4.a(this.a, true);
        jx4$b jx4_b = (jx4$b) jx4.b(this.a).get();
        if (jx4_b != null) {
            jx4_b.a();
        }
    }

    @Override // defpackage.ix4
    public void b(Typeface typeface, boolean z) {
        if (z) {
            return;
        }
        jx4.a(this.a, true);
        jx4$b jx4_b = (jx4$b) jx4.b(this.a).get();
        if (jx4_b != null) {
            jx4_b.a();
        }
    }
}
