package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.HandlerThread;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gn {
    TelephonyManager c;
    CellLocation e;
    private Context l;
    private gl p;
    private Object q;
    int a = 0;
    ArrayList<gm> b = new ArrayList<>();
    private String m = null;
    private ArrayList<gm> n = new ArrayList<>();
    private int o = -113;
    long d = 0;
    private int r = 0;
    private long s = 0;
    boolean f = false;
    PhoneStateListener g = null;
    String h = null;
    boolean i = false;
    StringBuilder j = null;
    HandlerThread k = null;
    private boolean t = false;
    private Object u = new Object();

    public gn(Context context) {
        this.c = null;
        this.p = null;
        this.l = context;
        this.c = (TelephonyManager) gy.a(context, "phone");
        j();
        this.p = new gl();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081 A[Catch: all -> 0x00a6, TRY_LEAVE, TryCatch #2 {all -> 0x00a6, blocks: (B:40:0x007c, B:42:0x0081, B:45:0x0096), top: B:61:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0096 A[Catch: all -> 0x00a6, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00a6, blocks: (B:40:0x007c, B:42:0x0081, B:45:0x0096), top: B:61:0x007c }] */
    /* JADX WARN: Code duplicated, block: B:61:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.telephony.CellLocation] */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [android.telephony.cdma.CdmaCellLocation] */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.amap.api.mapcore2d.gn] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.amap.api.mapcore2d.gm] */
    /* JADX WARN: Type inference failed for: r8v6 */
    private CellLocation a(List<CellInfo> list) {
        GsmCellLocation gsmCellLocation;
        ?? cdmaCellLocation;
        ?? r0 = 0;
        gsmCellLocation = null;
        gsmCellLocation = null;
        r0 = 0;
        GsmCellLocation gsmCellLocation2 = null;
        r0 = 0;
        r0 = 0;
        if (list != null && !list.isEmpty()) {
            int i = 0;
            ?? A = this;
            while (true) {
                if (i >= list.size()) {
                    A = 0;
                    if (A == 0) {
                        gsmCellLocation = null;
                        break;
                    }
                    try {
                        if (A.k != 2) {
                            gsmCellLocation = new GsmCellLocation();
                            try {
                                gsmCellLocation.setLacAndCid(A.c, A.d);
                                break;
                            } catch (Throwable unused) {
                                cdmaCellLocation = 0;
                                gsmCellLocation2 = gsmCellLocation;
                                gsmCellLocation = gsmCellLocation2;
                                r0 = cdmaCellLocation;
                                break;
                            }
                        }
                        cdmaCellLocation = new CdmaCellLocation();
                        try {
                            cdmaCellLocation.setCellLocationData(A.i, A.e, A.f, A.g, A.h);
                            cdmaCellLocation = cdmaCellLocation;
                        } catch (Throwable unused2) {
                        }
                    } catch (Throwable unused3) {
                        cdmaCellLocation = gsmCellLocation2;
                    }
                    gsmCellLocation = gsmCellLocation2;
                    r0 = cdmaCellLocation;
                    break;
                }
                CellInfo cellInfo = list.get(i);
                if (cellInfo != null) {
                    try {
                        boolean zIsRegistered = cellInfo.isRegistered();
                        if (!(cellInfo instanceof CellInfoCdma)) {
                            if (!(cellInfo instanceof CellInfoGsm)) {
                                if (!(cellInfo instanceof CellInfoWcdma)) {
                                    if (cellInfo instanceof CellInfoLte) {
                                        CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                                        if (a(cellInfoLte.getCellIdentity())) {
                                            A = a(cellInfoLte, zIsRegistered);
                                        }
                                    } else {
                                        A = 0;
                                    }
                                    if (A == 0) {
                                        gsmCellLocation = null;
                                        break;
                                    }
                                    if (A.k != 2) {
                                        gsmCellLocation = new GsmCellLocation();
                                        gsmCellLocation.setLacAndCid(A.c, A.d);
                                        break;
                                    }
                                    cdmaCellLocation = new CdmaCellLocation();
                                    cdmaCellLocation.setCellLocationData(A.i, A.e, A.f, A.g, A.h);
                                    cdmaCellLocation = cdmaCellLocation;
                                    gsmCellLocation = gsmCellLocation2;
                                    r0 = cdmaCellLocation;
                                    break;
                                }
                                CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                                if (a(cellInfoWcdma.getCellIdentity())) {
                                    A = a(cellInfoWcdma, zIsRegistered);
                                    if (A == 0) {
                                        gsmCellLocation = null;
                                        break;
                                    }
                                    if (A.k != 2) {
                                        gsmCellLocation = new GsmCellLocation();
                                        gsmCellLocation.setLacAndCid(A.c, A.d);
                                        break;
                                    }
                                    cdmaCellLocation = new CdmaCellLocation();
                                    cdmaCellLocation.setCellLocationData(A.i, A.e, A.f, A.g, A.h);
                                    cdmaCellLocation = cdmaCellLocation;
                                    gsmCellLocation = gsmCellLocation2;
                                    r0 = cdmaCellLocation;
                                    break;
                                }
                            } else {
                                CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                                if (a(cellInfoGsm.getCellIdentity())) {
                                    A = a(cellInfoGsm, zIsRegistered);
                                    if (A == 0) {
                                        gsmCellLocation = null;
                                        break;
                                    }
                                    if (A.k != 2) {
                                        gsmCellLocation = new GsmCellLocation();
                                        gsmCellLocation.setLacAndCid(A.c, A.d);
                                        break;
                                    }
                                    cdmaCellLocation = new CdmaCellLocation();
                                    cdmaCellLocation.setCellLocationData(A.i, A.e, A.f, A.g, A.h);
                                    cdmaCellLocation = cdmaCellLocation;
                                    gsmCellLocation = gsmCellLocation2;
                                    r0 = cdmaCellLocation;
                                    break;
                                }
                            }
                        } else {
                            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                            if (a(cellInfoCdma.getCellIdentity())) {
                                A = A.a(cellInfoCdma, zIsRegistered);
                                if (A == 0) {
                                    gsmCellLocation = null;
                                    break;
                                }
                                if (A.k != 2) {
                                    gsmCellLocation = new GsmCellLocation();
                                    gsmCellLocation.setLacAndCid(A.c, A.d);
                                    break;
                                }
                                cdmaCellLocation = new CdmaCellLocation();
                                cdmaCellLocation.setCellLocationData(A.i, A.e, A.f, A.g, A.h);
                                cdmaCellLocation = cdmaCellLocation;
                                gsmCellLocation = gsmCellLocation2;
                                r0 = cdmaCellLocation;
                                break;
                            }
                        }
                    } catch (Throwable unused4) {
                        continue;
                    }
                } else {
                    continue;
                }
                i++;
                A = A;
            }
            if (r0 == 0) {
                return gsmCellLocation;
            }
        }
        return r0;
    }

    private void b(CellLocation cellLocation, String[] strArr) {
        if (cellLocation == null) {
            return;
        }
        this.b.clear();
        if (gy.c() < 5) {
            return;
        }
        try {
            boolean z = true;
            if (this.q != null) {
                try {
                    Field declaredField = cellLocation.getClass().getDeclaredField("mGsmCellLoc");
                    if (!declaredField.isAccessible()) {
                        declaredField.setAccessible(true);
                    }
                    GsmCellLocation gsmCellLocation = (GsmCellLocation) declaredField.get(cellLocation);
                    if (gsmCellLocation != null && b(gsmCellLocation)) {
                        a(gsmCellLocation, strArr);
                        return;
                    }
                } catch (Throwable unused) {
                }
            }
            if (b(cellLocation)) {
                this.a = 2;
                gm gmVar = new gm(2, true);
                gmVar.a = Integer.parseInt(strArr[0]);
                gmVar.b = Integer.parseInt(strArr[1]);
                gmVar.g = gw.b(cellLocation, "getSystemId", new Object[0]);
                gmVar.h = gw.b(cellLocation, "getNetworkId", new Object[0]);
                gmVar.i = gw.b(cellLocation, "getBaseStationId", new Object[0]);
                gmVar.j = this.o;
                gmVar.e = gw.b(cellLocation, "getBaseStationLatitude", new Object[0]);
                int iB = gw.b(cellLocation, "getBaseStationLongitude", new Object[0]);
                gmVar.f = iB;
                int i = gmVar.e;
                if (i != iB || i <= 0) {
                    z = false;
                }
                if (i < 0 || iB < 0 || i == Integer.MAX_VALUE || iB == Integer.MAX_VALUE || z) {
                    gmVar.e = 0;
                    gmVar.f = 0;
                }
                if (this.b.contains(gmVar)) {
                    return;
                }
                this.b.add(gmVar);
            }
        } catch (Throwable th) {
            gu.a(th, "CgiManager", "hdlCdmaLocChange");
        }
    }

    private gm c(CellLocation cellLocation, String[] strArr) {
        GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
        gm gmVar = new gm(1, true);
        gmVar.a = gy.d(strArr[0]);
        gmVar.b = gy.d(strArr[1]);
        gmVar.c = gsmCellLocation.getLac();
        gmVar.d = gsmCellLocation.getCid();
        gmVar.j = this.o;
        return gmVar;
    }

    private static boolean d(int i) {
        return (i == -1 || i == 0 || i == 65535 || i >= 268435455) ? false : true;
    }

    private void j() {
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager == null) {
            return;
        }
        try {
            this.a = c(telephonyManager.getCellLocation());
        } catch (SecurityException e) {
            this.h = e.getMessage();
        } catch (Throwable th) {
            this.h = null;
            gu.a(th, "CgiManager", "CgiManager");
            this.a = 0;
        }
        try {
            int iU = u();
            this.r = iU;
            this.q = iU != 1 ? gy.a(this.l, "phone2") : gy.a(this.l, "phone_msim");
        } catch (Throwable unused) {
        }
        if (this.k == null) {
            gn$a gn_a = new gn$a(this, "listenerPhoneStateThread");
            this.k = gn_a;
            gn_a.start();
        }
    }

    private void k() {
        int iB;
        this.g = new gn$1(this);
        try {
            iB = gw.b("android.telephony.PhoneStateListener", gy.c() < 7 ? "LISTEN_SIGNAL_STRENGTH" : "LISTEN_SIGNAL_STRENGTHS");
        } catch (Throwable unused) {
            iB = 0;
        }
        TelephonyManager telephonyManager = this.c;
        try {
            if (iB == 0) {
                telephonyManager.listen(this.g, 16);
            } else {
                telephonyManager.listen(this.g, iB | 16);
            }
        } catch (Throwable unused2) {
        }
    }

    private CellLocation l() {
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = telephonyManager.getCellLocation();
                this.h = null;
                if (b(cellLocation)) {
                    this.e = cellLocation;
                    return cellLocation;
                }
            } catch (SecurityException e) {
                this.h = e.getMessage();
            } catch (Throwable th) {
                this.h = null;
                gu.a(th, "CgiManager", "getCellLocation");
            }
        }
        return null;
    }

    private boolean m() {
        return !this.i && gy.b() - this.d >= 10000;
    }

    private void n() {
        h();
    }

    private void o() {
        int iD = d();
        if (iD == 1) {
            if (this.b.isEmpty()) {
                this.a = 0;
            }
        } else if (iD == 2 && this.b.isEmpty()) {
            this.a = 0;
        }
    }

    private void p() {
        if (!this.i && this.c != null) {
            CellLocation cellLocationQ = q();
            if (!b(cellLocationQ)) {
                cellLocationQ = r();
            }
            if (b(cellLocationQ)) {
                this.e = cellLocationQ;
                this.s = gy.b();
            } else if (gy.b() - this.s > JConstants.MIN) {
                this.e = null;
                this.b.clear();
                this.n.clear();
            }
        }
        CellLocation cellLocation = this.e;
        this.f = true;
        if (b(cellLocation)) {
            String[] strArrA = gy.a(this.c);
            int iC = c(this.e);
            if (iC == 1) {
                a(this.e, strArrA);
            } else if (iC == 2) {
                b(this.e, strArrA);
            }
        }
        try {
            if (gy.c() >= 18) {
                t();
            }
        } catch (Throwable unused) {
        }
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null) {
            String networkOperator = telephonyManager.getNetworkOperator();
            this.m = networkOperator;
            if (TextUtils.isEmpty(networkOperator)) {
                return;
            }
            this.a |= 8;
        }
    }

    private CellLocation q() {
        TelephonyManager telephonyManager = this.c;
        CellLocation cellLocationA = null;
        if (telephonyManager == null) {
            return null;
        }
        CellLocation cellLocationL = l();
        if (b(cellLocationL)) {
            return cellLocationL;
        }
        if (gy.c() >= 18) {
            try {
                cellLocationA = a(telephonyManager.getAllCellInfo());
            } catch (SecurityException e) {
                this.h = e.getMessage();
            }
        }
        if (cellLocationA != null) {
            return cellLocationA;
        }
        CellLocation cellLocationA2 = a(telephonyManager, "getCellLocationExt", 1);
        return cellLocationA2 != null ? cellLocationA2 : a(telephonyManager, "getCellLocationGemini", 1);
    }

    private CellLocation r() {
        Object obj = this.q;
        CellLocation cellLocationA = null;
        if (obj == null) {
            return null;
        }
        try {
            Class<?> clsS = s();
            if (!clsS.isInstance(obj)) {
                return null;
            }
            Object objCast = clsS.cast(obj);
            CellLocation cellLocationA2 = a(objCast, "getCellLocation", new Object[0]);
            if (cellLocationA2 != null) {
                return cellLocationA2;
            }
            CellLocation cellLocationA3 = a(objCast, "getCellLocation", 1);
            if (cellLocationA3 != null) {
                return cellLocationA3;
            }
            cellLocationA = a(objCast, "getCellLocationGemini", 1);
            return cellLocationA != null ? cellLocationA : a(objCast, "getAllCellInfo", 1);
        } catch (Throwable th) {
            gu.a(th, "CgiManager", "getSim2Cgi");
            return cellLocationA;
        }
    }

    private Class<?> s() {
        String str;
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        int i = this.r;
        if (i == 0) {
            str = "android.telephony.TelephonyManager";
        } else if (i != 1) {
            str = i != 2 ? null : "android.telephony.TelephonyManager2";
        } else {
            str = "android.telephony.MSimTelephonyManager";
        }
        try {
            return systemClassLoader.loadClass(str);
        } catch (Throwable th) {
            gu.a(th, "CgiManager", "getSim2TmClass");
            return null;
        }
    }

    private void t() {
        SecurityException e;
        List<CellInfo> allCellInfo;
        int size;
        gm gmVarA;
        long jMin;
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager == null) {
            return;
        }
        ArrayList<gm> arrayList = this.n;
        gl glVar = this.p;
        try {
            allCellInfo = telephonyManager.getAllCellInfo();
            try {
                this.h = null;
            } catch (SecurityException e2) {
                e = e2;
                this.h = e.getMessage();
            }
        } catch (SecurityException e3) {
            e = e3;
            allCellInfo = null;
        }
        if (allCellInfo != null && (size = allCellInfo.size()) != 0) {
            if (arrayList != null) {
                arrayList.clear();
            }
            for (int i = 0; i < size; i++) {
                CellInfo cellInfo = allCellInfo.get(i);
                if (cellInfo != null) {
                    try {
                        boolean zIsRegistered = cellInfo.isRegistered();
                        if (cellInfo instanceof CellInfoCdma) {
                            CellInfoCdma cellInfoCdma = (CellInfoCdma) cellInfo;
                            if (a(cellInfoCdma.getCellIdentity())) {
                                gmVarA = a(cellInfoCdma, zIsRegistered);
                                jMin = Math.min(65535L, glVar.a(gmVarA));
                                gmVarA.l = (short) jMin;
                                arrayList.add(gmVarA);
                            }
                        } else if (cellInfo instanceof CellInfoGsm) {
                            CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                            if (a(cellInfoGsm.getCellIdentity())) {
                                gmVarA = a(cellInfoGsm, zIsRegistered);
                                jMin = Math.min(65535L, glVar.a(gmVarA));
                                gmVarA.l = (short) jMin;
                                arrayList.add(gmVarA);
                            }
                        } else if (cellInfo instanceof CellInfoWcdma) {
                            CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                            if (a(cellInfoWcdma.getCellIdentity())) {
                                gmVarA = a(cellInfoWcdma, zIsRegistered);
                                jMin = Math.min(65535L, glVar.a(gmVarA));
                                gmVarA.l = (short) jMin;
                                arrayList.add(gmVarA);
                            }
                        } else if (cellInfo instanceof CellInfoLte) {
                            CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                            if (a(cellInfoLte.getCellIdentity())) {
                                gmVarA = a(cellInfoLte, zIsRegistered);
                                jMin = Math.min(65535L, glVar.a(gmVarA));
                                gmVarA.l = (short) jMin;
                                arrayList.add(gmVarA);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        this.a |= 4;
        glVar.a(arrayList);
    }

    private int u() {
        try {
            Class.forName("android.telephony.MSimTelephonyManager");
            this.r = 1;
        } catch (Throwable unused) {
        }
        if (this.r == 0) {
            try {
                Class.forName("android.telephony.TelephonyManager2");
                this.r = 2;
            } catch (Throwable unused2) {
            }
        }
        return this.r;
    }

    public final TelephonyManager e() {
        return this.c;
    }

    public final void f() {
        try {
            this.i = gy.a(this.l);
            if (m() || this.b.isEmpty()) {
                p();
                this.d = gy.b();
            }
            if (this.i) {
                n();
            } else {
                o();
            }
        } catch (SecurityException e) {
            this.h = e.getMessage();
        } catch (Throwable th) {
            gu.a(th, "CgiManager", "refresh");
        }
    }

    public final void g() {
        PhoneStateListener phoneStateListener;
        this.p.a();
        this.s = 0L;
        synchronized (this.u) {
            this.t = true;
        }
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null && (phoneStateListener = this.g) != null) {
            try {
                telephonyManager.listen(phoneStateListener, 0);
            } catch (Throwable th) {
                gu.a(th, "CgiManager", "destroy");
            }
        }
        this.g = null;
        HandlerThread handlerThread = this.k;
        if (handlerThread != null) {
            handlerThread.quit();
            this.k = null;
        }
        this.o = -113;
        this.c = null;
        this.q = null;
    }

    public final void h() {
        this.h = null;
        this.e = null;
        this.a = 0;
        this.b.clear();
        this.n.clear();
    }

    public final String i() {
        return this.m;
    }

    public final int d() {
        return this.a & 3;
    }

    private int c(CellLocation cellLocation) {
        if (this.i || cellLocation == null) {
            return 0;
        }
        if (cellLocation instanceof GsmCellLocation) {
            return 1;
        }
        try {
            Class.forName("android.telephony.cdma.CdmaCellLocation");
            return 2;
        } catch (Throwable th) {
            gu.a(th, "Utils", "getCellLocT");
            return 0;
        }
    }

    public final int c() {
        return this.a;
    }

    public static /* synthetic */ void c(gn gnVar) {
        gnVar.k();
    }

    private static boolean c(int i) {
        return (i == -1 || i == 0 || i > 65535) ? false : true;
    }

    private CellLocation a(Object obj, String str, Object... objArr) {
        if (obj == null) {
            return null;
        }
        try {
            Object objA = gw.a(obj, str, objArr);
            CellLocation cellLocation = objA != null ? (CellLocation) objA : null;
            if (b(cellLocation)) {
                return cellLocation;
            }
            return null;
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ long a(gn gnVar, long j) {
        gnVar.s = j;
        return j;
    }

    private static gm a(int i, boolean z, int i2, int i3, int i4, int i5, int i6) {
        gm gmVar = new gm(i, z);
        gmVar.a = i2;
        gmVar.b = i3;
        gmVar.c = i4;
        gmVar.d = i5;
        gmVar.j = i6;
        return gmVar;
    }

    private gm a(CellInfoCdma cellInfoCdma, boolean z) {
        int i;
        CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
        String[] strArrA = gy.a(this.c);
        int i2 = 0;
        try {
            i = Integer.parseInt(strArrA[0]);
            try {
                i2 = Integer.parseInt(strArrA[1]);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            i = 0;
        }
        gm gmVarA = a(2, z, i, i2, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
        gmVarA.g = cellIdentity.getSystemId();
        gmVarA.h = cellIdentity.getNetworkId();
        gmVarA.i = cellIdentity.getBasestationId();
        gmVarA.e = cellIdentity.getLatitude();
        gmVarA.f = cellIdentity.getLongitude();
        return gmVarA;
    }

    private static gm a(CellInfoGsm cellInfoGsm, boolean z) {
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        return a(1, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoGsm.getCellSignalStrength().getDbm());
    }

    private static gm a(CellInfoLte cellInfoLte, boolean z) {
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        gm gmVarA = a(3, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getTac(), cellIdentity.getCi(), cellInfoLte.getCellSignalStrength().getDbm());
        gmVarA.o = cellIdentity.getPci();
        return gmVarA;
    }

    private static gm a(CellInfoWcdma cellInfoWcdma, boolean z) {
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        gm gmVarA = a(4, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoWcdma.getCellSignalStrength().getDbm());
        gmVarA.o = cellIdentity.getPsc();
        return gmVarA;
    }

    private static gm a(NeighboringCellInfo neighboringCellInfo, String[] strArr) {
        try {
            gm gmVar = new gm(1, false);
            gmVar.a = Integer.parseInt(strArr[0]);
            gmVar.b = Integer.parseInt(strArr[1]);
            gmVar.c = gw.b(neighboringCellInfo, "getLac", new Object[0]);
            gmVar.d = neighboringCellInfo.getCid();
            gmVar.j = gy.a(neighboringCellInfo.getRssi());
            return gmVar;
        } catch (Throwable th) {
            gu.a(th, "CgiManager", "getGsm");
            return null;
        }
    }

    public static /* synthetic */ Object a(gn gnVar) {
        return gnVar.u;
    }

    public final ArrayList<gm> a() {
        return this.b;
    }

    private void a(CellLocation cellLocation, String[] strArr) {
        if (cellLocation == null || this.c == null) {
            return;
        }
        this.b.clear();
        if (b(cellLocation)) {
            this.a = 1;
            this.b.add(c(cellLocation, strArr));
        }
    }

    public static /* synthetic */ void a(gn gnVar, int i) {
        gnVar.b(i);
    }

    public static boolean a(int i) {
        return i > 0 && i <= 15;
    }

    private static boolean a(int i, int i2) {
        return (i == -1 || i == 0 || i > 65535 || i2 == -1 || i2 == 0 || i2 == 65535 || i2 >= 268435455) ? false : true;
    }

    private static boolean a(CellIdentityCdma cellIdentityCdma) {
        return cellIdentityCdma != null && cellIdentityCdma.getSystemId() > 0 && cellIdentityCdma.getNetworkId() >= 0 && cellIdentityCdma.getBasestationId() >= 0;
    }

    private static boolean a(CellIdentityGsm cellIdentityGsm) {
        return cellIdentityGsm != null && c(cellIdentityGsm.getLac()) && d(cellIdentityGsm.getCid());
    }

    private static boolean a(CellIdentityLte cellIdentityLte) {
        return cellIdentityLte != null && c(cellIdentityLte.getTac()) && d(cellIdentityLte.getCi());
    }

    private static boolean a(CellIdentityWcdma cellIdentityWcdma) {
        return cellIdentityWcdma != null && c(cellIdentityWcdma.getLac()) && d(cellIdentityWcdma.getCid());
    }

    public final boolean a(CellLocation cellLocation) {
        String str;
        if (cellLocation == null) {
            return false;
        }
        int iC = c(cellLocation);
        if (iC != 1) {
            if (iC == 2) {
                try {
                    if (gw.b(cellLocation, "getSystemId", new Object[0]) <= 0 || gw.b(cellLocation, "getNetworkId", new Object[0]) < 0 || gw.b(cellLocation, "getBaseStationId", new Object[0]) < 0) {
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    str = "cgiUseful Cgi.I_CDMA_T";
                    gu.a(th, "CgiManager", str);
                }
            }
            return true;
        }
        try {
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            return a(gsmCellLocation.getLac(), gsmCellLocation.getCid());
        } catch (Throwable th2) {
            th = th2;
            str = "cgiUseful Cgi.I_GSM_T";
        }
        gu.a(th, "CgiManager", str);
        return true;
    }

    private void b(int i) {
        ArrayList<gm> arrayList;
        if (i == -113) {
            this.o = -113;
            return;
        }
        this.o = i;
        int i2 = this.a;
        if ((i2 != 1 && i2 != 2) || (arrayList = this.b) == null || arrayList.isEmpty()) {
            return;
        }
        try {
            this.b.get(0).j = this.o;
        } catch (Throwable unused) {
        }
    }

    public final ArrayList<gm> b() {
        return this.n;
    }

    private boolean b(CellLocation cellLocation) {
        boolean zA = a(cellLocation);
        if (!zA) {
            this.a = 0;
        }
        return zA;
    }

    public static /* synthetic */ boolean b(gn gnVar) {
        return gnVar.t;
    }
}
