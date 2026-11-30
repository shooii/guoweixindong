package defpackage;

import android.app.ActivityManager;
import android.app.ActivityManager$MemoryInfo;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences$Editor;
import android.database.Cursor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.StatFs;
import android.provider.Settings$System;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Xml;
import android.view.WindowManager;
import com.huawei.hms.framework.common.BundleUtil;
import com.iflytek.sparkchain.utils.Encrypter;
import com.umeng.analytics.pro.bc;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.security.MessageDigest;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class wq5 {
    public static boolean A = false;
    public static int B = -1;
    public static boolean C = false;
    public static int D = -1;
    public static boolean E = false;
    public static volatile wq5$d F = null;
    public static String a = "";
    public static String b = "";
    public static volatile boolean c = true;
    public static String d = "";
    public static String e = null;
    public static wq5$c f = null;
    public static volatile boolean g = false;
    public static String h = "";
    public static boolean i = false;
    public static boolean j = true;
    public static String k = null;
    public static IBinder l = null;
    public static boolean m = false;
    public static boolean n = false;
    public static String o = "";
    public static String p = "";
    public static boolean q = false;
    public static String r = "";
    public static String s = "";
    public static String t = "";
    public static String u = "";
    public static long v = 0;
    public static int w = 0;
    public static String x = null;
    public static String y = "";
    public static String z = "";

    public static String A() {
        return "";
    }

    public static String B(Context context) {
        try {
            if (!j || i) {
                return "";
            }
            if (TextUtils.isEmpty(h) && !m) {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    jm5.f().d(new wq5$b(context));
                    return h;
                }
                m = true;
                return i0(context);
            }
            return h;
        } catch (Throwable unused) {
        }
    }

    public static String C() {
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.String] */
    public static String D(Context context) {
        if (n) {
            String str = a;
            return str == null ? "" : str;
        }
        try {
            String str2 = a;
            if (str2 == null || "".equals(str2)) {
                if (v(context, fr5.t("WYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFVFRJTkdT"))) {
                    a = Settings$System.getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
                }
                if (!TextUtils.isEmpty(a)) {
                    n = true;
                }
                try {
                    String strD0 = d0(context);
                    a = strD0;
                    if (!TextUtils.isEmpty(strD0)) {
                        n = true;
                        return a;
                    }
                } catch (Throwable unused) {
                }
                try {
                    a = e0(context);
                    n = true;
                } catch (Throwable unused2) {
                }
                String str3 = a;
                return str3 == null ? "" : str3;
            }
            context = a;
            return context;
        } catch (Throwable unused3) {
        }
    }

    public static String E() {
        return "";
    }

    public static String F(Context context) {
        try {
            TelephonyManager telephonyManagerF = f(context);
            if (telephonyManagerF == null) {
                return "";
            }
            String networkOperator = telephonyManagerF.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                return networkOperator.substring(0, 3);
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static String G() {
        return o;
    }

    public static String H(Context context) {
        if (q) {
            return p;
        }
        try {
            k(context);
            TelephonyManager telephonyManagerF = f(context);
            if (telephonyManagerF != null) {
                String networkOperator = telephonyManagerF.getNetworkOperator();
                if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                    p = networkOperator.substring(3);
                    q = true;
                    return p;
                }
                q = true;
            }
            return p;
        } catch (Throwable unused) {
        }
    }

    public static int I(Context context) {
        try {
            return e(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String[] J() {
        return new String[]{"", ""};
    }

    public static int K(Context context) {
        try {
            return c(context);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String L() {
        return t;
    }

    public static NetworkInfo M(Context context) {
        ConnectivityManager connectivityManagerD;
        if (v(context, fr5.t("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && (connectivityManagerD = d(context)) != null) {
            return connectivityManagerD.getActiveNetworkInfo();
        }
        return null;
    }

    public static String N() {
        return s;
    }

    public static void O() {
        try {
            wj5.a();
        } catch (Throwable unused) {
        }
    }

    public static String P() {
        return "";
    }

    public static String Q(Context context) {
        StringBuilder sb;
        try {
            String str = r;
            if (str != null && !"".equals(str)) {
                return r;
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
            r = sb.toString();
            return r;
        } catch (Throwable unused) {
        }
    }

    public static String R() {
        return "";
    }

    public static String S(Context context) {
        try {
            if (!v(context, fr5.t("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
                return y;
            }
            TelephonyManager telephonyManagerF = f(context);
            return telephonyManagerF == null ? "" : telephonyManagerF.getNetworkOperatorName();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static long T() {
        long j2 = v;
        if (j2 != 0) {
            return j2;
        }
        try {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
            v = ((statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 1048576) + ((statFs2.getBlockCountLong() * statFs2.getBlockSizeLong()) / 1048576);
        } catch (Throwable unused) {
        }
        return v;
    }

    public static String U(Context context) {
        ConnectivityManager connectivityManagerD;
        NetworkInfo activeNetworkInfo;
        try {
            return (!v(context, fr5.t("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (connectivityManagerD = d(context)) == null || (activeNetworkInfo = connectivityManagerD.getActiveNetworkInfo()) == null) ? "" : activeNetworkInfo.getTypeName();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String V() {
        if (!TextUtils.isEmpty(x)) {
            return x;
        }
        String property = System.getProperty("os.arch");
        x = property;
        return property;
    }

    public static String W(Context context) {
        try {
            String strN = N();
            try {
                if (TextUtils.isEmpty(strN)) {
                    strN = n(context);
                }
                if (TextUtils.isEmpty(strN)) {
                    strN = D(context);
                }
                if (TextUtils.isEmpty(strN)) {
                    strN = B(context);
                }
                if (TextUtils.isEmpty(strN)) {
                    strN = E();
                }
                return TextUtils.isEmpty(strN) ? a(context) : strN;
            } catch (Throwable unused) {
                return strN;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static String X(Context context) {
        return N() + "#" + n(context) + "#" + W(context);
    }

    public static void Y() {
        B = -1;
        C = false;
        D = -1;
        E = false;
        z = "";
        A = false;
        p = "";
        q = false;
    }

    public static int Z(Context context) {
        int i2 = w;
        if (i2 != 0) {
            return i2;
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return 0;
        }
        ActivityManager$MemoryInfo activityManager$MemoryInfo = new ActivityManager$MemoryInfo();
        activityManager.getMemoryInfo(activityManager$MemoryInfo);
        int i3 = ((int) (activityManager$MemoryInfo.totalMem / 1024)) / Encrypter.BUFFER_SIZE;
        w = i3;
        return i3;
    }

    public static String a(Context context) {
        if (!TextUtils.isEmpty(u)) {
            return u;
        }
        try {
            String strO = gk5.o(context, "open_common", "a1", "");
            if (TextUtils.isEmpty(strO)) {
                u = "amap" + UUID.randomUUID().toString().replace(BundleUtil.UNDERLINE_TAG, "").toLowerCase();
                SharedPreferences$Editor sharedPreferences$EditorC = gk5.c(context, "open_common");
                gk5.j(sharedPreferences$EditorC, "a1", fr5.o(u));
                gk5.f(sharedPreferences$EditorC);
            } else {
                u = fr5.t(strO);
            }
            return u;
        } catch (Throwable unused) {
            return u;
        }
    }

    public static /* synthetic */ boolean a0() {
        m = true;
        return true;
    }

    public static String b(Context context) {
        if (A) {
            return z;
        }
        k(context);
        TelephonyManager telephonyManagerF = f(context);
        if (telephonyManagerF == null) {
            return z;
        }
        String simOperatorName = telephonyManagerF.getSimOperatorName();
        z = simOperatorName;
        if (TextUtils.isEmpty(simOperatorName)) {
            z = telephonyManagerF.getNetworkOperatorName();
        }
        A = true;
        return z;
    }

    public static String b0(Context context) {
        try {
            return b(context);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static int c(Context context) {
        if (C) {
            return B;
        }
        k(context);
        if (context == null || !v(context, fr5.t("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF"))) {
            return B;
        }
        ConnectivityManager connectivityManagerD = d(context);
        if (connectivityManagerD == null) {
            return B;
        }
        NetworkInfo activeNetworkInfo = connectivityManagerD.getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            C = true;
            return B;
        }
        int type = activeNetworkInfo.getType();
        B = type;
        C = true;
        return type;
    }

    public static /* synthetic */ String c0(Context context) {
        return i0(context);
    }

    public static ConnectivityManager d(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    public static String d0(Context context) {
        try {
            String strO = gk5.o(context, "Alvin2", "UTDID2", "");
            return TextUtils.isEmpty(strO) ? gk5.o(context, "Alvin2", "UTDID", "") : strO;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static int e(Context context) {
        if (E) {
            return D;
        }
        k(context);
        if (!v(context, fr5.t("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF"))) {
            return D;
        }
        ConnectivityManager connectivityManagerD = d(context);
        if (connectivityManagerD == null) {
            return D;
        }
        NetworkInfo activeNetworkInfo = connectivityManagerD.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
            D = activeNetworkInfo.getSubtype();
            E = true;
        }
        return D;
    }

    public static String e0(Context context) {
        FileInputStream fileInputStream;
        try {
            File file = new File(context.getExternalCacheDir().getAbsolutePath() + "/.UTSystemConfig/Global/Alvin2.xml");
            XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
            fileInputStream = new FileInputStream(file);
            try {
                xmlPullParserNewPullParser.setInput(fileInputStream, "utf-8");
                boolean z2 = false;
                for (int eventType = xmlPullParserNewPullParser.getEventType(); 1 != eventType; eventType = xmlPullParserNewPullParser.next()) {
                    if (eventType != 2) {
                        if (eventType == 3) {
                            z2 = false;
                        } else if (eventType == 4 && z2) {
                            String text = xmlPullParserNewPullParser.getText();
                            try {
                                fileInputStream.close();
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
            } catch (Throwable unused2) {
                if (fileInputStream == null) {
                    return "";
                }
            }
        } catch (Throwable unused3) {
            fileInputStream = null;
        }
        try {
            fileInputStream.close();
            return "";
        } catch (Throwable unused4) {
            return "";
        }
    }

    public static TelephonyManager f(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    public static String f0(Context context) {
        try {
            if (!TextUtils.isEmpty(k)) {
                return k;
            }
            byte[] bArrDigest = MessageDigest.getInstance(fr5.t("IU0hBMQ")).digest(context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                stringBuffer.append(Integer.toHexString((b2 & 255) | bc.e).substring(1, 3));
            }
            String string = stringBuffer.toString();
            if (!TextUtils.isEmpty(string)) {
                k = string;
            }
            return string;
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String g(Context context) {
        String strH;
        if (!c) {
            return "";
        }
        try {
            strH = h(context);
        } catch (Throwable unused) {
            strH = null;
        }
        if (TextUtils.isEmpty(strH)) {
            c = false;
            return "";
        }
        try {
            byte[] bytes = fr5.t("MAAAAAAAAAAAAAAAAAAAAAA").getBytes("UTF-8");
            return new String(xq5.e(fr5.t("HYW1hcGFkaXVhbWFwYWRpdWFtYXBhZGl1YW1hcGFkaXU").getBytes("UTF-8"), xq5.g(strH), bytes), "UTF-8");
        } catch (Throwable unused2) {
            c = false;
            return "";
        }
    }

    public static String g0(Context context) {
        try {
            Class<?> cls = Class.forName(fr5.t("WY29tLmFuZHJvaWQuaWQuaW1wbC5JZFByb3ZpZGVySW1wbA"));
            Object objInvoke = cls.getMethod(fr5.t("MZ2V0T0FJRA"), Context.class).invoke(cls.newInstance(), context);
            if (objInvoke != null) {
                String str = (String) objInvoke;
                h = str;
                return str;
            }
        } catch (Throwable th) {
            xj5.c(th, "oa", "xm");
            i = true;
        }
        return h;
    }

    public static String h(Context context) {
        String strI;
        try {
            strI = i(context);
        } catch (Throwable unused) {
            strI = "";
        }
        if (TextUtils.isEmpty(strI)) {
            return context == null ? "" : context.getSharedPreferences(fr5.t("SU2hhcmVkUHJlZmVyZW5jZUFkaXU"), 0).getString(ar5.a(fr5.t("RYW1hcF9kZXZpY2VfYWRpdQ")), "");
        }
        return strI;
    }

    public static String h0(Context context) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(Uri.parse(fr5.t("QY29udGVudDovL2NvbS52aXZvLnZtcy5JZFByb3ZpZGVyL0lkZW50aWZpZXJJZC9PQUlE")), null, null, null, null);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    int columnCount = cursorQuery.getColumnCount();
                    for (int i2 = 0; i2 < columnCount; i2++) {
                        if (fr5.t("IdmFsdWU").equals(cursorQuery.getColumnName(i2))) {
                            h = cursorQuery.getString(i2);
                            break;
                        }
                    }
                }
                cursorQuery.close();
            }
        } catch (Throwable th) {
            i = true;
            xj5.c(th, "oa", "vivo");
        }
        return h;
    }

    public static String i(Context context) {
        RandomAccessFile randomAccessFile;
        String[] strArrSplit;
        String strA = ar5.a(fr5.t("LYW1hcF9kZXZpY2VfYWRpdQ"));
        String strJ = j(context);
        if (TextUtils.isEmpty(strJ)) {
            return "";
        }
        File file = new File(strJ + File.separator + fr5.t("KYmFja3Vwcw"), fr5.t("MLmFkaXU"));
        if (file.exists() && file.canRead()) {
            if (file.length() == 0) {
                file.delete();
                return "";
            }
            ByteArrayOutputStream byteArrayOutputStream = null;
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    byte[] bArr = new byte[Encrypter.BUFFER_SIZE];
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
                            p(byteArrayOutputStream);
                        }
                    }
                    String str = new String(byteArrayOutputStream2.toByteArray(), "UTF-8");
                    if (!TextUtils.isEmpty(str) && str.contains(fr5.t("SIw")) && (strArrSplit = str.split(fr5.t("SIw"))) != null && strArrSplit.length == 2 && TextUtils.equals(strA, strArrSplit[0])) {
                        String str2 = strArrSplit[1];
                        p(byteArrayOutputStream2);
                        p(randomAccessFile);
                        return str2;
                    }
                    p(byteArrayOutputStream2);
                } catch (Throwable unused2) {
                }
            } catch (Throwable unused3) {
                randomAccessFile = null;
            }
            p(randomAccessFile);
        }
        return "";
    }

    public static String i0(Context context) {
        String strT = fr5.t("IeGlhb21p");
        String str = Build.MANUFACTURER;
        if (!strT.equalsIgnoreCase(str)) {
            String strT2 = fr5.t("IeGlhb21p");
            String str2 = Build.BRAND;
            if (!strT2.equalsIgnoreCase(str2) && !fr5.t("IUkVETUk=").equalsIgnoreCase(str) && !fr5.t("IUkVETUk=").equalsIgnoreCase(str2)) {
                if (fr5.t("Idml2bw").equalsIgnoreCase(str) || fr5.t("Idml2bw").equalsIgnoreCase(str2)) {
                    return h0(context);
                }
                if (fr5.t("IaHVhd2Vp").equalsIgnoreCase(str) || fr5.t("IaHVhd2Vp").equalsIgnoreCase(str2) || fr5.t("ISE9OT1I=").equalsIgnoreCase(str)) {
                    return o(context, 2);
                }
                if (fr5.t("Mc2Ftc3VuZw").equalsIgnoreCase(str) || fr5.t("Mc2Ftc3VuZw").equalsIgnoreCase(str2)) {
                    return o(context, 4);
                }
                if (fr5.t("IT1BQTw").equalsIgnoreCase(str) || fr5.t("IT1BQTw").equalsIgnoreCase(str2) || fr5.t("MT25lUGx1cw").equalsIgnoreCase(str) || fr5.t("MT25lUGx1cw").equalsIgnoreCase(str2) || fr5.t("IUkVBTE1F").equalsIgnoreCase(str2)) {
                    return o(context, 5);
                }
                i = true;
                return h;
            }
        }
        return g0(context);
    }

    public static String j(Context context) {
        try {
            File externalCacheDir = context.getExternalCacheDir();
            if (externalCacheDir == null) {
                externalCacheDir = context.getCacheDir();
            }
            if (externalCacheDir != null) {
                return externalCacheDir.getAbsolutePath();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static synchronized wq5$d k(Context context) {
        try {
            if (F == null) {
                if (context == null) {
                    return null;
                }
                wq5$d wq5_d = new wq5$d();
                F = wq5_d;
                wq5_d.a(context.getApplicationContext());
            }
            return F;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ IBinder l(IBinder iBinder) {
        l = iBinder;
        return iBinder;
    }

    public static String m() {
        return e;
    }

    public static String n(Context context) {
        try {
            if (TextUtils.isEmpty(b)) {
                if (context == null) {
                    return "";
                }
                String strG = g(context);
                b = strG;
                if (TextUtils.isEmpty(strG)) {
                    if (x() == null || g) {
                        return "";
                    }
                    g = true;
                    jm5.f().d(new wq5$a(context));
                    return "";
                }
            }
            return b;
        } catch (Throwable unused) {
        }
    }

    public static String o(Context context, int i2) {
        String str;
        try {
            Intent intent = new Intent();
            if (i2 == 2) {
                intent.setAction(fr5.t("WY29tLnVvZGlzLm9wZW5kZXZpY2UuT1BFTklEU19TRVJWSUNF"));
                intent.setPackage(fr5.t("UY29tLmh1YXdlaS5od2lk"));
            } else if (i2 == 4) {
                intent.setClassName(fr5.t("WY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2U"), fr5.t("QY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuRGV2aWNlSWRTZXJ2aWNl"));
            } else {
                if (i2 != 5) {
                    i = true;
                    return h;
                }
                intent.setClassName(fr5.t("YY29tLmhleXRhcC5vcGVuaWQ"), fr5.t("SY29tLmhleXRhcC5vcGVuaWQuSWRlbnRpZnlTZXJ2aWNl"));
                intent.setAction(fr5.t("EYWN0aW9uLmNvbS5oZXl0YXAub3BlbmlkLk9QRU5fSURfU0VSVklDRQ"));
            }
            wq5$e wq5_e = new wq5$e();
            if (context.bindService(intent, wq5_e, 1)) {
                int i3 = 0;
                while (i3 < 100 && TextUtils.isEmpty(h)) {
                    i3++;
                    if (l != null) {
                        Parcel parcelObtain = Parcel.obtain();
                        Parcel parcelObtain2 = Parcel.obtain();
                        if (i2 != 2) {
                            if (i2 == 4) {
                                str = "UY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuSURldmljZUlkU2VydmljZQ";
                            } else if (i2 == 5) {
                                try {
                                    parcelObtain.writeInterfaceToken(fr5.t("KY29tLmhleXRhcC5vcGVuaWQuSU9wZW5JRA"));
                                    parcelObtain.writeString(context.getPackageName());
                                    parcelObtain.writeString(f0(context));
                                    parcelObtain.writeString(fr5.t("IT1VJRA"));
                                    l.transact(1, parcelObtain, parcelObtain2, 0);
                                    parcelObtain2.readException();
                                    h = parcelObtain2.readString();
                                } catch (Throwable th) {
                                    try {
                                        xj5.c(th, "oac", String.valueOf(i2));
                                    } catch (Throwable th2) {
                                        parcelObtain2.recycle();
                                        parcelObtain.recycle();
                                        throw th2;
                                    }
                                }
                            }
                            parcelObtain2.recycle();
                            parcelObtain.recycle();
                        } else {
                            str = "UY29tLnVvZGlzLm9wZW5kZXZpY2UuYWlkbC5PcGVuRGV2aWNlSWRlbnRpZmllclNlcnZpY2U";
                        }
                        parcelObtain.writeInterfaceToken(fr5.t(str));
                        l.transact(1, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        h = parcelObtain2.readString();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                    }
                    Thread.sleep(15L);
                }
                context.unbindService(wq5_e);
                l = null;
            }
            return h;
        } catch (Throwable th3) {
            xj5.c(th3, "oa", String.valueOf(i2));
            i = true;
            return h;
        }
    }

    public static void p(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static void q(String str) {
        e = str;
    }

    public static void r(wq5$c wq5_c) {
        if (f == null) {
            f = wq5_c;
        }
    }

    public static /* synthetic */ boolean s(Context context, String str) {
        return v(context, str);
    }

    public static String t() {
        try {
            if (!TextUtils.isEmpty(d)) {
                return d;
            }
            wq5$c wq5_c = f;
            return wq5_c == null ? "" : wq5_c.a();
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String u(Context context) {
        try {
            return b(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static boolean v(Context context, String str) {
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    public static int w(Context context) {
        try {
            return e(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static wq5$c x() {
        return f;
    }

    public static int y(Context context) {
        try {
            return c(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    public static String z() {
        return "";
    }
}
