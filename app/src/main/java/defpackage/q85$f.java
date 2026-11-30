package defpackage;

import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class q85$f extends q85$e {
    public aq3$b[] a;
    public String b;
    public int c;
    public int d;

    public q85$f(q85$f q85_f) {
        super(null);
        this.a = null;
        this.c = 0;
        this.b = q85_f.b;
        this.d = q85_f.d;
        this.a = aq3.f(q85_f.a);
    }

    public boolean c() {
        return false;
    }

    public void d(Path path) {
        path.reset();
        aq3$b[] aq3_bArr = this.a;
        if (aq3_bArr != null) {
            aq3$b.h(aq3_bArr, path);
        }
    }

    public aq3$b[] getPathData() {
        return this.a;
    }

    public String getPathName() {
        return this.b;
    }

    public void setPathData(aq3$b[] aq3_bArr) {
        if (aq3.b(this.a, aq3_bArr)) {
            aq3.k(this.a, aq3_bArr);
        } else {
            this.a = aq3.f(aq3_bArr);
        }
    }

    public q85$f() {
        super(null);
        this.a = null;
        this.c = 0;
    }
}
