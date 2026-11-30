package defpackage;

import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class m3$a$a implements Callback {
    public final /* synthetic */ long a;
    public final /* synthetic */ m3$a b;

    public m3$a$a(m3$a m3_a, long j) {
        this.b = m3_a;
        this.a = j;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        m3.j(this.b.a, false);
        m3 m3Var = this.b.a;
        m3.i(m3Var, m3.c(m3Var) + 1);
        m3.n(this.b.a);
        if (m3.c(this.b.a) >= 3 && m3.f(this.b.a) != null) {
            m3.f(this.b.a).onDisconnected();
        }
        m3.l(this.b.a);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        m3.j(this.b.a, false);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
        m3.i(this.b.a, 0);
        double dA = m3.a(this.b.a);
        m3$a m3_a = this.b;
        if (dA < 0.0d) {
            m3.h(m3_a.a, jCurrentTimeMillis);
        } else {
            m3 m3Var = m3_a.a;
            m3.h(m3Var, (m3.a(m3Var) * 0.7d) + (jCurrentTimeMillis * 0.3d));
        }
        m3 m3Var2 = this.b.a;
        m3.m(m3Var2, m3.a(m3Var2));
        double dAbs = Math.abs(jCurrentTimeMillis - m3.a(this.b.a));
        m3$a m3_a2 = this.b;
        if (dAbs < 100.0d) {
            m3 m3Var3 = m3_a2.a;
            m3.k(m3Var3, m3.g(m3Var3) + 1);
        } else {
            m3.k(m3_a2.a, 0);
        }
        int iG = m3.g(this.b.a);
        m3$a m3_a3 = this.b;
        if (iG < 2) {
            m3.l(m3_a3.a);
            return;
        }
        if (m3.f(m3_a3.a) != null) {
            m3.f(this.b.a).a(jCurrentTimeMillis, m3.a(this.b.a));
        }
        m3.l(this.b.a);
    }
}
