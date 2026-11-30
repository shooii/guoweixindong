package com.umeng.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.app.Application$ActivityLifecycleCallbacks;
import android.app.Instrumentation;
import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.MobclickAgent$PageMode;
import com.umeng.analytics.vshelper.PageNameMonitor;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class o {
    private static final long J = 1500;
    private static byte[] N;
    private static byte[] O;
    private static byte[] P;
    private static byte[] Q;
    private static final ComponentCallbacks2 R;
    public static String a;
    private ArrayList<o$b> B;
    private ArrayList<o$c> D;
    private volatile boolean E;
    private volatile String F;
    private volatile long G;
    private volatile boolean H;
    private volatile boolean I;
    private ArrayList<o$d> L;
    private ArrayList<o$d> M;
    boolean b;
    boolean c;
    com.umeng.analytics.vshelper.a f;
    Application$ActivityLifecycleCallbacks g;
    private final Map<String, Long> h;
    private boolean u;
    private int v;
    private int w;
    private static JSONArray i = new JSONArray();
    private static Object j = new Object();
    private static Application k = null;
    private static volatile boolean l = true;
    private static volatile boolean m = false;
    private static volatile String n = "";
    private static volatile long o = 0;
    private static volatile boolean p = true;
    private static volatile String q = "";
    private static volatile long r = 0;
    private static Object s = new Object();
    private static boolean t = false;
    static String d = null;
    static int e = -1;
    private static boolean x = true;
    private static Object y = new Object();
    private static cf z = new com.umeng.analytics.vshelper.b();
    private static Object A = new Object();
    private static Object C = new Object();
    private static Object K = new Object();

    static {
        byte[] bArr = {95, 101, 90, 111, 109, 100, 90, 40, 90, 100, 110, 90, 60, 90, 112, 100, 110, 105, 110, 110};
        N = bArr;
        byte[] bArr2 = {100, 75, 90, 70, 82, 110, 105, 90, 82};
        O = bArr2;
        byte[] bArr3 = {90, 110, 75, 99, 97, 110, 110, 99, 99, 110, 100, 109, 99, 109, 99};
        P = bArr3;
        byte[] bArr4 = {100, 64, 100, 110, 112, 99, 112, 100, 98, 110, 110, 97, 112, 100, 99, 99};
        Q = bArr4;
        byte b = (byte) (bArr[0] + 2);
        bArr[0] = b;
        bArr[1] = (byte) (b + ek.k);
        byte b2 = (byte) (bArr[2] + 10);
        bArr[2] = b2;
        bArr[3] = (byte) (bArr[3] + 3);
        byte b3 = (byte) (bArr[4] + 2);
        bArr[4] = b3;
        bArr[5] = (byte) (b2 + 5);
        byte b4 = (byte) (bArr[6] + 10);
        bArr[6] = b4;
        byte b5 = (byte) (bArr[7] + 6);
        bArr[7] = b5;
        bArr[8] = b;
        bArr[9] = (byte) (b3 + 1);
        byte b6 = (byte) (bArr[10] + 2);
        bArr[10] = b6;
        bArr[11] = b5;
        byte b7 = (byte) (bArr[12] + 5);
        bArr[12] = b7;
        bArr[13] = (byte) (b + 2);
        byte b8 = (byte) (b6 + 4);
        bArr[14] = b8;
        byte b9 = (byte) (bArr[15] + 5);
        bArr[15] = b9;
        byte b10 = (byte) (bArr[16] + 8);
        bArr[16] = b10;
        bArr[17] = b9;
        bArr[18] = b8;
        byte b11 = (byte) (b10 + 3);
        bArr[19] = b11;
        byte b12 = (byte) (bArr2[0] + 9);
        bArr2[0] = b12;
        bArr2[1] = (byte) (bArr2[1] + 7);
        byte b13 = (byte) (b4 + 1);
        bArr2[2] = b13;
        bArr2[3] = (byte) (b13 + 1);
        bArr2[4] = b13;
        byte b14 = (byte) (bArr2[5] + 4);
        bArr2[5] = b14;
        byte b15 = (byte) (b12 + 5);
        bArr2[6] = b15;
        bArr2[7] = (byte) (bArr2[7] + 11);
        bArr2[8] = b15;
        bArr3[0] = (byte) (bArr3[0] + 9);
        bArr3[1] = (byte) (bArr[1] + 7);
        bArr3[2] = bArr[3];
        bArr3[3] = (byte) (bArr[1] + 4);
        bArr3[4] = bArr2[2];
        bArr3[6] = (byte) (bArr3[6] + 6);
        bArr3[7] = b7;
        bArr3[9] = (byte) (bArr3[9] + 6);
        bArr3[10] = (byte) (bArr3[10] + 5);
        bArr3[11] = b10;
        bArr3[12] = b9;
        bArr3[13] = b8;
        bArr3[14] = b11;
        bArr4[0] = (byte) (bArr4[0] + 9);
        bArr4[1] = (byte) (bArr4[1] + 9);
        byte b16 = bArr[1];
        bArr4[2] = b16;
        bArr4[3] = (byte) (bArr[3] + 1);
        bArr4[4] = b8;
        bArr4[5] = b14;
        byte b17 = bArr2[0];
        bArr4[6] = (byte) (b17 + 8);
        bArr4[7] = b17;
        bArr4[8] = (byte) (bArr4[8] + 3);
        bArr4[10] = (byte) (bArr4[10] + 6);
        bArr4[12] = b8;
        bArr4[13] = bArr3[12];
        bArr4[14] = (byte) (bArr3[5] + 1);
        bArr4[15] = b16;
        R = new o$2();
    }

    private o() {
        this.h = new HashMap();
        this.u = false;
        this.b = false;
        this.c = false;
        this.v = 0;
        this.w = 0;
        this.B = new ArrayList<>();
        this.D = new ArrayList<>();
        this.E = false;
        this.F = null;
        this.G = 0L;
        this.H = false;
        this.I = false;
        this.L = new ArrayList<>();
        this.M = new ArrayList<>();
        this.f = PageNameMonitor.getInstance();
        this.g = new o$3(this);
        synchronized (this) {
            try {
                if (k != null) {
                    D();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void A() {
        B();
    }

    private static void B() {
        synchronized (s) {
            try {
                if (!t) {
                    t = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void C() {
        synchronized (s) {
            try {
                if (t) {
                    t = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void D() {
        if (this.u) {
            return;
        }
        this.u = true;
        Application application = k;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(this.g);
        }
    }

    private String a(Intent intent) {
        if (intent == null) {
            return null;
        }
        try {
            ComponentName component = intent.getComponent();
            if (component == null) {
                component = intent.resolveActivity(UMGlobalContext.getAppContext().getPackageManager());
            }
            String packageName = component != null ? component.getPackageName() : "";
            String className = component != null ? component.getClassName() : "";
            Bundle extras = intent.getExtras();
            Uri data = intent.getData();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source_package", packageName);
            jSONObject.put("target_activity", className);
            if (data != null) {
                jSONObject.put("dp_uri", data.toString());
            } else {
                jSONObject.put("dp_uri", JSONObject.NULL);
            }
            JSONObject jSONObject2 = new JSONObject();
            if (extras != null) {
                for (String str : extras.keySet()) {
                    try {
                        Object obj = extras.get(str);
                        if ((obj instanceof String) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Boolean) || (obj instanceof Float) || (obj instanceof Double)) {
                            jSONObject2.put(str, obj);
                        }
                    } catch (Throwable unused) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "[PO] Extract extras error for key: " + str);
                    }
                }
            }
            jSONObject.put("extras", jSONObject2);
            String string = jSONObject.toString();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "[PO] Intent Extras: " + string);
            return Base64.encodeToString(ay.a(string.getBytes(), UMConfigure.sAppkey.getBytes()), 0);
        } catch (Throwable th) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "[PO] Extract intent extras error: " + th.getMessage());
            return null;
        }
    }

    private void b(Activity activity) {
        if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION != MobclickAgent$PageMode.AUTO) {
            if (UMConfigure.AUTO_ACTIVITY_PAGE_COLLECTION == MobclickAgent$PageMode.MANUAL) {
                synchronized (y) {
                    com.umeng.analytics.b.a().h();
                }
                return;
            }
            return;
        }
        if (activity != null) {
            String str = activity.getPackageName() + "." + activity.getLocalClassName();
            this.f.activityResume(str);
            if (!this.b) {
                c(activity);
                synchronized (y) {
                    com.umeng.analytics.b.a().h();
                }
                return;
            }
            this.b = false;
            if (TextUtils.isEmpty(a)) {
                a = str;
            } else {
                if (a.equals(str)) {
                    return;
                }
                c(activity);
                synchronized (y) {
                    com.umeng.analytics.b.a().h();
                }
            }
        }
    }

    public static void c(Context context) {
        String string;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                synchronized (j) {
                    string = i.toString();
                    i = new JSONArray();
                }
                if (string.length() > 0) {
                    jSONObject.put(h$d$a.c, new JSONArray(string));
                    l.a(context).a(x.a().c(), jSONObject, l$a.AUTOPAGE);
                }
            } catch (Throwable unused) {
            }
        }
    }

    private void d(Activity activity) {
        long jLongValue;
        long jCurrentTimeMillis;
        try {
            synchronized (this.h) {
                try {
                    String str = a;
                    if (str == null && activity != null) {
                        str = activity.getPackageName() + "." + activity.getLocalClassName();
                        a = str;
                    }
                    if (TextUtils.isEmpty(str) || !this.h.containsKey(a)) {
                        jLongValue = 0;
                        jCurrentTimeMillis = 0;
                    } else {
                        jLongValue = this.h.get(a).longValue();
                        jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                        this.h.remove(a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            synchronized (j) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(g.v, a);
                    jSONObject.put("duration", jCurrentTimeMillis);
                    jSONObject.put(g.x, jLongValue);
                    jSONObject.put(g.y, 0);
                    i.put(jSONObject);
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public static /* synthetic */ int l(o oVar) {
        int i2 = oVar.v;
        oVar.v = i2 + 1;
        return i2;
    }

    public static /* synthetic */ String m() {
        return q;
    }

    public static /* synthetic */ long n() {
        return r;
    }

    public static /* synthetic */ Object o() {
        return C;
    }

    public static /* synthetic */ boolean p() {
        return t;
    }

    public static /* synthetic */ void q() {
        C();
    }

    public static /* synthetic */ Object r() {
        return K;
    }

    public static /* synthetic */ boolean s() {
        return l;
    }

    public static /* synthetic */ boolean t() {
        return m;
    }

    public static /* synthetic */ long u() {
        return o;
    }

    public static /* synthetic */ Object v() {
        return A;
    }

    public static /* synthetic */ String w() {
        return n;
    }

    public static /* synthetic */ Object x() {
        return y;
    }

    public static /* synthetic */ boolean y() {
        return x;
    }

    public static /* synthetic */ cf z() {
        return z;
    }

    public void e() {
        d((Activity) null);
        d();
    }

    public ArrayList<o$b> f() {
        ArrayList<o$b> arrayList = new ArrayList<>();
        synchronized (A) {
            int i2 = 0;
            while (i2 < this.B.size()) {
                try {
                    o oVar = this;
                    arrayList.add(new o$b(oVar, this.B.get(i2).a(), this.B.get(i2).b(), this.B.get(i2).c()));
                    i2++;
                    this = oVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.B.clear();
        }
        return arrayList;
    }

    public ArrayList<o$c> g() {
        ArrayList<o$c> arrayList = new ArrayList<>();
        synchronized (C) {
            int i2 = 0;
            while (i2 < this.D.size()) {
                try {
                    o oVar = this;
                    arrayList.add(new o$c(oVar, this.D.get(i2).a(), this.D.get(i2).b(), this.D.get(i2).c(), this.D.get(i2).d(), this.D.get(i2).e(), this.D.get(i2).f(), this.D.get(i2).g()));
                    i2++;
                    this = oVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.D.clear();
        }
        return arrayList;
    }

    public boolean h() {
        boolean z2;
        synchronized (C) {
            z2 = !this.D.isEmpty();
        }
        return z2;
    }

    public ArrayList<o$d> i() {
        ArrayList<o$d> arrayList = new ArrayList<>();
        synchronized (K) {
            arrayList.addAll(this.L);
            this.L.clear();
        }
        return arrayList;
    }

    public ArrayList<o$d> j() {
        ArrayList<o$d> arrayList = new ArrayList<>();
        synchronized (K) {
            arrayList.addAll(this.M);
            this.M.clear();
        }
        return arrayList;
    }

    public boolean k() {
        boolean z2;
        synchronized (K) {
            try {
                z2 = (this.L.isEmpty() && this.M.isEmpty()) ? false : true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public static /* synthetic */ ArrayList m(o oVar) {
        return oVar.B;
    }

    public static /* synthetic */ boolean n(o oVar) {
        return oVar.I;
    }

    public static /* synthetic */ ArrayList o(o oVar) {
        return oVar.M;
    }

    public static /* synthetic */ Application l() {
        return k;
    }

    public static /* synthetic */ long e(o oVar) {
        return oVar.G;
    }

    public static /* synthetic */ int h(o oVar) {
        int i2 = oVar.v;
        oVar.v = i2 - 1;
        return i2;
    }

    public static /* synthetic */ int i(o oVar) {
        return oVar.v;
    }

    public static /* synthetic */ int j(o oVar) {
        return oVar.w;
    }

    public static /* synthetic */ int k(o oVar) {
        int i2 = oVar.w;
        oVar.w = i2 + 1;
        return i2;
    }

    public static /* synthetic */ boolean c(o oVar) {
        return oVar.E;
    }

    public static /* synthetic */ boolean c(o oVar, boolean z2) {
        oVar.I = z2;
        return z2;
    }

    public static /* synthetic */ boolean c(boolean z2) {
        x = z2;
        return z2;
    }

    public static boolean c() {
        boolean z2;
        synchronized (s) {
            z2 = t;
        }
        return z2;
    }

    public static /* synthetic */ void c(o oVar, Activity activity) {
        oVar.d(activity);
    }

    private void c(Activity activity) {
        a = activity.getPackageName() + "." + activity.getLocalClassName();
        synchronized (this.h) {
            this.h.put(a, Long.valueOf(System.currentTimeMillis()));
        }
    }

    public static /* synthetic */ ArrayList f(o oVar) {
        return oVar.L;
    }

    public /* synthetic */ o(o$1 o_1) {
        this();
    }

    public static /* synthetic */ String b(String str) {
        n = str;
        return str;
    }

    public static /* synthetic */ ArrayList b(o oVar) {
        return oVar.D;
    }

    public static /* synthetic */ void b(o oVar, Activity activity) {
        oVar.b(activity);
    }

    public static /* synthetic */ int g(o oVar) {
        int i2 = oVar.w;
        oVar.w = i2 - 1;
        return i2;
    }

    public static /* synthetic */ boolean b(o oVar, boolean z2) {
        oVar.H = z2;
        return z2;
    }

    public static void b(boolean z2) {
        p = z2;
    }

    public void b() {
        if (p) {
            try {
                String packageName = DeviceConfig.getPackageName(UMGlobalContext.getAppContext());
                Class<?> cls = Class.forName(new String(N).concat("Thread"));
                Object objInvoke = cls.getMethod(new String(P).concat("Thread"), null).invoke(null, null);
                Field declaredField = cls.getDeclaredField(new String(Q));
                declaredField.setAccessible(true);
                Instrumentation instrumentation = (Instrumentation) declaredField.get(objInvoke);
                if (instrumentation != null) {
                    instrumentation.addMonitor(new o$1(this, packageName));
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "PO: attach success.");
                } else {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "PO: attach failed.");
                }
            } catch (Throwable unused) {
                UMRTLog.e(UMRTLog.RTLOG_TAG, "PO: attach failed.");
            }
        }
    }

    public void d() {
        this.u = false;
        Application application = k;
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this.g);
            k = null;
        }
    }

    public static /* synthetic */ boolean d(o oVar) {
        return oVar.H;
    }

    public void b(Context context) {
        synchronized (y) {
            if (x) {
                x = false;
                Activity globleActivity = DeviceConfig.getGlobleActivity(context);
                if (globleActivity == null) {
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 无前台Activity，直接退出。");
                    return;
                }
                UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: 补救成功，前台Activity名：" + globleActivity.getLocalClassName());
                b(globleActivity);
                return;
            }
            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> init触发onResume: firstResumeCall = false，直接返回。");
        }
    }

    public static /* synthetic */ long b(long j2) {
        o = j2;
        return j2;
    }

    public static /* synthetic */ long a(o oVar, long j2) {
        oVar.G = j2;
        return j2;
    }

    public static /* synthetic */ String a(o oVar) {
        return oVar.F;
    }

    public static /* synthetic */ String a(o oVar, Activity activity) {
        return oVar.a(activity);
    }

    public static /* synthetic */ String a(o oVar, Activity activity, String str) {
        return oVar.a(activity, str);
    }

    public static /* synthetic */ String a(o oVar, Intent intent) {
        return oVar.a(intent);
    }

    public static /* synthetic */ String a(o oVar, String str) {
        oVar.F = str;
        return str;
    }

    public static /* synthetic */ String a(String str) {
        q = str;
        return str;
    }

    public static /* synthetic */ boolean a(o oVar, boolean z2) {
        oVar.E = z2;
        return z2;
    }

    public boolean a() {
        return this.u;
    }

    public static void a(boolean z2) {
        l = z2;
    }

    private String a(Activity activity) {
        try {
            Field declaredField = Class.forName(new String(N)).getDeclaredField(new String(O));
            declaredField.setAccessible(true);
            Object obj = declaredField.get(activity);
            if (obj != null) {
                return obj.toString();
            }
            return null;
        } catch (Throwable unused) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "getPi error.");
            return null;
        }
    }

    public static synchronized o a(Context context) {
        try {
            Application application = k;
            if (application == null && context != null) {
                if (context instanceof Activity) {
                    application = ((Activity) context).getApplication();
                    k = application;
                } else if (context instanceof Application) {
                    application = (Application) context;
                    k = application;
                }
                application.registerComponentCallbacks(R);
            }
            try {
                if (new File(context.getFilesDir().getAbsolutePath() + File.separator + bz.n).exists()) {
                    m = true;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            throw th;
        }
        return o$a.a();
    }

    public static void a(Context context, String str) {
        if (e == 1 && UMUtils.isMainProgress(context)) {
            HashMap map = new HashMap();
            map.put("pairUUID", d);
            map.put("reason", str);
            if (d != null) {
                d = null;
            }
            if (context != null) {
                map.put("pid", Integer.valueOf(Process.myPid()));
                map.put("isMainProcess", Integer.valueOf(UMUtils.isMainProgress(context) ? 1 : 0));
                map.put("Context", context.toString());
                com.umeng.analytics.b.a().a(context, "$$_onUMengEnterBackground", (Map<String, Object>) map);
            }
        }
    }

    private String a(Activity activity, String str) {
        try {
            Intent intent = activity.getIntent();
            if (intent == null) {
                return null;
            }
            Bundle extras = intent.getExtras();
            Uri data = intent.getData();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("source_package", str);
            jSONObject.put("target_activity", activity.getClass().getName());
            if (data != null) {
                jSONObject.put("dp_uri", data.toString());
            } else {
                jSONObject.put("dp_uri", JSONObject.NULL);
            }
            JSONObject jSONObject2 = new JSONObject();
            if (extras != null) {
                for (String str2 : extras.keySet()) {
                    try {
                        Object obj = extras.get(str2);
                        if ((obj instanceof String) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Boolean) || (obj instanceof Float) || (obj instanceof Double)) {
                            jSONObject2.put(str2, obj);
                        }
                    } catch (Throwable unused) {
                        UMRTLog.e(UMRTLog.RTLOG_TAG, "Extract extras error for key: " + str2);
                    }
                }
            }
            jSONObject.put("extras", jSONObject2);
            String string = jSONObject.toString();
            UMRTLog.i(UMRTLog.RTLOG_TAG, "Intent Extras: " + string);
            return Base64.encodeToString(ay.a(string.getBytes(), UMConfigure.sAppkey.getBytes()), 0);
        } catch (Throwable th) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "Extract external intent extras error: " + th.getMessage());
            return null;
        }
    }

    public static /* synthetic */ long a(long j2) {
        r = j2;
        return j2;
    }
}
