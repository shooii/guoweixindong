package defpackage;

import android.content.Context;
import android.telephony.TelephonyManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class p43$b {
    public static void a(Context context, p43 p43Var) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) fw3.n((TelephonyManager) context.getSystemService("phone"));
            p43$b$a p43_b_a = new p43$b$a(p43Var);
            telephonyManager.registerTelephonyCallback(p43.b(p43Var), p43_b_a);
            telephonyManager.unregisterTelephonyCallback(p43_b_a);
        } catch (RuntimeException unused) {
            p43.d(p43Var, 5);
        }
    }
}
