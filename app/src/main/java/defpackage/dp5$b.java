package defpackage;

import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dp5$b extends PhoneStateListener {
    public final /* synthetic */ dp5 a;

    public dp5$b(dp5 dp5Var) {
        this.a = dp5Var;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCellInfoChanged(List list) {
        try {
            zp5.a();
            StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
            sb.append(dp5.p(this.a));
            sb.append(" isStartLocation:");
            sb.append(dp5.u(this.a));
            zp5.a();
            if (dp5.p(this.a) || dp5.u(this.a)) {
                if (dp5.F(this.a) != null) {
                    dp5.F(this.a).p();
                }
                if (gq5.B() - dp5.v(this.a) < 500) {
                    return;
                }
                dp5.k(this.a, dp5.A(this.a));
                this.a.l(list);
                dp5.a(this.a, gq5.B());
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCellLocationChanged(CellLocation cellLocation) {
        zp5.a();
        StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
        sb.append(dp5.p(this.a));
        sb.append(" isStartLocation:");
        sb.append(dp5.u(this.a));
        zp5.a();
        if ((dp5.p(this.a) || dp5.u(this.a)) && gq5.B() - dp5.v(this.a) >= 500) {
            try {
                dp5.k(this.a, cellLocation);
                this.a.l(dp5.D(this.a));
                dp5.a(this.a, gq5.B());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // android.telephony.PhoneStateListener
    public final void onDataConnectionStateChanged(int i) {
        super.onDataConnectionStateChanged(i);
        zp5.a();
    }

    @Override // android.telephony.PhoneStateListener
    public final void onServiceStateChanged(ServiceState serviceState) {
        try {
            zp5.a();
            StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
            sb.append(dp5.p(this.a));
            sb.append(" isStartLocation:");
            sb.append(dp5.u(this.a));
            zp5.a();
            if (dp5.p(this.a) || dp5.u(this.a)) {
                int state = serviceState.getState();
                if (state == 0) {
                    this.a.n(false, false);
                } else {
                    if (state != 1) {
                        return;
                    }
                    this.a.I();
                }
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.telephony.PhoneStateListener
    public final void onSignalStrengthChanged(int i) {
        super.onSignalStrengthChanged(i);
        zp5.a();
    }

    @Override // android.telephony.PhoneStateListener
    public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
        zp5.a();
        StringBuilder sb = new StringBuilder("noLocReqCgiEnable:");
        sb.append(dp5.p(this.a));
        sb.append(" isStartLocation:");
        sb.append(dp5.u(this.a));
        zp5.a();
        if (signalStrength == null) {
            return;
        }
        dp5 dp5Var = this.a;
        dp5Var.k = signalStrength;
        if (dp5.p(dp5Var) || dp5.u(this.a)) {
            try {
                if (dp5.F(this.a) != null) {
                    dp5.F(this.a).p();
                }
            } catch (Throwable unused) {
            }
        }
    }
}
