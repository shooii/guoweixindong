package androidx.media3.exoplayer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import defpackage.yn4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class r$d extends BroadcastReceiver {
    public final /* synthetic */ r a;

    public r$d(r rVar) {
        this.a = rVar;
    }

    public static /* synthetic */ void a(r$d r_d) {
        if (r.f(r_d.a) == null) {
            return;
        }
        r.e(r_d.a).g(r.g(r_d.a, ((r$c) r.e(r_d.a).d()).a));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        r.e(this.a).e(new yn4(this));
    }

    public /* synthetic */ r$d(r rVar, r$a r_a) {
        this(rVar);
    }
}
