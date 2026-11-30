package defpackage;

import android.telephony.TelephonyCallback;
import android.telephony.TelephonyCallback$DisplayInfoListener;
import android.telephony.TelephonyDisplayInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class p43$b$a extends TelephonyCallback implements TelephonyCallback$DisplayInfoListener {
    public final p43 a;

    public p43$b$a(p43 p43Var) {
        this.a = p43Var;
    }

    public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
        int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
        p43.d(this.a, overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
    }
}
