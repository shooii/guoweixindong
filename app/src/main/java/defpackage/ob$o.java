package defpackage;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ob$o {
    public BroadcastReceiver a;
    public final /* synthetic */ ob b;

    public ob$o(ob obVar) {
        this.b = obVar;
    }

    public void a() {
        BroadcastReceiver broadcastReceiver = this.a;
        if (broadcastReceiver != null) {
            try {
                this.b.k.unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter b();

    public abstract int c();

    public abstract void d();

    public void e() {
        a();
        IntentFilter intentFilterB = b();
        if (intentFilterB == null || intentFilterB.countActions() == 0) {
            return;
        }
        BroadcastReceiver ob_o_a = this.a;
        if (ob_o_a == null) {
            ob_o_a = new ob$o$a(this);
            this.a = ob_o_a;
        }
        this.b.k.registerReceiver(ob_o_a, intentFilterB);
    }
}
