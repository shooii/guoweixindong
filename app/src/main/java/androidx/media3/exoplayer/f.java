package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Build$VERSION;
import android.os.Looper;
import defpackage.jc0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f implements s {
    public final s a;

    public f() {
        if (Build$VERSION.SDK_INT >= 35) {
            this.a = new f$c(null);
        } else {
            this.a = new f$b(null);
        }
    }

    @Override // androidx.media3.exoplayer.s
    public boolean a() {
        return this.a.a();
    }

    @Override // androidx.media3.exoplayer.s
    public void b(s$a s_a, Context context, Looper looper, Looper looper2, jc0 jc0Var) {
        this.a.b(s_a, context, looper, looper2, jc0Var);
    }

    @Override // androidx.media3.exoplayer.s
    public void e() {
        this.a.e();
    }
}
