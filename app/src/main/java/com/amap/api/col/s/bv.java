package com.amap.api.col.s;

import android.app.ActivityManager;
import android.app.ActivityManager$MemoryInfo;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences$Editor;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Build$VERSION;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.os.storage.StorageManager;
import android.provider.Settings$Secure;
import android.provider.Settings$System;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Xml;
import android.view.WindowManager;
import com.bluetrum.devicemanager.cmd.Command;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bv {
    private static String A = "";
    private static String B = "";
    private static boolean C = false;
    private static boolean D = false;
    private static String E = "";
    private static boolean F = false;
    private static boolean G = false;
    private static long H = 0;
    private static int I = 0;
    private static String J = null;
    private static String K = "";
    private static boolean L = true;
    private static boolean M = false;
    private static String N = "";
    private static boolean O = false;
    private static int P = -1;
    private static boolean Q = false;
    private static int R = -1;
    private static boolean S = false;
    private static volatile bv$b T = null;
    static String a = "";
    static String b = "";
    static volatile boolean c = true;
    public static boolean d = false;
    static String e = "";
    static boolean f = false;
    public static bv$a g = null;
    static int h = -1;
    static String i = "";
    static String j = "";
    private static String k = null;
    private static boolean l = false;
    private static volatile boolean m = false;
    private static String n = "";
    private static boolean o = false;
    private static boolean p = false;
    private static boolean q = false;
    private static String r = "";
    private static String s = "";
    private static boolean t = false;
    private static boolean u = false;
    private static String v = "";
    private static boolean w = false;
    private static String x = "";
    private static boolean y = false;
    private static String z = "";

    private static String A(Context context) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(cd.c("QY29udGVudDovL2NvbS52aXZvLnZtcy5JZFByb3ZpZGVyL0lkZW50aWZpZXJJZC9PQUlE")), null, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    int columnCount = cursorQuery.getColumnCount();
                    for (int i2 = 0; i2 < columnCount; i2++) {
                        if (cd.c("IdmFsdWU").equals(cursorQuery.getColumnName(i2))) {
                            n = cursorQuery.getString(i2);
                            break;
                        }
                    }
                }
                cursorQuery.close();
            }
        } catch (Throwable th) {
            o = true;
            cp.a(th, "oa", "vivo");
        }
        return n;
    }

    private static String B(Context context) {
        String strC = cd.c("IeGlhb21p");
        String str = Build.MANUFACTURER;
        if (!strC.equalsIgnoreCase(str)) {
            String strC2 = cd.c("IeGlhb21p");
            String str2 = Build.BRAND;
            if (!strC2.equalsIgnoreCase(str2) && !cd.c("IUkVETUk=").equalsIgnoreCase(str) && !cd.c("IUkVETUk=").equalsIgnoreCase(str2)) {
                if (cd.c("Idml2bw").equalsIgnoreCase(str) || cd.c("Idml2bw").equalsIgnoreCase(str2)) {
                    return A(context);
                }
                if (cd.c("IaHVhd2Vp").equalsIgnoreCase(str) || cd.c("IaHVhd2Vp").equalsIgnoreCase(str2) || cd.c("ISE9OT1I=").equalsIgnoreCase(str)) {
                    return a(context, 2);
                }
                if (cd.c("Mc2Ftc3VuZw").equalsIgnoreCase(str) || cd.c("Mc2Ftc3VuZw").equalsIgnoreCase(str2)) {
                    return a(context, 4);
                }
                if (cd.c("IT1BQTw").equalsIgnoreCase(str) || cd.c("IT1BQTw").equalsIgnoreCase(str2) || cd.c("MT25lUGx1cw").equalsIgnoreCase(str) || cd.c("MT25lUGx1cw").equalsIgnoreCase(str2) || cd.c("IUkVBTE1F").equalsIgnoreCase(str2)) {
                    return a(context, 5);
                }
                o = true;
                return n;
            }
        }
        return z(context);
    }

    private static String C(Context context) {
        try {
            ArrayList list = Collections.list(NetworkInterface.getNetworkInterfaces());
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = list.get(i2);
                i2++;
                NetworkInterface networkInterface = (NetworkInterface) obj;
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = (Build$VERSION.SDK_INT < 30 || context.getApplicationInfo().targetSdkVersion < 30) ? networkInterface.getHardwareAddress() : null;
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b2 : hardwareAddress) {
                        String upperCase = Integer.toHexString(b2 & Command.INFO_MAX_PACKET_SIZE).toUpperCase();
                        if (upperCase.length() == 1) {
                            sb.append("0");
                        }
                        sb.append(upperCase);
                        sb.append(":");
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    private static String D(Context context) {
        if (!TextUtils.isEmpty(E)) {
            return E;
        }
        try {
            String strB = cv.b(context, "open_common", "a1", "");
            if (TextUtils.isEmpty(strB)) {
                E = "amap" + UUID.randomUUID().toString().replace("_", "").toLowerCase();
                SharedPreferences$Editor sharedPreferences$EditorA = cv.a(context, "open_common");
                cv.a(sharedPreferences$EditorA, "a1", cd.b(E));
                cv.a(sharedPreferences$EditorA);
            } else {
                E = cd.c(strB);
            }
        } catch (Throwable unused) {
        }
        return E;
    }

    private static boolean E(Context context) {
        int simState;
        TelephonyManager telephonyManagerK = K(context);
        return (telephonyManagerK == null || (simState = telephonyManagerK.getSimState()) == 0 || simState == 1) ? false : true;
    }

    private static String F(Context context) throws IllegalAccessException, InvocationTargetException {
        return "";
    }

    private static String G(Context context) {
        if (O) {
            return N;
        }
        P(context);
        if (!c(context, cd.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return N;
        }
        TelephonyManager telephonyManagerK = K(context);
        if (telephonyManagerK == null) {
            return N;
        }
        String simOperatorName = telephonyManagerK.getSimOperatorName();
        N = simOperatorName;
        if (TextUtils.isEmpty(simOperatorName)) {
            N = telephonyManagerK.getNetworkOperatorName();
        }
        O = true;
        return N;
    }

    private static int H(Context context) {
        if (Q) {
            return P;
        }
        P(context);
        if (context == null || !c(context, cd.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF"))) {
            return P;
        }
        ConnectivityManager connectivityManagerI = I(context);
        if (connectivityManagerI == null) {
            return P;
        }
        NetworkInfo activeNetworkInfo = connectivityManagerI.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            Q = true;
            return P;
        }
        int type = activeNetworkInfo.getType();
        P = type;
        Q = true;
        return type;
    }

    private static ConnectivityManager I(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    private static int J(Context context) {
        if (S) {
            return R;
        }
        P(context);
        if (!c(context, cd.c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return R;
        }
        TelephonyManager telephonyManagerK = K(context);
        if (telephonyManagerK == null) {
            return R;
        }
        int networkType = telephonyManagerK.getNetworkType();
        R = networkType;
        S = true;
        return networkType;
    }

    private static TelephonyManager K(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    private static String L(Context context) {
        String strM;
        if (!c) {
            return "";
        }
        try {
            strM = M(context);
        } catch (Throwable unused) {
            strM = null;
        }
        if (TextUtils.isEmpty(strM)) {
            c = false;
            return "";
        }
        try {
            byte[] bytes = cd.c("MAAAAAAAAAAAAAAAAAAAAAA").getBytes("UTF-8");
            return new String(bw.a(cd.c("HYW1hcGFkaXVhbWFwYWRpdWFtYXBhZGl1YW1hcGFkaXU").getBytes("UTF-8"), bw.b(strM), bytes), "UTF-8");
        } catch (Throwable unused2) {
            c = false;
            return "";
        }
    }

    private static String M(Context context) {
        String strN;
        try {
            strN = N(context);
        } catch (Throwable unused) {
            strN = "";
        }
        if (TextUtils.isEmpty(strN)) {
            return context == null ? "" : context.getSharedPreferences(cd.c("SU2hhcmVkUHJlZmVyZW5jZUFkaXU"), 0).getString(bz.a(cd.c("RYW1hcF9kZXZpY2VfYWRpdQ")), "");
        }
        return strN;
    }

    private static String N(Context context) {
        RandomAccessFile randomAccessFile;
        String[] strArrSplit;
        if (!c(context, cd.c("EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfRVhURVJOQUxfU1RPUkFHRQ=="))) {
            return "";
        }
        String strA = bz.a(cd.c("LYW1hcF9kZXZpY2VfYWRpdQ"));
        String strO = O(context);
        if (TextUtils.isEmpty(strO)) {
            return "";
        }
        File file = new File(strO + File.separator + cd.c("KYmFja3Vwcw"), cd.c("MLmFkaXU"));
        if (file.exists() && file.canRead()) {
            if (file.length() == 0) {
                file.delete();
                return "";
            }
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    byte[] bArr = new byte[DataUtil.SIZE_1K];
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int i2 = randomAccessFile.read(bArr);
                            if (i2 == -1) {
                                break;
                            }
                            byteArrayOutputStream2.write(bArr, 0, i2);
                        } catch (Throwable unused) {
                            byteArrayOutputStream = byteArrayOutputStream2;
                            a(byteArrayOutputStream);
                        }
                    }
                    String str = new String(byteArrayOutputStream2.toByteArray(), "UTF-8");
                    if (!TextUtils.isEmpty(str) && str.contains(cd.c("SIw")) && (strArrSplit = str.split(cd.c("SIw"))) != null && strArrSplit.length == 2 && TextUtils.equals(strA, strArrSplit[0])) {
                        String str2 = strArrSplit[1];
                        a(byteArrayOutputStream2);
                        a(randomAccessFile);
                        return str2;
                    }
                    a(byteArrayOutputStream2);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                randomAccessFile = null;
            }
            a(randomAccessFile);
        }
        return "";
    }

    private static String O(Context context) {
        try {
            StorageManager storageManager = (StorageManager) context.getSystemService("storage");
            Class<?> cls = Class.forName(cd.c("SYW5kcm9pZC5vcy5zdG9yYWdlLlN0b3JhZ2VWb2x1bWU"));
            Method method = storageManager.getClass().getMethod(cd.c("MZ2V0Vm9sdW1lTGlzdA"), null);
            Method method2 = cls.getMethod(cd.c("FZ2V0UGF0aA"), null);
            Method method3 = cls.getMethod(cd.c("DaXNSZW1vdmFibGU"), null);
            Object objInvoke = method.invoke(storageManager, null);
            int length = Array.getLength(objInvoke);
            for (int i2 = 0; i2 < length; i2++) {
                Object obj = Array.get(objInvoke, i2);
                String str = (String) method2.invoke(obj, null);
                if (!((Boolean) method3.invoke(obj, null)).booleanValue()) {
                    return str;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static synchronized bv$b P(Context context) {
        try {
            if (T == null) {
                if (context == null) {
                    return null;
                }
                bv$b bv_b = new bv$b();
                T = bv_b;
                bv_b.a(context.getApplicationContext());
            }
            return T;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static String a(Context context, int i2) {
        try {
            Intent intent = new Intent();
            if (i2 == 2) {
                intent.setAction(cd.c("WY29tLnVvZGlzLm9wZW5kZXZpY2UuT1BFTklEU19TRVJWSUNF"));
                intent.setPackage(cd.c("UY29tLmh1YXdlaS5od2lk"));
            } else if (i2 == 4) {
                intent.setClassName(cd.c("WY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2U"), cd.c("QY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuRGV2aWNlSWRTZXJ2aWNl"));
            } else {
                if (i2 != 5) {
                    o = true;
                    return n;
                }
                intent.setClassName(cd.c("YY29tLmhleXRhcC5vcGVuaWQ"), cd.c("SY29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl"));
                intent.setAction(cd.c("EYWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ"));
            }
            bv$c bv_c = new bv$c(context, i2);
            if (context.bindService(intent, bv_c, 1)) {
                int i3 = 0;
                while (i3 < 100 && TextUtils.isEmpty(n)) {
                    i3++;
                    Thread.sleep(15L);
                }
                context.unbindService(bv_c);
            }
            return n;
        } catch (Throwable th) {
            cp.a(th, "oa", String.valueOf(i2));
            o = true;
            return n;
        }
    }

    public static String b() {
        try {
            if (!TextUtils.isEmpty(e)) {
                return e;
            }
            bv$a bv_a = g;
            return bv_a == null ? "" : bv_a.a();
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean c(Context context, String str) {
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    public static int d(Context context) {
        try {
            return J(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static long e() {
        long j2 = H;
        if (j2 != 0) {
            return j2;
        }
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            H = ((statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) + ((statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
        } catch (Throwable unused) {
        }
        return H;
    }

    public static String f() {
        if (!TextUtils.isEmpty(J)) {
            return J;
        }
        String property = System.getProperty("os.arch");
        J = property;
        return property;
    }

    public static String g(Context context) {
        try {
            if (o) {
                return "";
            }
            if (!TextUtils.isEmpty(n)) {
                return n;
            }
            if (p) {
                return n;
            }
            if (Looper.getMainLooper() == Looper.myLooper()) {
                ek.a().b(new bv$2(context));
                return n;
            }
            p = true;
            return B(context);
        } catch (Throwable unused) {
        }
    }

    public static String h(Context context) {
        if (q) {
            String str = a;
            return str == null ? "" : str;
        }
        try {
            String str2 = a;
            if (str2 != null && !"".equals(str2)) {
                return a;
            }
            if (c(context, cd.c("WYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFVFRJTkdT"))) {
                a = Settings$System.getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
            }
            if (!TextUtils.isEmpty(a)) {
                q = true;
                return a;
            }
            try {
                String strX = x(context);
                a = strX;
                if (!TextUtils.isEmpty(strX)) {
                    q = true;
                    return a;
                }
            } catch (Throwable unused) {
            }
            try {
                a = y(context);
                q = true;
            } catch (Throwable unused2) {
            }
            String str3 = a;
            return str3 == null ? "" : str3;
        } catch (Throwable unused3) {
        }
    }

    public static String i(Context context) {
        return "";
    }

    public static String j(Context context) {
        if (!TextUtils.isEmpty(r)) {
            return r;
        }
        if (u) {
            return r;
        }
        try {
            String string = Settings$Secure.getString(context.getContentResolver(), cd.c(new String(cm.a(13))));
            r = string;
            u = true;
            return string == null ? "" : string;
        } catch (Throwable unused) {
            return r;
        }
    }

    public static String k(Context context) {
        if (Build$VERSION.SDK_INT < 30 || context.getApplicationInfo().targetSdkVersion < 30) {
            try {
                String str = v;
                if (str != null && !"".equals(str)) {
                    return v;
                }
                if (w) {
                    return v;
                }
                if (!c(context, cd.c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF"))) {
                    return v;
                }
                WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
                if (wifiManager == null) {
                    return "";
                }
                v = wifiManager.getConnectionInfo().getMacAddress();
                if (cd.c("YMDI6MDA6MDA6MDA6MDA6MDA").equals(v) || cd.c("YMDA6MDA6MDA6MDA6MDA6MDA").equals(v)) {
                    v = C(context);
                }
                w = true;
            } catch (Throwable unused) {
            }
        }
        return v;
    }

    public static String l(Context context) {
        if (y) {
            return x;
        }
        try {
            P(context);
            TelephonyManager telephonyManagerK = K(context);
            if (telephonyManagerK == null) {
                return x;
            }
            String networkOperator = telephonyManagerK.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                x = networkOperator.substring(3);
                y = true;
                return x;
            }
            y = true;
            return x;
        } catch (Throwable unused) {
        }
    }

    public static int m(Context context) {
        try {
            return J(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static int n(Context context) {
        try {
            return H(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String o(Context context) {
        StringBuilder sb;
        try {
            String str = z;
            if (str != null && !"".equals(str)) {
                return z;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null) {
                return "";
            }
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            int i2 = displayMetrics.widthPixels;
            int i3 = displayMetrics.heightPixels;
            if (i3 > i2) {
                sb = new StringBuilder();
                sb.append(i2);
                sb.append("*");
                sb.append(i3);
            } else {
                sb = new StringBuilder();
                sb.append(i3);
                sb.append("*");
                sb.append(i2);
            }
            z = sb.toString();
            return z;
        } catch (Throwable unused) {
        }
    }

    public static String p(Context context) {
        ConnectivityManager connectivityManagerI;
        NetworkInfo activeNetworkInfo;
        try {
            return (!c(context, cd.c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (connectivityManagerI = I(context)) == null || (activeNetworkInfo = connectivityManagerI.getActiveNetworkInfo()) == null) ? "" : activeNetworkInfo.getTypeName();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String q(Context context) {
        try {
            String strR = r(context);
            try {
                if (TextUtils.isEmpty(strR)) {
                    strR = a(context);
                }
                if (TextUtils.isEmpty(strR)) {
                    strR = h(context);
                }
                if (TextUtils.isEmpty(strR)) {
                    strR = g(context);
                }
                if (TextUtils.isEmpty(strR)) {
                    strR = j(context);
                }
                return TextUtils.isEmpty(strR) ? D(context) : strR;
            } catch (Throwable unused) {
                return strR;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static String r(Context context) {
        return "";
    }

    public static String s(Context context) {
        return "";
    }

    public static String t(Context context) {
        try {
            return F(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static int u(Context context) {
        int i2 = I;
        if (i2 != 0) {
            return i2;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return 0;
        }
        ActivityManager$MemoryInfo activityManager$MemoryInfo = new ActivityManager$MemoryInfo();
        activityManager.getMemoryInfo(activityManager$MemoryInfo);
        int i3 = ((int) (activityManager$MemoryInfo.totalMem / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID)) / DataUtil.SIZE_1K;
        I = i3;
        return i3;
    }

    public static String v(Context context) {
        try {
            return G(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static /* synthetic */ String w(Context context) {
        return B(context);
    }

    private static String x(Context context) {
        try {
            String strB = cv.b(context, "Alvin2", "UTDID2", "");
            return TextUtils.isEmpty(strB) ? cv.b(context, "Alvin2", "UTDID", "") : strB;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String y(Context context) {
        FileInputStream fileInputStream = null;
        try {
            if (cd.a(context, "android.permission.READ_EXTERNAL_STORAGE") && "mounted".equals(Environment.getExternalStorageState())) {
                File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/.UTSystemConfig/Global/Alvin2.xml");
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    xmlPullParserNewPullParser.setInput(fileInputStream2, DataUtil.UTF8);
                    boolean z2 = false;
                    for (int eventType = xmlPullParserNewPullParser.getEventType(); 1 != eventType; eventType = xmlPullParserNewPullParser.next()) {
                        if (eventType != 2) {
                            if (eventType == 3) {
                                z2 = false;
                            } else if (eventType == 4 && z2) {
                                String text = xmlPullParserNewPullParser.getText();
                                try {
                                    fileInputStream2.close();
                                } catch (Throwable unused) {
                                }
                                return text;
                            }
                        } else if (xmlPullParserNewPullParser.getAttributeCount() > 0) {
                            int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                            for (int i2 = 0; i2 < attributeCount; i2++) {
                                String attributeValue = xmlPullParserNewPullParser.getAttributeValue(i2);
                                if ("UTDID2".equals(attributeValue) || "UTDID".equals(attributeValue)) {
                                    z2 = true;
                                }
                            }
                        }
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable unused2) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream == null) {
                        return "";
                    }
                }
            }
            if (fileInputStream == null) {
                return "";
            }
        } catch (Throwable unused3) {
        }
        try {
            fileInputStream.close();
            return "";
        } catch (Throwable unused4) {
            return "";
        }
    }

    private static String z(Context context) {
        try {
            Class<?> cls = Class.forName(cd.c("WY29tLmFuZHJvaWQuaWQuaW1wbC5JZFByb3ZpZGVySW1wbA"));
            Object objInvoke = cls.getMethod(cd.c("MZ2V0T0FJRA"), Context.class).invoke(cls.newInstance(), context);
            if (objInvoke != null) {
                String str = (String) objInvoke;
                n = str;
                return str;
            }
        } catch (Throwable th) {
            cp.a(th, "oa", "xm");
            o = true;
        }
        return n;
    }

    public static String[] d() {
        return new String[]{"", ""};
    }

    public static String c(Context context) {
        return "";
    }

    public static bv$a c() {
        return g;
    }

    public static String f(Context context) {
        try {
            return F(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static /* synthetic */ boolean b(Context context, String str) {
        return c(context, str);
    }

    public static String b(Context context) {
        try {
            return G(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static void g() {
        P = -1;
        Q = false;
        R = -1;
        S = false;
        N = "";
        O = false;
        x = "";
        y = false;
    }

    public static int e(Context context) {
        try {
            return H(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static /* synthetic */ boolean h() {
        p = true;
        return true;
    }

    public static String a() {
        return k;
    }

    public static void a(bv$a bv_a) {
        if (g == null) {
            g = bv_a;
        }
    }

    public static String a(Context context) {
        try {
            if (!TextUtils.isEmpty(b)) {
                return b;
            }
            if (context == null) {
                return "";
            }
            String strL = L(context);
            b = strL;
            if (!TextUtils.isEmpty(strL)) {
                return b;
            }
            if (c() == null || m) {
                return "";
            }
            m = true;
            ek.a().b(new bv$1(context));
            return "";
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ String a(String str) {
        n = str;
        return str;
    }

    public static String a(Context context, String str) {
        return "";
    }

    private static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }
}
