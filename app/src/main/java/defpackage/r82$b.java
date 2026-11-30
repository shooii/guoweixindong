package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class r82$b extends BroadcastReceiver {
    public final /* synthetic */ r82 a;

    public r82$b(r82 r82Var) {
        this.a = r82Var;
    }

    public static /* synthetic */ void a(r82$b r82_b, boolean z) {
        r82.b(r82_b.a, z);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
            r82.a(this.a).post(new s82(this, intent.getIntExtra("plugged", -1) <= 0));
        }
    }

    public /* synthetic */ r82$b(r82 r82Var, r82$a r82_a) {
        this(r82Var);
    }
}
