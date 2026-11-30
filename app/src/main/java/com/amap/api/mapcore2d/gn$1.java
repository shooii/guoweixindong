package com.amap.api.mapcore2d;

import android.telephony.CellLocation;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gn$1 extends PhoneStateListener {
    final /* synthetic */ gn a;

    public gn$1(gn gnVar) {
        this.a = gnVar;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCellLocationChanged(CellLocation cellLocation) {
        try {
            if (this.a.a(cellLocation)) {
                gn gnVar = this.a;
                gnVar.e = cellLocation;
                gnVar.f = true;
                gn.a(gnVar, gy.b());
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.telephony.PhoneStateListener
    public final void onServiceStateChanged(ServiceState serviceState) {
        try {
            int state = serviceState.getState();
            if (state == 0) {
                this.a.f();
            } else {
                if (state != 1) {
                    return;
                }
                this.a.h();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.telephony.PhoneStateListener
    public final void onSignalStrengthChanged(int i) {
        try {
            int i2 = this.a.a;
            gn.a(this.a, (i2 == 1 || i2 == 2) ? gy.a(i) : -113);
        } catch (Throwable unused) {
        }
    }

    @Override // android.telephony.PhoneStateListener
    public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
        int iA;
        if (signalStrength == null) {
            return;
        }
        try {
            int i = this.a.a;
            if (i != 1) {
                iA = i != 2 ? -113 : signalStrength.getCdmaDbm();
            } else {
                iA = gy.a(signalStrength.getGsmSignalStrength());
            }
            gn.a(this.a, iA);
        } catch (Throwable unused) {
        }
    }
}
