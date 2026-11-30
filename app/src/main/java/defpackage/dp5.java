package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Build$VERSION;
import android.os.Handler;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.CellSignalStrengthNr;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyManager$CellInfoCallback;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.iflytek.sparkchain.utils.Encrypter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dp5 {
    public Context a;
    public TelephonyManager g;
    public bp5 h;
    public SignalStrength k;
    public TelephonyManager$CellInfoCallback n;
    public uo5 x;
    public boolean b = false;
    public boolean c = false;
    public ArrayList d = new ArrayList();
    public String e = null;
    public ArrayList f = new ArrayList();
    public long i = 0;
    public PhoneStateListener j = null;
    public boolean l = false;
    public Object m = new Object();
    public boolean o = false;
    public boolean p = false;
    public StringBuilder q = null;
    public String r = null;
    public String s = null;
    public String t = null;
    public volatile boolean u = true;
    public volatile boolean v = true;
    public volatile boolean w = false;

    public dp5(Context context, Handler handler) {
        this.g = null;
        this.h = null;
        zp5.a();
        this.a = context;
        if (this.g == null) {
            this.g = (TelephonyManager) gq5.h(context, "phone");
        }
        N();
        bp5 bp5Var = new bp5(context, "cellAge", handler);
        this.h = bp5Var;
        bp5Var.c();
    }

    public static /* synthetic */ CellLocation A(dp5 dp5Var) {
        return dp5Var.U();
    }

    public static /* synthetic */ List D(dp5 dp5Var) {
        return dp5Var.V();
    }

    public static /* synthetic */ uo5 F(dp5 dp5Var) {
        return dp5Var.x;
    }

    public static /* synthetic */ long a(dp5 dp5Var, long j) {
        dp5Var.i = j;
        return j;
    }

    public static cp5 b(int i, boolean z, int i2, int i3, int i4, int i5, int i6) {
        cp5 cp5Var = new cp5(i, z);
        cp5Var.a = i2;
        cp5Var.b = i3;
        cp5Var.c = i4;
        cp5Var.d = i5;
        cp5Var.k = i6;
        return cp5Var;
    }

    public static cp5 d(CellInfoGsm cellInfoGsm, boolean z) {
        if (cellInfoGsm == null || cellInfoGsm.getCellIdentity() == null) {
            return null;
        }
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        cp5 cp5VarB = b(1, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoGsm.getCellSignalStrength().getDbm());
        cp5VarB.o = cellInfoGsm.getCellIdentity().getBsic();
        cp5VarB.p = cellInfoGsm.getCellIdentity().getArfcn();
        cp5VarB.q = cellInfoGsm.getCellSignalStrength().getTimingAdvance();
        cp5VarB.s = cellInfoGsm.getCellSignalStrength().getDbm();
        return cp5VarB;
    }

    public static cp5 e(CellInfoLte cellInfoLte, boolean z) {
        if (cellInfoLte == null || cellInfoLte.getCellIdentity() == null) {
            return null;
        }
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        cp5 cp5VarB = b(3, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getTac(), cellIdentity.getCi(), cellInfoLte.getCellSignalStrength().getDbm());
        cp5VarB.o = cellIdentity.getPci();
        cp5VarB.p = cellIdentity.getEarfcn();
        cp5VarB.q = cellInfoLte.getCellSignalStrength().getTimingAdvance();
        cp5VarB.s = cellInfoLte.getCellSignalStrength().getDbm();
        return cp5VarB;
    }

    public static cp5 f(CellInfoNr cellInfoNr, boolean z) {
        int i;
        if (cellInfoNr == null || cellInfoNr.getCellIdentity() == null) {
            return null;
        }
        CellIdentityNr cellIdentityNr = (CellIdentityNr) cellInfoNr.getCellIdentity();
        int tac = cellIdentityNr.getTac();
        int i2 = 0;
        if (tac == Integer.MAX_VALUE && SystemUtils.PRODUCT_HUAWEI.equals(Build.MANUFACTURER)) {
            try {
                tac = bq5.f(cellIdentityNr, "getHwTac", new Object[0]);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        long nci = cellIdentityNr.getNci();
        try {
            i = Integer.parseInt(cellIdentityNr.getMccString());
            try {
                i2 = Integer.parseInt(cellIdentityNr.getMncString());
            } catch (Throwable th2) {
                th = th2;
                th.printStackTrace();
            }
        } catch (Throwable th3) {
            th = th3;
            i = 0;
        }
        cp5 cp5VarB = b(5, z, i, i2, cellIdentityNr.getTac(), 0, ((CellSignalStrengthNr) cellInfoNr.getCellSignalStrength()).getSsRsrp());
        cp5VarB.e = nci;
        if (tac > 16777215) {
            cp5VarB.c = 65535;
        } else if (tac > 65535) {
            cp5VarB.c = 65535;
            cp5VarB.q = tac;
        } else {
            cp5VarB.c = tac;
        }
        cp5VarB.o = cellIdentityNr.getPci();
        cp5VarB.p = cellIdentityNr.getNrarfcn();
        cp5VarB.s = cellInfoNr.getCellSignalStrength().getDbm();
        return cp5VarB;
    }

    public static cp5 g(CellInfoWcdma cellInfoWcdma, boolean z) {
        if (cellInfoWcdma == null || cellInfoWcdma.getCellIdentity() == null) {
            return null;
        }
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        cp5 cp5VarB = b(4, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoWcdma.getCellSignalStrength().getDbm());
        cp5VarB.o = cellIdentity.getPsc();
        cp5VarB.p = cellInfoWcdma.getCellIdentity().getUarfcn();
        cp5VarB.s = cellInfoWcdma.getCellSignalStrength().getDbm();
        return cp5VarB;
    }

    public static /* synthetic */ void k(dp5 dp5Var, CellLocation cellLocation) {
        dp5Var.i(cellLocation);
    }

    public static boolean o(int i) {
        return i > 0 && i <= 15;
    }

    public static /* synthetic */ boolean p(dp5 dp5Var) {
        return dp5Var.v;
    }

    public static int q(int i) {
        return (i * 2) - 113;
    }

    public static /* synthetic */ boolean u(dp5 dp5Var) {
        return dp5Var.u;
    }

    public static /* synthetic */ long v(dp5 dp5Var) {
        return dp5Var.i;
    }

    public static /* synthetic */ boolean z(dp5 dp5Var) {
        dp5Var.o = true;
        return true;
    }

    public final synchronized cp5 B() {
        if (this.p) {
            return null;
        }
        ArrayList arrayList = this.d;
        if (arrayList.size() <= 0) {
            return null;
        }
        return ((cp5) arrayList.get(0)).d();
    }

    public final synchronized cp5 C() {
        if (this.p) {
            return null;
        }
        ArrayList arrayList = this.f;
        if (arrayList.size() <= 0) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            cp5 cp5Var = (cp5) obj;
            if (cp5Var.n) {
                return cp5Var.d();
            }
        }
        return ((cp5) arrayList.get(0)).d();
    }

    public final int E() {
        return P() | (this.b ? 4 : 0) | (this.c ? 8 : 0);
    }

    public final int G() {
        return P() & 3;
    }

    public final TelephonyManager H() {
        return this.g;
    }

    public final synchronized void I() {
        this.t = null;
        this.d.clear();
        this.f.clear();
        this.b = false;
        this.c = false;
    }

    public final String J() {
        return this.t;
    }

    public final String K() {
        return this.e;
    }

    public final synchronized String L() {
        try {
            if (this.p) {
                I();
            }
            StringBuilder sb = this.q;
            if (sb == null) {
                this.q = new StringBuilder();
            } else {
                sb.delete(0, sb.length());
            }
            if (G() == 1) {
                for (int i = 1; i < this.d.size(); i++) {
                    StringBuilder sb2 = this.q;
                    sb2.append("#");
                    sb2.append(((cp5) this.d.get(i)).b);
                    StringBuilder sb3 = this.q;
                    sb3.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb3.append(((cp5) this.d.get(i)).c);
                    StringBuilder sb4 = this.q;
                    sb4.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb4.append(((cp5) this.d.get(i)).d);
                }
            }
            for (int i2 = 1; i2 < this.f.size(); i2++) {
                cp5 cp5Var = (cp5) this.f.get(i2);
                int i3 = cp5Var.l;
                if (i3 == 1 || i3 == 3 || i3 == 4 || i3 == 5) {
                    StringBuilder sb5 = this.q;
                    sb5.append("#");
                    sb5.append(cp5Var.l);
                    StringBuilder sb6 = this.q;
                    sb6.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb6.append(cp5Var.a);
                    StringBuilder sb7 = this.q;
                    sb7.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb7.append(cp5Var.b);
                    StringBuilder sb8 = this.q;
                    sb8.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb8.append(cp5Var.c);
                    StringBuilder sb9 = this.q;
                    sb9.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb9.append(cp5Var.a());
                } else if (i3 == 2) {
                    StringBuilder sb10 = this.q;
                    sb10.append("#");
                    sb10.append(cp5Var.l);
                    StringBuilder sb11 = this.q;
                    sb11.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb11.append(cp5Var.a);
                    StringBuilder sb12 = this.q;
                    sb12.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb12.append(cp5Var.h);
                    StringBuilder sb13 = this.q;
                    sb13.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb13.append(cp5Var.i);
                    StringBuilder sb14 = this.q;
                    sb14.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                    sb14.append(cp5Var.j);
                }
            }
            if (this.q.length() > 0) {
                this.q.deleteCharAt(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.q.toString();
    }

    public final boolean M() {
        try {
            TelephonyManager telephonyManager = this.g;
            if (telephonyManager != null && (!TextUtils.isEmpty(telephonyManager.getSimOperator()) || !TextUtils.isEmpty(this.g.getSimCountryIso()))) {
                return true;
            }
        } catch (Throwable unused) {
        }
        try {
            int iF = gq5.f(gq5.L(this.a));
            return iF == 0 || iF == 4 || iF == 2 || iF == 5 || iF == 3;
        } catch (Throwable unused2) {
            return false;
        }
    }

    public final void N() {
        if (this.g == null) {
            return;
        }
        O();
    }

    public final void O() {
        try {
            if (this.j == null) {
                this.j = new dp5$b(this);
            }
            int i = Build$VERSION.SDK_INT;
            int i2 = 336;
            if (i < 31) {
                zp5.c();
            } else if (this.a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
                this.s = "hasFineLocPerm";
                zp5.c();
            } else {
                this.s = "hasNoFineLocPerm";
                zp5.c();
                i2 = 320;
            }
            if (i >= 31) {
                boolean z = this.a.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
                boolean z2 = this.a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
                if (z && z2) {
                    i2 |= Encrypter.BUFFER_SIZE;
                }
                zp5.c();
                this.r = z ? "hasReadPhoneStatePerm" : "hasNoReadPhoneStatePerm";
                this.s = z2 ? "hasFineLocPerm" : "hasNoFineLocPerm";
                zp5.c();
            } else {
                zp5.c();
                i2 |= Encrypter.BUFFER_SIZE;
            }
            PhoneStateListener phoneStateListener = this.j;
            if (phoneStateListener != null) {
                this.g.listen(phoneStateListener, i2);
                this.w = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final int P() {
        cp5 cp5VarB = B();
        if (cp5VarB != null) {
            return cp5VarB.l;
        }
        return 0;
    }

    public final CellLocation Q() {
        TelephonyManager telephonyManager = this.g;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = telephonyManager.getCellLocation();
                zp5.a();
                this.t = null;
                return cellLocation;
            } catch (SecurityException e) {
                this.t = e.getMessage();
            } catch (Throwable th) {
                this.t = null;
                xp5.h(th, "CgiManager", "getCellLocation");
            }
        }
        return null;
    }

    public final List R() {
        TelephonyManager telephonyManager = this.g;
        if (telephonyManager == null) {
            return null;
        }
        List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
        zp5.a();
        return allCellInfo;
    }

    public final boolean S() {
        return !this.p && gq5.B() - this.i >= 45000;
    }

    public final void T() {
        PhoneStateListener phoneStateListener;
        TelephonyManager telephonyManager = this.g;
        if (telephonyManager != null && (phoneStateListener = this.j) != null) {
            try {
                telephonyManager.listen(phoneStateListener, 0);
                this.w = false;
            } catch (Throwable th) {
                xp5.h(th, "CgiManager", "destroy");
            }
        }
        this.j = null;
    }

    public final CellLocation U() {
        if (this.g == null) {
            return null;
        }
        return Q();
    }

    public final List V() {
        List listR;
        try {
            if (gq5.K() < 18 || this.g == null) {
                return null;
            }
            try {
                listR = R();
                try {
                    this.t = null;
                    return listR;
                } catch (SecurityException e) {
                    e = e;
                    this.t = e.getMessage();
                    return listR;
                }
            } catch (SecurityException e2) {
                e = e2;
                listR = null;
            }
        } catch (Throwable th) {
            xp5.h(th, "Cgi", "getNewCells");
            return null;
        }
    }

    public final cp5 c(CellInfoCdma cellInfoCdma, boolean z) {
        int i;
        if (cellInfoCdma != null && cellInfoCdma.getCellIdentity() != null) {
            CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
            if (cellIdentity.getSystemId() > 0 && cellIdentity.getNetworkId() >= 0 && cellIdentity.getBasestationId() >= 0) {
                CellIdentityCdma cellIdentity2 = cellInfoCdma.getCellIdentity();
                String[] strArrY = gq5.y(this.g);
                int i2 = 0;
                try {
                    i = Integer.parseInt(strArrY[0]);
                    try {
                        i2 = Integer.parseInt(strArrY[1]);
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    i = 0;
                }
                cp5 cp5VarB = b(2, z, i, i2, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
                cp5VarB.h = cellIdentity2.getSystemId();
                cp5VarB.i = cellIdentity2.getNetworkId();
                cp5VarB.j = cellIdentity2.getBasestationId();
                cp5VarB.f = cellIdentity2.getLatitude();
                cp5VarB.g = cellIdentity2.getLongitude();
                cp5VarB.s = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                return cp5VarB;
            }
        }
        return null;
    }

    public final List h() {
        Object obj;
        ArrayList arrayList = new ArrayList();
        List<CellInfo> listR = R();
        if (listR != null) {
            for (CellInfo cellInfo : listR) {
                if (cellInfo instanceof CellInfoCdma) {
                    CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                    CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
                    yn5 yn5Var = new yn5(cellInfo.isRegistered(), true);
                    yn5Var.m = cellIdentity.getLatitude();
                    yn5Var.n = cellIdentity.getLongitude();
                    yn5Var.j = cellIdentity.getSystemId();
                    yn5Var.k = cellIdentity.getNetworkId();
                    yn5Var.l = cellIdentity.getBasestationId();
                    yn5Var.d = cellInfoCdma.getCellSignalStrength().getAsuLevel();
                    yn5Var.c = cellInfoCdma.getCellSignalStrength().getCdmaDbm();
                    obj = yn5Var;
                } else if (cellInfo instanceof CellInfoGsm) {
                    CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                    CellIdentityGsm cellIdentity2 = cellInfoGsm.getCellIdentity();
                    ao5 ao5Var = new ao5(cellInfo.isRegistered(), true);
                    ao5Var.a = String.valueOf(cellIdentity2.getMcc());
                    ao5Var.b = String.valueOf(cellIdentity2.getMnc());
                    ao5Var.j = cellIdentity2.getLac();
                    ao5Var.k = cellIdentity2.getCid();
                    ao5Var.c = cellInfoGsm.getCellSignalStrength().getDbm();
                    ao5Var.d = cellInfoGsm.getCellSignalStrength().getAsuLevel();
                    ao5Var.m = cellIdentity2.getArfcn();
                    ao5Var.n = cellIdentity2.getBsic();
                    obj = ao5Var;
                } else if (cellInfo instanceof CellInfoLte) {
                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                    CellIdentityLte cellIdentity3 = cellInfoLte.getCellIdentity();
                    bo5 bo5Var = new bo5(cellInfo.isRegistered());
                    bo5Var.a = String.valueOf(cellIdentity3.getMcc());
                    bo5Var.b = String.valueOf(cellIdentity3.getMnc());
                    bo5Var.l = cellIdentity3.getPci();
                    bo5Var.d = cellInfoLte.getCellSignalStrength().getAsuLevel();
                    bo5Var.k = cellIdentity3.getCi();
                    bo5Var.j = cellIdentity3.getTac();
                    bo5Var.n = cellInfoLte.getCellSignalStrength().getTimingAdvance();
                    bo5Var.c = cellInfoLte.getCellSignalStrength().getDbm();
                    bo5Var.m = cellIdentity3.getEarfcn();
                    arrayList.add(bo5Var);
                } else if (cellInfo instanceof CellInfoWcdma) {
                    CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                    CellIdentityWcdma cellIdentity4 = cellInfoWcdma.getCellIdentity();
                    co5 co5Var = new co5(cellInfo.isRegistered(), true);
                    co5Var.a = String.valueOf(cellIdentity4.getMcc());
                    co5Var.b = String.valueOf(cellIdentity4.getMnc());
                    co5Var.j = cellIdentity4.getLac();
                    co5Var.k = cellIdentity4.getCid();
                    co5Var.l = cellIdentity4.getPsc();
                    co5Var.d = cellInfoWcdma.getCellSignalStrength().getAsuLevel();
                    co5Var.c = cellInfoWcdma.getCellSignalStrength().getDbm();
                    co5Var.m = cellIdentity4.getUarfcn();
                    obj = co5Var;
                }
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final synchronized void i(CellLocation cellLocation) {
        try {
            String[] strArrY = gq5.y(this.g);
            this.d.clear();
            if (cellLocation instanceof GsmCellLocation) {
                GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                cp5 cp5Var = new cp5(1, true);
                cp5Var.a = gq5.S(strArrY[0]);
                cp5Var.b = gq5.S(strArrY[1]);
                cp5Var.c = gsmCellLocation.getLac();
                cp5Var.d = gsmCellLocation.getCid();
                SignalStrength signalStrength = this.k;
                if (signalStrength != null) {
                    int gsmSignalStrength = signalStrength.getGsmSignalStrength();
                    cp5Var.s = gsmSignalStrength == 99 ? Integer.MAX_VALUE : q(gsmSignalStrength);
                }
                cp5Var.r = false;
                this.h.d(cp5Var);
                this.d.add(cp5Var);
                return;
            }
            if (cellLocation instanceof CdmaCellLocation) {
                CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                cp5 cp5Var2 = new cp5(2, true);
                cp5Var2.a = Integer.parseInt(strArrY[0]);
                cp5Var2.b = Integer.parseInt(strArrY[1]);
                cp5Var2.f = cdmaCellLocation.getBaseStationLatitude();
                cp5Var2.g = cdmaCellLocation.getBaseStationLongitude();
                cp5Var2.h = cdmaCellLocation.getSystemId();
                cp5Var2.i = cdmaCellLocation.getNetworkId();
                cp5Var2.j = cdmaCellLocation.getBaseStationId();
                SignalStrength signalStrength2 = this.k;
                if (signalStrength2 != null) {
                    cp5Var2.s = signalStrength2.getCdmaDbm();
                }
                cp5Var2.r = false;
                this.h.d(cp5Var2);
                this.d.add(cp5Var2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void j(uo5 uo5Var) {
        this.x = uo5Var;
    }

    public final synchronized void l(List list) {
        cp5 cp5VarF;
        try {
            ArrayList arrayList = this.f;
            if (arrayList != null) {
                arrayList.clear();
            }
            if (list != null && list.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    CellInfo cellInfo = (CellInfo) list.get(i);
                    if (cellInfo != null) {
                        boolean zIsRegistered = cellInfo.isRegistered();
                        if (cellInfo instanceof CellInfoCdma) {
                            cp5VarF = c((CellInfoCdma) cellInfo, zIsRegistered);
                        } else if (cellInfo instanceof CellInfoGsm) {
                            cp5VarF = d((CellInfoGsm) cellInfo, zIsRegistered);
                        } else if (cellInfo instanceof CellInfoWcdma) {
                            cp5VarF = g((CellInfoWcdma) cellInfo, zIsRegistered);
                        } else if (cellInfo instanceof CellInfoLte) {
                            cp5VarF = e((CellInfoLte) cellInfo, zIsRegistered);
                        } else {
                            cp5VarF = cellInfo instanceof CellInfoNr ? f((CellInfoNr) cellInfo, zIsRegistered) : null;
                        }
                        if (cp5VarF != null) {
                            this.h.d(cp5VarF);
                            cp5VarF.m = (short) Math.min(65535L, this.h.r(cp5VarF));
                            cp5VarF.r = true;
                            this.f.add(cp5VarF);
                        }
                    }
                }
                this.b = false;
                ArrayList arrayList2 = this.f;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    this.b = true;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void m(boolean z) {
        this.h.g(z);
        this.i = 0L;
        synchronized (this.m) {
            this.l = true;
        }
        T();
        this.k = null;
        this.g = null;
    }

    public final void n(boolean z, boolean z2) {
        try {
            this.p = gq5.n(this.a);
            if (S()) {
                t(z, z2);
                i(U());
                l(V());
            }
            if (this.p) {
                I();
            }
        } catch (SecurityException e) {
            this.t = e.getMessage();
        } catch (Throwable th) {
            xp5.h(th, "CgiManager", "refresh");
        }
    }

    public final void r() {
        try {
            if (Build$VERSION.SDK_INT >= 31) {
                String str = this.a.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 ? "hasFineLocPerm" : "hasNoFineLocPerm";
                String str2 = this.a.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0 ? "hasReadPhoneStatePerm" : "hasNoReadPhoneStatePerm";
                boolean z = true;
                boolean z2 = (TextUtils.isEmpty(this.s) || this.s.equals(str)) ? false : true;
                if (TextUtils.isEmpty(this.r) || this.r.equals(str2)) {
                    z = z2;
                }
                if (z) {
                    zp5.c();
                    O();
                }
            }
        } catch (Throwable unused) {
            zp5.c();
        }
    }

    public final void s(boolean z) {
        this.u = z;
        if (this.v) {
            return;
        }
        if (z && !this.w) {
            O();
        } else {
            if (z || !this.w) {
                return;
            }
            T();
        }
    }

    public final void t(boolean z, boolean z2) {
        if (!this.p && this.g != null && this.a.getApplicationInfo().targetSdkVersion >= 29) {
            if (this.n == null) {
                this.n = new dp5$a(this);
            }
            try {
                this.g.requestCellInfoUpdate(jm5.f().c(), this.n);
            } catch (Throwable th) {
                xp5.h(th, "Cgi", "refreshCgi");
            }
            if (z2 || z) {
                for (int i = 0; !this.o && i < 20; i++) {
                    try {
                        Thread.sleep(5L);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        this.c = false;
        TelephonyManager telephonyManager = this.g;
        if (telephonyManager != null) {
            String networkOperator = telephonyManager.getNetworkOperator();
            this.e = networkOperator;
            if (!TextUtils.isEmpty(networkOperator)) {
                this.c = true;
            }
        }
        this.i = gq5.B();
    }

    public final synchronized ArrayList w() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList.add(((cp5) obj).d());
            }
        }
        return arrayList;
    }

    public final void x(boolean z) {
        this.v = z;
    }

    public final synchronized ArrayList y() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = this.f;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                arrayList.add(((cp5) obj).d());
            }
        }
        return arrayList;
    }
}
