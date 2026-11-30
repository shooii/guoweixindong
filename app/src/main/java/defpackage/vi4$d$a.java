package defpackage;

import android.net.ConnectivityManager$NetworkCallback;
import android.net.Network;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vi4$d$a extends ConnectivityManager$NetworkCallback {
    public final /* synthetic */ vi4$d a;

    public vi4$d$a(vi4$d vi4_d) {
        this.a = vi4_d;
    }

    public void a(boolean z) {
        b85.a();
        vi4$d vi4_d = this.a;
        boolean z2 = vi4_d.a;
        vi4_d.a = z;
        if (z2 != z) {
            vi4_d.b.a(z);
        }
    }

    public final void b(boolean z) {
        b85.u(new vi4$d$a$a(this, z));
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public void onAvailable(Network network) {
        b(true);
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public void onLost(Network network) {
        b(false);
    }
}
