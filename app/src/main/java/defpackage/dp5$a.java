package defpackage;

import android.telephony.TelephonyManager$CellInfoCallback;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dp5$a extends TelephonyManager$CellInfoCallback {
    public final /* synthetic */ dp5 a;

    public dp5$a(dp5 dp5Var) {
        this.a = dp5Var;
    }

    @Override // android.telephony.TelephonyManager$CellInfoCallback
    public final void onCellInfo(List list) {
        try {
            zp5.a();
            StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
            sb.append(dp5.p(this.a));
            sb.append(" isStartLocation:");
            sb.append(dp5.u(this.a));
            zp5.a();
            if ((dp5.p(this.a) || dp5.u(this.a)) && gq5.B() - dp5.v(this.a) >= 500) {
                dp5.z(this.a);
                dp5.k(this.a, dp5.A(this.a));
                this.a.l(list);
                dp5.a(this.a, gq5.B());
            }
        } catch (SecurityException e) {
            this.a.t = e.getMessage();
        } catch (Throwable th) {
            xp5.h(th, "Cgi", "cellInfo");
        }
    }
}
