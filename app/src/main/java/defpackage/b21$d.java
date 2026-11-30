package defpackage;

import android.content.res.Resources;
import android.content.res.Resources$NotFoundException;
import android.content.res.Resources$Theme;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b21$d implements hn0 {
    public final Resources$Theme a;
    public final Resources b;
    public final b21$e c;
    public final int d;
    public Object e;

    public b21$d(Resources$Theme resources$Theme, Resources resources, b21$e b21_e, int i) {
        this.a = resources$Theme;
        this.b = resources;
        this.c = b21_e;
        this.d = i;
    }

    @Override // defpackage.hn0
    public Class a() {
        return this.c.a();
    }

    @Override // defpackage.hn0
    public void b() {
        Object obj = this.e;
        if (obj != null) {
            try {
                this.c.close(obj);
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.hn0
    public void d(mx3 mx3Var, hn0$a hn0_a) {
        try {
            Object objB = this.c.b(this.a, this.b, this.d);
            this.e = objB;
            hn0_a.f(objB);
        } catch (Resources$NotFoundException e) {
            hn0_a.c(e);
        }
    }

    @Override // defpackage.hn0
    public qn0 e() {
        return qn0.LOCAL;
    }

    @Override // defpackage.hn0
    public void cancel() {
    }
}
