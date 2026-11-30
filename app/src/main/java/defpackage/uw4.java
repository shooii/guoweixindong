package defpackage;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class uw4 implements pn0 {
    public final pn0 a;
    public final on0 b;
    public boolean c;
    public long d;

    public uw4(pn0 pn0Var, on0 on0Var) {
        this.a = (pn0) fw3.n(pn0Var);
        this.b = (on0) fw3.n(on0Var);
    }

    @Override // defpackage.pn0
    public long a(un0 un0Var) {
        long jA = this.a.a(un0Var);
        this.d = jA;
        if (jA == 0) {
            return 0L;
        }
        if (un0Var.h == -1 && jA != -1) {
            un0Var = un0Var.e(0L, jA);
        }
        this.c = true;
        this.b.a(un0Var);
        return this.d;
    }

    @Override // defpackage.pn0
    public void close() {
        try {
            this.a.close();
        } finally {
            if (this.c) {
                this.c = false;
                this.b.close();
            }
        }
    }

    @Override // defpackage.pn0
    public Map f() {
        return this.a.f();
    }

    @Override // defpackage.pn0
    public Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.pn0
    public void i(s25 s25Var) {
        fw3.n(s25Var);
        this.a.i(s25Var);
    }

    @Override // defpackage.ln0
    public int read(byte[] bArr, int i, int i2) {
        if (this.d == 0) {
            return -1;
        }
        int i3 = this.a.read(bArr, i, i2);
        if (i3 > 0) {
            this.b.write(bArr, i, i3);
            long j = this.d;
            if (j != -1) {
                this.d = j - ((long) i3);
            }
        }
        return i3;
    }
}
