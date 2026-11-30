package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class kt5 extends bv5 {
    public final Context b;
    public final /* synthetic */ ky1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kt5(ky1 ky1Var, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.c = ky1Var;
        this.b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i);
        } else {
            ky1 ky1Var = this.c;
            int iG = ky1Var.g(this.b);
            if (ky1Var.j(iG)) {
                this.c.o(this.b, iG);
            }
        }
    }
}
