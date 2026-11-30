package defpackage;

import okhttp3.Request$Builder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class m3$a implements Runnable {
    public final /* synthetic */ m3 a;

    public m3$a(m3 m3Var) {
        this.a = m3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (m3.e(this.a)) {
            boolean zD = m3.d(this.a);
            m3 m3Var = this.a;
            if (zD) {
                m3.l(m3Var);
                return;
            }
            m3.j(m3Var, true);
            long jCurrentTimeMillis = System.currentTimeMillis();
            m3.b(this.a).newCall(new Request$Builder().url(cl4.n).head().build()).enqueue(new m3$a$a(this, jCurrentTimeMillis));
        }
    }
}
