package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kf {
    public final Context a;
    public final kf$b b;
    public final mz1 c;
    public boolean d;

    public kf(Context context, Looper looper, Looper looper2, kf$c kf_c, jc0 jc0Var) {
        this.a = context.getApplicationContext();
        this.c = jc0Var.c(looper, null);
        this.b = new kf$b(this, jc0Var.c(looper2, null), kf_c, null);
    }

    public static /* synthetic */ void a(kf kfVar) {
        kfVar.a.registerReceiver(kfVar.b, new IntentFilter("android.media.AUDIO_BECOMING_NOISY"));
    }

    public static /* synthetic */ void b(kf kfVar) {
        kfVar.a.unregisterReceiver(kfVar.b);
    }

    public static /* synthetic */ boolean c(kf kfVar) {
        return kfVar.d;
    }

    public void d(boolean z) {
        if (z == this.d) {
            return;
        }
        mz1 mz1Var = this.c;
        if (z) {
            mz1Var.j(new hf(this));
            this.d = true;
        } else {
            mz1Var.j(new jf(this));
            this.d = false;
        }
    }
}
