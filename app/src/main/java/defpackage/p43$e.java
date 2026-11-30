package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class p43$e extends BroadcastReceiver {
    public final /* synthetic */ p43 a;

    public p43$e(p43 p43Var) {
        this.a = p43Var;
    }

    public static /* synthetic */ void a(p43$e p43_e, Context context) {
        p43.c(p43_e.a, context);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        p43.b(this.a).execute(new r43(this, context));
    }

    public /* synthetic */ p43$e(p43 p43Var, p43$a p43_a) {
        this(p43Var);
    }
}
