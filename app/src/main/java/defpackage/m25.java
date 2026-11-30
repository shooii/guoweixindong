package defpackage;

import androidx.media3.exoplayer.p;
import androidx.media3.exoplayer.q;
import androidx.media3.exoplayer.q$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class m25 {
    public m25$a a;
    public xm b;

    public final xm b() {
        return (xm) fw3.n(this.b);
    }

    public abstract k25 c();

    public abstract q$a d();

    public void e(m25$a m25_a, xm xmVar) {
        fw3.s(this.a == null);
        this.a = m25_a;
        this.b = xmVar;
    }

    public final void f() {
        m25$a m25_a = this.a;
        if (m25_a != null) {
            m25_a.b();
        }
    }

    public final void g(p pVar) {
        m25$a m25_a = this.a;
        if (m25_a != null) {
            m25_a.a(pVar);
        }
    }

    public abstract boolean h();

    public abstract void i(Object obj);

    public void j() {
        this.a = null;
        this.b = null;
    }

    public abstract n25 k(q[] qVarArr, e25 e25Var, cv2$b cv2_b, iz4 iz4Var);

    public abstract void l(gf gfVar);

    public abstract void m(k25 k25Var);
}
