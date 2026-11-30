package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kf$b extends BroadcastReceiver {
    public final kf$c a;
    public final mz1 b;
    public final /* synthetic */ kf c;

    public kf$b(kf kfVar, mz1 mz1Var, kf$c kf_c) {
        this.c = kfVar;
        this.b = mz1Var;
        this.a = kf_c;
    }

    public static /* synthetic */ void a(kf$b kf_b) {
        kf_b.b();
    }

    public final void b() {
        if (kf.c(this.c)) {
            this.a.C();
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
            this.b.j(new lf(this));
        }
    }

    public /* synthetic */ kf$b(kf kfVar, mz1 mz1Var, kf$c kf_c, kf$a kf_a) {
        this(kfVar, mz1Var, kf_c);
    }
}
