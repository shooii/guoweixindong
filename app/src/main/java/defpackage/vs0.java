package defpackage;

import android.content.Context;
import android.net.Uri;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vs0 implements pn0 {
    public final Context a;
    public final List b = new ArrayList();
    public final pn0 c;
    public pn0 d;
    public pn0 e;
    public pn0 f;
    public pn0 g;
    public pn0 h;
    public pn0 i;
    public pn0 j;
    public pn0 k;

    public vs0(Context context, pn0 pn0Var) {
        this.a = context.getApplicationContext();
        this.c = (pn0) fw3.n(pn0Var);
    }

    @Override // defpackage.pn0
    public long a(un0 un0Var) {
        pn0 pn0VarU;
        fw3.s(this.k == null);
        String scheme = un0Var.a.getScheme();
        if (f85.H0(un0Var.a)) {
            String path = un0Var.a.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                pn0VarU = t();
                this.k = pn0VarU;
            } else {
                pn0VarU = q();
                this.k = pn0VarU;
            }
        } else if ("asset".equals(scheme)) {
            pn0VarU = q();
            this.k = pn0VarU;
        } else if ("content".equals(scheme)) {
            pn0VarU = r();
            this.k = pn0VarU;
        } else if ("rtmp".equals(scheme)) {
            pn0VarU = v();
            this.k = pn0VarU;
        } else if ("udp".equals(scheme)) {
            pn0VarU = w();
            this.k = pn0VarU;
        } else if (JThirdPlatFormInterface.KEY_DATA.equals(scheme)) {
            pn0VarU = s();
            this.k = pn0VarU;
        } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
            pn0VarU = u();
            this.k = pn0VarU;
        } else {
            pn0VarU = this.c;
            this.k = pn0VarU;
        }
        return pn0VarU.a(un0Var);
    }

    @Override // defpackage.pn0
    public void close() {
        pn0 pn0Var = this.k;
        if (pn0Var != null) {
            try {
                pn0Var.close();
            } finally {
                this.k = null;
            }
        }
    }

    @Override // defpackage.pn0
    public Map f() {
        pn0 pn0Var = this.k;
        return pn0Var == null ? Collections.EMPTY_MAP : pn0Var.f();
    }

    @Override // defpackage.pn0
    public Uri getUri() {
        pn0 pn0Var = this.k;
        if (pn0Var == null) {
            return null;
        }
        return pn0Var.getUri();
    }

    @Override // defpackage.pn0
    public void i(s25 s25Var) {
        fw3.n(s25Var);
        this.c.i(s25Var);
        this.b.add(s25Var);
        x(this.d, s25Var);
        x(this.e, s25Var);
        x(this.f, s25Var);
        x(this.g, s25Var);
        x(this.h, s25Var);
        x(this.i, s25Var);
        x(this.j, s25Var);
    }

    public final void p(pn0 pn0Var) {
        for (int i = 0; i < this.b.size(); i++) {
            pn0Var.i((s25) this.b.get(i));
        }
    }

    public final pn0 q() {
        if (this.e == null) {
            le leVar = new le(this.a);
            this.e = leVar;
            p(leVar);
        }
        return this.e;
    }

    public final pn0 r() {
        if (this.f == null) {
            dk0 dk0Var = new dk0(this.a);
            this.f = dk0Var;
            p(dk0Var);
        }
        return this.f;
    }

    @Override // defpackage.ln0
    public int read(byte[] bArr, int i, int i2) {
        return ((pn0) fw3.n(this.k)).read(bArr, i, i2);
    }

    public final pn0 s() {
        if (this.i == null) {
            nn0 nn0Var = new nn0();
            this.i = nn0Var;
            p(nn0Var);
        }
        return this.i;
    }

    public final pn0 t() {
        if (this.d == null) {
            dp1 dp1Var = new dp1();
            this.d = dp1Var;
            p(dp1Var);
        }
        return this.d;
    }

    public final pn0 u() {
        if (this.j == null) {
            o34 o34Var = new o34(this.a);
            this.j = o34Var;
            p(o34Var);
        }
        return this.j;
    }

    public final pn0 v() {
        pn0 pn0Var = this.g;
        if (pn0Var != null) {
            return pn0Var;
        }
        try {
            pn0 pn0Var2 = (pn0) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
            this.g = pn0Var2;
            p(pn0Var2);
        } catch (ClassNotFoundException unused) {
            nn2.h("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
        } catch (Exception e) {
            uy4.a("Error instantiating RTMP extension", e);
            return null;
        }
        pn0 pn0Var3 = this.g;
        if (pn0Var3 != null) {
            return pn0Var3;
        }
        pn0 pn0Var4 = this.c;
        this.g = pn0Var4;
        return pn0Var4;
    }

    public final pn0 w() {
        if (this.h == null) {
            u55 u55Var = new u55();
            this.h = u55Var;
            p(u55Var);
        }
        return this.h;
    }

    public final void x(pn0 pn0Var, s25 s25Var) {
        if (pn0Var != null) {
            pn0Var.i(s25Var);
        }
    }
}
