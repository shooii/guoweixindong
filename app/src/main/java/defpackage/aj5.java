package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.text.TextUtils;
import com.amap.api.fence.GeoFence;
import com.amap.api.fence.GeoFenceListener;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.DPoint;
import com.huawei.hms.common.internal.RequestManager;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class aj5 {
    public static boolean A = false;
    public Context b;
    public dq5 a = null;
    public PendingIntent c = null;
    public String d = null;
    public GeoFenceListener e = null;
    public Object f = new Object();
    public volatile int g = 1;
    public ArrayList h = new ArrayList();
    public aj5$d i = null;
    public Object j = new Object();
    public Object k = new Object();
    public aj5$b l = null;
    public aj5$c m = null;
    public volatile boolean n = false;
    public volatile boolean o = false;
    public volatile boolean p = false;
    public jk5 q = null;
    public ul5 r = null;
    public AMapLocationClient s = null;
    public volatile AMapLocation t = null;
    public long u = 0;
    public AMapLocationClientOption v = null;
    public int w = 0;
    public AMapLocationListener x = new aj5$a(this);
    public final int y = 3;
    public volatile boolean z = false;

    public aj5(Context context) {
        this.b = null;
        try {
            this.b = context.getApplicationContext();
            b0();
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManger", "<init>");
        }
    }

    public static float A(DPoint dPoint, List list) {
        float fMax = Float.MIN_VALUE;
        if (dPoint != null && list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                fMax = Math.max(fMax, gq5.d(dPoint, (DPoint) it.next()));
            }
        }
        return fMax;
    }

    public static DPoint B(List list) {
        DPoint dPoint = new DPoint();
        if (list != null) {
            try {
                Iterator it = list.iterator();
                double latitude = 0.0d;
                double longitude = 0.0d;
                while (it.hasNext()) {
                    DPoint dPoint2 = (DPoint) it.next();
                    latitude += dPoint2.getLatitude();
                    longitude += dPoint2.getLongitude();
                }
                return new DPoint(gq5.z(latitude / ((double) list.size())), gq5.z(longitude / ((double) list.size())));
            } catch (Throwable th) {
                xp5.h(th, "GeoFenceUtil", "getPolygonCenter");
            }
        }
        return dPoint;
    }

    public static boolean H(AMapLocation aMapLocation, GeoFence geoFence) {
        boolean z = false;
        try {
            if (y(aMapLocation, geoFence)) {
                if (geoFence.getEnterTime() == -1) {
                    if (geoFence.getStatus() != 1) {
                        geoFence.setEnterTime(gq5.B());
                        geoFence.setStatus(1);
                        return true;
                    }
                } else if (geoFence.getStatus() != 3 && gq5.B() - geoFence.getEnterTime() > 600000) {
                    geoFence.setStatus(3);
                    return true;
                }
            } else if (geoFence.getStatus() != 2) {
                try {
                    geoFence.setStatus(2);
                    geoFence.setEnterTime(-1L);
                    return true;
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    xp5.h(th, "Utils", "isFenceStatusChanged");
                    return z;
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean I(AMapLocation aMapLocation, List list) {
        if (list.size() < 3) {
            return false;
        }
        return xp5.l(new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()), list);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x001d A[PHI: r2
  0x001d: PHI (r2v3 int) = (r2v2 int), (r2v4 int) binds: [B:14:0x0015, B:16:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    public static int N(int i) {
        if (i != 1) {
            int i2 = 7;
            if (i != 7 && i != 4 && i != 5 && i != 16 && i != 17) {
                switch (i) {
                    case 10000:
                        i = 0;
                        break;
                    case 10001:
                    case 10002:
                    case 10007:
                    case 10008:
                    case 10009:
                    case RequestManager.NOTIFY_CONNECT_FAILED /* 10012 */:
                    case RequestManager.NOTIFY_CONNECT_SUSPENDED /* 10013 */:
                        i = i2;
                        break;
                    case 10003:
                    case 10004:
                    case 10005:
                    case 10006:
                    case 10010:
                    case RequestManager.NOTIFY_CONNECT_SUCCESS /* 10011 */:
                    case 10014:
                    case 10015:
                    case 10016:
                    case 10017:
                        i = 4;
                        break;
                    default:
                        i2 = 8;
                        switch (i) {
                            case 20000:
                            case ErrorCode.ERROR_NO_NETWORK /* 20001 */:
                            case ErrorCode.ERROR_NETWORK_TIMEOUT /* 20002 */:
                                i = 1;
                                break;
                            case ErrorCode.ERROR_NET_EXCEPTION /* 20003 */:
                            default:
                                i = i2;
                                break;
                        }
                        break;
                }
            }
        }
        if (i != 0) {
            p("添加围栏失败", i, "searchErrCode is ".concat(String.valueOf(i)), new String[0]);
        }
        return i;
    }

    public static float a(AMapLocation aMapLocation, List list) {
        float fMin = Float.MAX_VALUE;
        if (aMapLocation != null && aMapLocation.getErrorCode() == 0 && list != null && !list.isEmpty()) {
            DPoint dPoint = new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GeoFence geoFence = (GeoFence) it.next();
                if (geoFence.isAble()) {
                    float fD = gq5.d(dPoint, geoFence.getCenter());
                    if (fD > geoFence.getMinDis2Center() && fD < geoFence.getMaxDis2Center()) {
                        return 0.0f;
                    }
                    if (fD > geoFence.getMaxDis2Center()) {
                        fMin = Math.min(fMin, fD - geoFence.getMaxDis2Center());
                    }
                    if (fD < geoFence.getMinDis2Center()) {
                        fMin = Math.min(fMin, geoFence.getMinDis2Center() - fD);
                    }
                }
            }
        }
        return fMin;
    }

    public static float b(DPoint dPoint, List list) {
        float fMin = Float.MAX_VALUE;
        if (dPoint != null && list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                fMin = Math.min(fMin, gq5.d(dPoint, (DPoint) it.next()));
            }
        }
        return fMin;
    }

    public static Bundle e(GeoFence geoFence, String str, String str2, int i, int i2) {
        Bundle bundle = new Bundle();
        if (str == null) {
            str = "";
        }
        bundle.putString(GeoFence.BUNDLE_KEY_FENCEID, str);
        bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str2);
        bundle.putInt(GeoFence.BUNDLE_KEY_FENCESTATUS, i);
        bundle.putInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, i2);
        bundle.putParcelable(GeoFence.BUNDLE_KEY_FENCE, geoFence);
        return bundle;
    }

    public static void p(String str, int i, String str2, String... strArr) {
        StringBuffer stringBuffer = new StringBuffer("===========================================\n");
        stringBuffer.append("              " + str + "                ");
        stringBuffer.append("\n-------------------------------------------\n");
        stringBuffer.append("errorCode:".concat(String.valueOf(i)));
        stringBuffer.append("\n");
        stringBuffer.append("错误信息:".concat(String.valueOf(str2)));
        stringBuffer.append("\n");
        if (strArr.length > 0) {
            for (String str3 : strArr) {
                stringBuffer.append(str3);
                stringBuffer.append("\n");
            }
        }
        stringBuffer.append("===========================================\n");
    }

    public static boolean v(int i, String str, String str2, DPoint dPoint) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (i != 1) {
            if (i == 2) {
                if (dPoint == null) {
                    return false;
                }
                if (dPoint.getLatitude() > 90.0d || dPoint.getLatitude() < -90.0d || dPoint.getLongitude() > 180.0d || dPoint.getLongitude() < -180.0d) {
                    p("添加围栏失败", 0, "经纬度错误，传入的纬度：" + dPoint.getLatitude() + "传入的经度:" + dPoint.getLongitude(), new String[0]);
                    return false;
                }
            }
        } else if (TextUtils.isEmpty(str2)) {
            return false;
        }
        return true;
    }

    public static boolean x(GeoFence geoFence, int i) {
        boolean z = false;
        if ((i & 1) == 1) {
            try {
                if (geoFence.getStatus() == 1) {
                    z = true;
                }
                if ((i & 2) == 2 && geoFence.getStatus() == 2) {
                    z = true;
                }
                if ((i & 4) != 4 && geoFence.getStatus() == 3) {
                    return true;
                }
            } catch (Throwable th) {
                xp5.h(th, "Utils", "remindStatus");
            }
        } else {
            if ((i & 2) == 2) {
                z = true;
            }
            if ((i & 4) != 4) {
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0048 A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #0 {all -> 0x0045, blocks: (B:3:0x0001, B:6:0x0009, B:8:0x000f, B:10:0x0019, B:18:0x0029, B:19:0x0031, B:21:0x0037, B:27:0x0048), top: B:33:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0056 A[RETURN] */
    public static boolean y(AMapLocation aMapLocation, GeoFence geoFence) {
        boolean z = false;
        try {
            if (gq5.q(aMapLocation) && geoFence != null && geoFence.getPointList() != null && !geoFence.getPointList().isEmpty()) {
                int type = geoFence.getType();
                if (type != 0) {
                    if (type != 1) {
                        if (type != 2) {
                            if (type != 3) {
                            }
                        } else if (z(aMapLocation, geoFence.getCenter(), geoFence.getRadius())) {
                            return true;
                        }
                    }
                    Iterator<List<DPoint>> it = geoFence.getPointList().iterator();
                    while (it.hasNext()) {
                        if (I(aMapLocation, it.next())) {
                            z = true;
                        }
                    }
                    return z;
                }
                if (z(aMapLocation, geoFence.getCenter(), geoFence.getRadius())) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            xp5.h(th, "Utils", "isInGeoFence");
            return false;
        }
    }

    public static boolean z(AMapLocation aMapLocation, DPoint dPoint, float f) {
        return gq5.e(new double[]{dPoint.getLatitude(), dPoint.getLongitude(), aMapLocation.getLatitude(), aMapLocation.getLongitude()}) <= f;
    }

    public final List C() {
        try {
            ArrayList arrayList = this.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.h = arrayList;
            }
            return (ArrayList) arrayList.clone();
        } catch (Throwable unused) {
            return new ArrayList();
        }
    }

    public final void D(int i) {
        try {
            synchronized (this.j) {
                try {
                    aj5$b aj5_b = this.l;
                    if (aj5_b != null) {
                        aj5_b.removeMessages(i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            xp5.h(th2, "GeoFenceManager", "removeActionHandlerMessage");
        }
    }

    public final void E(int i, Bundle bundle) {
        int iC;
        int i2;
        int i3;
        int i4;
        String strB;
        int iN;
        Bundle bundle2 = new Bundle();
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            if (bundle == null || bundle.isEmpty()) {
                i2 = 1;
            } else {
                List arrayList2 = new ArrayList();
                String string = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                String string2 = bundle.getString("keyWords");
                String string3 = bundle.getString("city");
                String string4 = bundle.getString("poiType");
                DPoint dPoint = (DPoint) bundle.getParcelable("centerPoint");
                int i5 = bundle.getInt("searchSize", 10);
                float f = bundle.getFloat("aroundRadius", 3000.0f);
                if (v(i, string2, string4, dPoint)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString(GeoFence.BUNDLE_KEY_CUSTOMID, string);
                    bundle3.putString("pendingIntentAction", this.d);
                    bundle3.putLong("expiration", -1L);
                    bundle3.putInt("activatesAction", this.g);
                    if (i == 1) {
                        i3 = 2;
                        i4 = 3;
                        bundle3.putFloat("fenceRadius", 1000.0f);
                        strB = this.q.b(this.b, "http://restsdk.amap.com/v3/place/text?", string2, string4, string3, String.valueOf(i5));
                    } else if (i != 2) {
                        strB = i != 3 ? null : this.q.a(this.b, "http://restsdk.amap.com/v3/config/district?", string2);
                        i4 = 3;
                        i3 = 2;
                    } else {
                        double dZ = gq5.z(dPoint.getLatitude());
                        double dZ2 = gq5.z(dPoint.getLongitude());
                        int iIntValue = Float.valueOf(f).intValue();
                        bundle3.putFloat("fenceRadius", 200.0f);
                        jk5 jk5Var = this.q;
                        Context context = this.b;
                        String strValueOf = String.valueOf(i5);
                        String strValueOf2 = String.valueOf(dZ);
                        String strValueOf3 = String.valueOf(dZ2);
                        String strValueOf4 = String.valueOf(iIntValue);
                        i4 = 3;
                        i3 = 2;
                        strB = jk5Var.c(context, "http://restsdk.amap.com/v3/place/around?", string2, string4, strValueOf, strValueOf2, strValueOf3, strValueOf4);
                    }
                    if (strB != null) {
                        int iB = 1 == i ? ul5.b(strB, arrayList2, bundle3) : 0;
                        if (i3 == i) {
                            iB = ul5.e(strB, arrayList2, bundle3);
                        }
                        if (i4 == i) {
                            iB = this.r.f(strB, arrayList2, bundle3);
                        }
                        if (iB != 10000) {
                            iN = N(iB);
                        } else if (arrayList2.isEmpty()) {
                            iN = 16;
                        } else {
                            iC = c(arrayList2);
                            if (iC == 0) {
                                try {
                                    arrayList.addAll(arrayList2);
                                } catch (Throwable th) {
                                    th = th;
                                    try {
                                        xp5.h(th, "GeoFenceManager", "doAddGeoFenceNearby");
                                        bundle2.putInt("errorCode", 8);
                                    } finally {
                                        bundle2.putInt("errorCode", iC);
                                        i(1000, bundle2);
                                    }
                                }
                            }
                        }
                        iC = iN;
                    } else {
                        iC = 4;
                    }
                } else {
                    iC = 1;
                }
                bundle2.putString(GeoFence.BUNDLE_KEY_CUSTOMID, string);
                bundle2.putParcelableArrayList("resultList", arrayList);
                i2 = iC;
            }
            bundle2.putInt("errorCode", i2);
        } catch (Throwable th2) {
            th = th2;
            iC = 0;
        }
        int i6 = 1000;
    }

    public final void F(Bundle bundle) {
        String string;
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            String str = "";
            int iJ = 1;
            if (bundle == null || bundle.isEmpty()) {
                string = str;
            } else {
                DPoint dPoint = (DPoint) bundle.getParcelable("centerPoint");
                string = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                if (dPoint == null) {
                    str = string;
                    string = str;
                } else if (dPoint.getLatitude() > 90.0d || dPoint.getLatitude() < -90.0d || dPoint.getLongitude() > 180.0d || dPoint.getLongitude() < -180.0d) {
                    p("添加围栏失败", 1, "经纬度错误，传入的纬度：" + dPoint.getLatitude() + "传入的经度:" + dPoint.getLongitude(), new String[0]);
                } else {
                    GeoFence geoFenceF = f(bundle, false);
                    iJ = J(geoFenceF);
                    if (iJ == 0) {
                        arrayList.add(geoFenceF);
                    }
                }
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("errorCode", iJ);
            bundle2.putParcelableArrayList("resultList", arrayList);
            bundle2.putString(GeoFence.BUNDLE_KEY_CUSTOMID, string);
            i(1000, bundle2);
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "doAddGeoFenceRound");
        }
    }

    public final void G(GeoFence geoFence) {
        try {
            synchronized (this.f) {
                try {
                    if (this.b != null && (this.c != null || geoFence.getPendingIntent() != null)) {
                        Intent intent = new Intent();
                        intent.putExtras(e(geoFence, geoFence.getFenceId(), geoFence.getCustomId(), geoFence.getStatus(), 0));
                        String str = this.d;
                        if (str != null) {
                            intent.setAction(str);
                        }
                        intent.setPackage(tq5.g(this.b));
                        (geoFence.getPendingIntent() != null ? geoFence.getPendingIntent() : this.c).send(this.b, 0, intent);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            xp5.h(th2, "GeoFenceManager", "resultTriggerGeoFence");
        }
    }

    public final int J(GeoFence geoFence) {
        try {
            ArrayList arrayList = this.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.h = arrayList;
            }
            if (arrayList.contains(geoFence)) {
                return 17;
            }
            this.h.add(geoFence);
            return 0;
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "addGeoFence2List");
            p("添加围栏失败", 8, th.getMessage(), new String[0]);
            return 8;
        }
    }

    public final void K() {
        try {
            if (!this.o) {
                return;
            }
            ArrayList arrayList = this.h;
            if (arrayList != null) {
                arrayList.clear();
                this.h = null;
            }
            if (this.p) {
                return;
            }
            f0();
            AMapLocationClient aMapLocationClient = this.s;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
                this.s.onDestroy();
            }
            this.s = null;
            aj5$c aj5_c = this.m;
            if (aj5_c != null) {
                aj5_c.quitSafely();
            }
            this.m = null;
            this.q = null;
            synchronized (this.f) {
                try {
                    PendingIntent pendingIntent = this.c;
                    if (pendingIntent != null) {
                        pendingIntent.cancel();
                    }
                    this.c = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            e0();
            dq5 dq5Var = this.a;
            if (dq5Var != null) {
                dq5Var.u(this.b);
            }
        } catch (Throwable unused) {
        }
        this.n = false;
        this.o = false;
    }

    public final void L(int i) {
        try {
            if (this.b != null) {
                synchronized (this.f) {
                    try {
                        if (this.c != null) {
                            Intent intent = new Intent();
                            intent.putExtras(e(null, null, null, 4, i));
                            this.c.send(this.b, 0, intent);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            xp5.h(th2, "GeoFenceManager", "resultRemindLocationError");
        }
    }

    public final void M(Bundle bundle) {
        GeoFence geoFenceF;
        try {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            String str = "";
            int iJ = 1;
            if (bundle != null && !bundle.isEmpty()) {
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("pointList");
                String string = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                if (parcelableArrayList != null && parcelableArrayList.size() > 2 && (iJ = J((geoFenceF = f(bundle, true)))) == 0) {
                    arrayList.add(geoFenceF);
                }
                str = string;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
            bundle2.putInt("errorCode", iJ);
            bundle2.putParcelableArrayList("resultList", arrayList);
            i(1000, bundle2);
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "doAddGeoFencePolygon");
        }
    }

    public final void O() {
        try {
            if (this.s != null) {
                h0();
                this.v.setLocationCacheEnable(true);
                this.v.setNeedAddress(false);
                this.v.setOnceLocation(true);
                this.s.setLocationOption(this.v);
                this.s.startLocation();
            }
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "doStartOnceLocation");
        }
    }

    public final void P(Bundle bundle) {
        E(2, bundle);
    }

    public final void Q(GeoFence geoFence) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("geoFence", geoFence);
        i(1001, bundle);
    }

    public final void R() {
        try {
            if (!this.z && gq5.q(this.t)) {
                float fA = a(this.t, this.h);
                if (fA == Float.MAX_VALUE) {
                    return;
                }
                if (fA < 1000.0f) {
                    D(7);
                    Bundle bundle = new Bundle();
                    bundle.putLong("interval", 2000L);
                    j(8, bundle, 500L);
                    return;
                }
                if (fA < 5000.0f) {
                    h0();
                    D(7);
                    j(7, null, 10000L);
                } else {
                    h0();
                    D(7);
                    j(7, null, (long) (((fA - 4000.0f) / 100.0f) * 1000.0f));
                }
            }
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "doCheckLocationPolicy");
        }
    }

    public final void S(Bundle bundle) {
        E(1, bundle);
    }

    public final void T() {
        try {
            b0();
            this.z = true;
            j(13, null, 0L);
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "pauseGeoFence");
        }
    }

    public final void U(Bundle bundle) {
        E(3, bundle);
    }

    public final void V() {
        try {
            D(7);
            D(8);
            AMapLocationClient aMapLocationClient = this.s;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
            }
            this.n = false;
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "doPauseGeoFence");
        }
    }

    public final void W(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                String string = bundle.getString("fid");
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                boolean z = bundle.getBoolean("ab", true);
                ArrayList arrayList = this.h;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = this.h;
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        GeoFence geoFence = (GeoFence) obj;
                        if (geoFence.getFenceId().equals(string)) {
                            geoFence.setAble(z);
                            break;
                        }
                    }
                }
                if (z) {
                    g0();
                } else if (d0()) {
                    V();
                }
            } catch (Throwable th) {
                xp5.h(th, "GeoFenceManager", "doSetGeoFenceAble");
            }
        }
    }

    public final void X() {
        try {
            b0();
            if (this.z) {
                this.z = false;
                g0();
            }
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "resumeGeoFence");
        }
    }

    public final void Y(Bundle bundle) {
        try {
            if (this.h != null) {
                GeoFence geoFence = (GeoFence) bundle.getParcelable("fc");
                if (this.h.contains(geoFence)) {
                    this.h.remove(geoFence);
                }
                if (this.h.size() <= 0) {
                    K();
                } else {
                    g0();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void Z(Bundle bundle) {
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                int i = bundle.getInt("errorCode");
                ArrayList parcelableArrayList = bundle.getParcelableArrayList("resultList");
                if (parcelableArrayList == null) {
                    parcelableArrayList = new ArrayList();
                }
                String string = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
                if (string == null) {
                    string = "";
                }
                GeoFenceListener geoFenceListener = this.e;
                if (geoFenceListener != null) {
                    geoFenceListener.onGeoFenceCreateFinished((ArrayList) parcelableArrayList.clone(), i, string);
                }
                if (i == 0) {
                    g0();
                }
            } catch (Throwable th) {
                xp5.h(th, "GeoFenceManager", "resultAddGeoFenceFinished");
            }
        }
    }

    public final boolean a0() {
        return this.z;
    }

    public final void b0() {
        if (!this.p) {
            this.p = true;
        }
        if (this.o) {
            return;
        }
        try {
            this.i = Looper.myLooper() == null ? new aj5$d(this, this.b.getMainLooper()) : new aj5$d(this);
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManger", "init 1");
        }
        try {
            aj5$c aj5_c = new aj5$c("fenceActionThread");
            this.m = aj5_c;
            aj5_c.setPriority(5);
            this.m.start();
            this.l = new aj5$b(this, this.m.getLooper());
        } catch (Throwable th2) {
            xp5.h(th2, "GeoFenceManger", "init 2");
        }
        try {
            this.q = new jk5(this.b);
            this.r = new ul5();
            this.v = new AMapLocationClientOption();
            AMapLocationClient aMapLocationClient = new AMapLocationClient(this.b);
            this.s = aMapLocationClient;
            aMapLocationClient.setLocationListener(this.x);
            if (this.a == null) {
                this.a = new dq5();
            }
        } catch (Throwable th3) {
            xp5.h(th3, "GeoFenceManger", "initBase");
        }
        this.o = true;
        try {
            String str = this.d;
            if (str != null && this.c == null) {
                d(str);
            }
        } catch (Throwable th4) {
            xp5.h(th4, "GeoFenceManger", "init 4");
        }
        if (A) {
            return;
        }
        A = true;
        dq5.n(this.b, "O020", null);
    }

    public final int c(List list) {
        try {
            if (this.h == null) {
                this.h = new ArrayList();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                J((GeoFence) it.next());
            }
            return 0;
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "addGeoFenceList");
            p("添加围栏失败", 8, th.getMessage(), new String[0]);
            return 8;
        }
    }

    public final void c0(Bundle bundle) {
        try {
            if (this.s != null) {
                long j = 2000;
                if (bundle != null && !bundle.isEmpty()) {
                    j = bundle.getLong("interval", 2000L);
                }
                this.v.setOnceLocation(false);
                this.v.setInterval(j);
                this.v.setLocationCacheEnable(true);
                this.v.setNeedAddress(false);
                this.s.setLocationOption(this.v);
                if (this.n) {
                    return;
                }
                this.s.stopLocation();
                this.s.startLocation();
                this.n = true;
            }
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "doStartContinueLocation");
        }
    }

    public final PendingIntent d(String str) {
        synchronized (this.f) {
            try {
                Intent intent = new Intent(str);
                intent.setPackage(tq5.g(this.b));
                int i = 0;
                this.c = (Build$VERSION.SDK_INT < 31 || this.b.getApplicationInfo().targetSdkVersion < 31) ? PendingIntent.getBroadcast(this.b, 0, intent, 0) : PendingIntent.getBroadcast(this.b, 0, intent, 33554432);
                this.d = str;
                ArrayList arrayList = this.h;
                if (arrayList != null && !arrayList.isEmpty()) {
                    ArrayList arrayList2 = this.h;
                    int size = arrayList2.size();
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        GeoFence geoFence = (GeoFence) obj;
                        geoFence.setPendingIntent(this.c);
                        geoFence.setPendingIntentAction(this.d);
                    }
                }
            } catch (Throwable th) {
                xp5.h(th, "GeoFenceManager", "createPendingIntent");
            }
        }
        return this.c;
    }

    public final boolean d0() {
        ArrayList arrayList = this.h;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                if (((GeoFence) obj).isAble()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void e0() {
        try {
            synchronized (this.k) {
                try {
                    aj5$d aj5_d = this.i;
                    if (aj5_d != null) {
                        aj5_d.removeCallbacksAndMessages(null);
                    }
                    this.i = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            xp5.h(th2, "GeoFenceManager", "destroyResultHandler");
        }
    }

    public final GeoFence f(Bundle bundle, boolean z) {
        GeoFence geoFence = new GeoFence();
        ArrayList arrayList = new ArrayList();
        DPoint dPoint = new DPoint();
        if (z) {
            geoFence.setType(1);
            arrayList = bundle.getParcelableArrayList("pointList");
            if (arrayList != null) {
                dPoint = B(arrayList);
            }
            geoFence.setMaxDis2Center(A(dPoint, arrayList));
            geoFence.setMinDis2Center(b(dPoint, arrayList));
        } else {
            geoFence.setType(0);
            dPoint = (DPoint) bundle.getParcelable("centerPoint");
            if (dPoint != null) {
                arrayList.add(dPoint);
            }
            float f = bundle.getFloat("fenceRadius", 1000.0f);
            float f2 = f > 0.0f ? f : 1000.0f;
            geoFence.setRadius(f2);
            geoFence.setMinDis2Center(f2);
            geoFence.setMaxDis2Center(f2);
        }
        geoFence.setActivatesAction(this.g);
        geoFence.setCustomId(bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID));
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(arrayList);
        geoFence.setPointList(arrayList2);
        geoFence.setCenter(dPoint);
        geoFence.setPendingIntentAction(this.d);
        geoFence.setExpiration(-1L);
        geoFence.setPendingIntent(this.c);
        StringBuilder sb = new StringBuilder();
        sb.append(ul5.c());
        geoFence.setFenceId(sb.toString());
        dq5 dq5Var = this.a;
        if (dq5Var != null) {
            dq5Var.d(this.b, 2);
        }
        return geoFence;
    }

    public final void f0() {
        try {
            synchronized (this.j) {
                try {
                    aj5$b aj5_b = this.l;
                    if (aj5_b != null) {
                        aj5_b.removeCallbacksAndMessages(null);
                    }
                    this.l = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            xp5.h(th2, "GeoFenceManager", "destroyActionHandler");
        }
    }

    public final void g() {
        try {
            this.p = false;
            j(10, null, 0L);
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "removeGeoFence");
        }
    }

    public final void g0() {
        int i;
        if (this.z || this.l == null) {
            return;
        }
        if (i0()) {
            j(6, null, 0L);
            i = 5;
        } else {
            i = 7;
            D(7);
        }
        j(i, null, 0L);
    }

    public final void h(int i) {
        try {
            b0();
            if (i > 7 || i <= 0) {
                i = 1;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("activatesAction", i);
            j(9, bundle, 0L);
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "setActivateAction");
        }
    }

    public final void h0() {
        try {
            if (this.n) {
                D(8);
            }
            AMapLocationClient aMapLocationClient = this.s;
            if (aMapLocationClient != null) {
                aMapLocationClient.stopLocation();
            }
            this.n = false;
        } catch (Throwable unused) {
        }
    }

    public final void i(int i, Bundle bundle) {
        try {
            synchronized (this.k) {
                try {
                    aj5$d aj5_d = this.i;
                    if (aj5_d != null) {
                        Message messageObtainMessage = aj5_d.obtainMessage();
                        messageObtainMessage.what = i;
                        messageObtainMessage.setData(bundle);
                        this.i.sendMessage(messageObtainMessage);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            xp5.h(th2, "GeoFenceManager", "sendResultHandlerMessage");
        }
    }

    public final boolean i0() {
        return this.t != null && gq5.q(this.t) && gq5.B() - this.u < 10000;
    }

    public final void j(int i, Bundle bundle, long j) {
        try {
            synchronized (this.j) {
                try {
                    aj5$b aj5_b = this.l;
                    if (aj5_b != null) {
                        Message messageObtainMessage = aj5_b.obtainMessage();
                        messageObtainMessage.what = i;
                        messageObtainMessage.setData(bundle);
                        this.l.sendMessageDelayed(messageObtainMessage, j);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            xp5.h(th2, "GeoFenceManager", "sendActionHandlerMessage");
        }
    }

    public final void k(Bundle bundle) {
        int i = 1;
        if (bundle != null) {
            try {
                i = bundle.getInt("activatesAction", 1);
            } catch (Throwable th) {
                xp5.h(th, "GeoFenceManager", "doSetActivatesAction");
                return;
            }
        }
        if (this.g != i) {
            ArrayList arrayList = this.h;
            if (arrayList != null && !arrayList.isEmpty()) {
                ArrayList arrayList2 = this.h;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    GeoFence geoFence = (GeoFence) obj;
                    geoFence.setStatus(0);
                    geoFence.setEnterTime(-1L);
                }
            }
            g0();
        }
        this.g = i;
    }

    public final void l(GeoFenceListener geoFenceListener) {
        try {
            this.e = geoFenceListener;
        } catch (Throwable unused) {
        }
    }

    public final void m(AMapLocation aMapLocation) {
        ArrayList arrayList;
        try {
            if (this.z || (arrayList = this.h) == null || arrayList.isEmpty() || aMapLocation == null || aMapLocation.getErrorCode() != 0) {
                return;
            }
            ArrayList arrayList2 = this.h;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                GeoFence geoFence = (GeoFence) obj;
                if (geoFence.isAble() && H(aMapLocation, geoFence) && x(geoFence, this.g)) {
                    geoFence.setCurrentLocation(aMapLocation);
                    Q(geoFence);
                }
            }
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "doCheckFence");
        }
    }

    public final void n(AMapLocationClientOption aMapLocationClientOption) {
        try {
            this.v = aMapLocationClientOption.clone();
        } catch (Throwable unused) {
        }
    }

    public final void o(DPoint dPoint, float f, String str) {
        try {
            b0();
            Bundle bundle = new Bundle();
            bundle.putParcelable("centerPoint", dPoint);
            bundle.putFloat("fenceRadius", f);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
            j(0, bundle, 0L);
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "addRoundGeoFence");
        }
    }

    public final void q(String str, String str2) {
        try {
            b0();
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str2);
            j(4, bundle, 0L);
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "addDistricetGeoFence");
        }
    }

    public final void r(String str, String str2, DPoint dPoint, float f, int i, String str3) {
        try {
            b0();
            if (f <= 0.0f || f > 50000.0f) {
                f = 3000.0f;
            }
            if (i <= 0) {
                i = 10;
            }
            if (i > 25) {
                i = 25;
            }
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString("poiType", str2);
            bundle.putParcelable("centerPoint", dPoint);
            bundle.putFloat("aroundRadius", f);
            bundle.putInt("searchSize", i);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str3);
            j(3, bundle, 0L);
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "addNearbyGeoFence");
        }
    }

    public final void s(String str, String str2, String str3, int i, String str4) {
        try {
            b0();
            if (i <= 0) {
                i = 10;
            }
            if (i > 25) {
                i = 25;
            }
            Bundle bundle = new Bundle();
            bundle.putString("keyWords", str);
            bundle.putString("poiType", str2);
            bundle.putString("city", str3);
            bundle.putInt("searchSize", i);
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str4);
            j(2, bundle, 0L);
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "addKeywordGeoFence");
        }
    }

    public final void t(String str, boolean z) {
        try {
            b0();
            Bundle bundle = new Bundle();
            bundle.putString("fid", str);
            bundle.putBoolean("ab", z);
            j(12, bundle, 0L);
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "setGeoFenceAble");
        }
    }

    public final void u(List list, String str) {
        try {
            b0();
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("pointList", new ArrayList<>(list));
            bundle.putString(GeoFence.BUNDLE_KEY_CUSTOMID, str);
            j(1, bundle, 0L);
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "addPolygonGeoFence");
        }
    }

    public final boolean w(GeoFence geoFence) {
        try {
            ArrayList arrayList = this.h;
            if (arrayList != null && !arrayList.isEmpty()) {
                if (!this.h.contains(geoFence)) {
                    return false;
                }
                if (this.h.size() == 1) {
                    this.p = false;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable("fc", geoFence);
                j(11, bundle, 0L);
                return true;
            }
            this.p = false;
            j(10, null, 0L);
            return true;
        } catch (Throwable th) {
            xp5.h(th, "GeoFenceManager", "removeGeoFence(GeoFence)");
            return false;
        }
    }
}
