package defpackage;

import android.content.Context;
import androidx.media3.exoplayer.q;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zq$b implements q62$a {
    public final Context a;
    public int b = -1;

    public zq$b(Context context) {
        this.a = (Context) fw3.n(context);
    }

    @Override // defpackage.q62$a
    public int a(zr1 zr1Var) {
        String str = zr1Var.o;
        if (str == null || !vz2.m(str)) {
            return q.t(0);
        }
        return f85.C0(zr1Var.o) ? q.t(4) : q.t(1);
    }

    @Override // defpackage.q62$a
    public /* bridge */ /* synthetic */ q62 b() {
        return c();
    }

    public zq c() {
        return new zq(this.a, this.b, null);
    }
}
