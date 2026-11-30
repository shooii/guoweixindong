package defpackage;

import android.app.Application;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.DPoint;
import com.huawei.hms.framework.network.grs.GrsBaseInfo$CountryCodeSource;
import com.tencent.trtc.TRTCCloudDef;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.bv;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class gq5 {
    public static int a;
    public static String[] b;
    public static WifiManager c;
    public static String d;

    public static int A(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 2; i2++) {
            i |= (bArr[i2] & 255) << ((1 - i2) * 8);
        }
        return i;
    }

    public static long B() {
        return SystemClock.elapsedRealtime();
    }

    public static FileInputStream C(File file) throws IOException {
        String str;
        if (!file.exists()) {
            throw new FileNotFoundException("File '" + file + "' does not exist");
        }
        if (file.isDirectory()) {
            str = "' exists but is a directory";
        } else {
            if (file.canRead()) {
                return new FileInputStream(file);
            }
            str = "' cannot be read";
        }
        fq5.a("File '", file, str);
        return null;
    }

    public static String D(Context context) {
        PackageInfo packageInfo;
        if (!TextUtils.isEmpty(xp5.k)) {
            return xp5.k;
        }
        if (context == null) {
            return null;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(tq5.g(context), 64);
        } catch (Throwable th) {
            xp5.h(th, "Utils", "getAppName part");
            packageInfo = null;
        }
        try {
            if (TextUtils.isEmpty(xp5.l)) {
                xp5.l = null;
            }
        } catch (Throwable th2) {
            xp5.h(th2, "Utils", "getAppName");
        }
        StringBuilder sb = new StringBuilder();
        if (packageInfo != null) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            CharSequence charSequenceLoadLabel = applicationInfo != null ? applicationInfo.loadLabel(context.getPackageManager()) : null;
            if (charSequenceLoadLabel != null) {
                sb.append(charSequenceLoadLabel.toString());
            }
            if (!TextUtils.isEmpty(packageInfo.versionName)) {
                sb.append(packageInfo.versionName);
            }
        }
        String strG = tq5.g(context);
        if (!TextUtils.isEmpty(strG)) {
            sb.append(",");
            sb.append(strG);
        }
        if (!TextUtils.isEmpty(xp5.l)) {
            sb.append(",");
            sb.append(xp5.l);
        }
        String string = sb.toString();
        xp5.k = string;
        return string;
    }

    public static ArrayList E(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("#");
            for (int i = 0; i < strArrSplit.length; i++) {
                if (strArrSplit[i].contains(",nb") || strArrSplit[i].contains(",access")) {
                    arrayList.add(strArrSplit[i]);
                }
            }
        }
        return arrayList;
    }

    public static boolean F(Context context, String str) {
        PackageInfo packageInfo;
        try {
            packageInfo = context.getApplicationContext().getPackageManager().getPackageInfo(str, bc.e);
        } catch (Throwable unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    public static boolean G(AMapLocation aMapLocation) {
        double longitude = aMapLocation.getLongitude();
        double latitude = aMapLocation.getLatitude();
        return !(longitude == 0.0d && latitude == 0.0d) && longitude <= 180.0d && latitude <= 90.0d && longitude >= -180.0d && latitude >= -90.0d;
    }

    public static byte[] H(int i, byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            bArr = new byte[4];
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr[i2] = (byte) ((i >> (i2 * 8)) & 255);
        }
        return bArr;
    }

    public static double I(double d2) {
        return ((long) (d2 * 100.0d)) / 100.0d;
    }

    public static double J(String str) {
        return Double.parseDouble(str);
    }

    public static int K() {
        int i = a;
        if (i > 0) {
            return i;
        }
        try {
            try {
                return bq5.g("android.os.Build$VERSION", "SDK_INT");
            } catch (Throwable unused) {
                return 0;
            }
        } catch (Throwable unused2) {
            return Integer.parseInt(bq5.d("android.os.Build$VERSION", "SDK").toString());
        }
    }

    public static NetworkInfo L(Context context) {
        try {
            return wq5.M(context);
        } catch (Throwable th) {
            xp5.h(th, "Utils", "getNetWorkInfo");
            return null;
        }
    }

    public static FileOutputStream M(File file) throws IOException {
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    fq5.a("Directory '", parentFile, "' could not be created");
                    return null;
                }
                file.createNewFile();
            }
        } else {
            if (file.isDirectory()) {
                fq5.a("File '", file, "' exists but is a directory");
                return null;
            }
            if (!file.canWrite()) {
                fq5.a("File '", file, "' cannot be written to");
                return null;
            }
        }
        return new FileOutputStream(file, false);
    }

    public static boolean N(Context context, String str) {
        if (context != null) {
            try {
                if (context.checkSelfPermission(fr5.t(str)) == 0) {
                    return true;
                }
            } catch (Throwable unused) {
                zp5.c();
            }
        }
        return false;
    }

    public static float O(String str) {
        return Float.parseFloat(str);
    }

    public static int P() {
        return new Random().nextInt(65536) - 32768;
    }

    public static boolean Q(Context context) {
        try {
            NetworkInfo networkInfoL = L(context);
            return networkInfoL != null && networkInfoL.isConnectedOrConnecting();
        } catch (Throwable unused) {
        }
    }

    public static boolean R(Context context, String str) {
        return ((Integer) bq5.e(str, "getInt", new Object[]{context.getContentResolver(), ((String) bq5.d(str, "AIRPLANE_MODE_ON")).toString()}, new Class[]{ContentResolver.class, String.class})).intValue() == 1;
    }

    public static int S(String str) {
        return Integer.parseInt(str);
    }

    public static String T() {
        try {
            return xq5.f("S128DF1572465B890OE3F7A13167KLEI".getBytes("UTF-8")).substring(20);
        } catch (Throwable unused) {
            return "";
        }
    }

    public static boolean U(Context context) {
        int iF;
        if (context.getApplicationInfo().targetSdkVersion >= 23) {
            Application application = (Application) context;
            for (String str : so5.N) {
                try {
                    iF = bq5.f(application.getBaseContext(), "checkSelfPermission", str);
                } catch (Throwable unused) {
                    iF = 0;
                }
                if (iF != 0) {
                    return false;
                }
            }
        } else {
            for (String str2 : so5.N) {
                if (context.checkCallingOrSelfPermission(str2) != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int V(String str) {
        return Integer.parseInt(str, 16);
    }

    public static boolean W(Context context) {
        int iF;
        if (context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        try {
            iF = bq5.f(((Application) context).getBaseContext(), "checkSelfPermission", so5.O);
        } catch (Throwable unused) {
            iF = 0;
        }
        return iF == 0;
    }

    public static byte X(String str) {
        return Byte.parseByte(str);
    }

    public static boolean Y(Context context) {
        boolean zIsWifiEnabled;
        if (context == null) {
            return true;
        }
        if (c == null) {
            c = (WifiManager) h(context, "wifi");
        }
        try {
            if (N(context, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) {
                zIsWifiEnabled = c.isWifiEnabled();
            } else {
                xp5.h(new Exception("n_aws"), "OPENSDK_UTS", "iwfal_n_aws");
                zIsWifiEnabled = false;
            }
            try {
                zp5.c();
            } catch (Throwable unused) {
                zp5.e();
            }
        } catch (Throwable unused2) {
            zIsWifiEnabled = false;
        }
        if (zIsWifiEnabled || K() <= 17) {
            return zIsWifiEnabled;
        }
        try {
            return "true".equals(String.valueOf(bq5.c(c, "isScanAlwaysAvailable", new Object[0])));
        } catch (Throwable unused3) {
            return zIsWifiEnabled;
        }
    }

    public static String Z(Context context) {
        NetworkInfo networkInfoL = L(context);
        if (networkInfoL == null || !networkInfoL.isConnectedOrConnecting()) {
            return "DISCONNECTED";
        }
        int type = networkInfoL.getType();
        if (type == 1) {
            return "WIFI";
        }
        if (type != 0) {
            return GrsBaseInfo$CountryCodeSource.UNKNOWN;
        }
        String subtypeName = networkInfoL.getSubtypeName();
        switch (networkInfoL.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return "3G";
            case 13:
                return "4G";
            default:
                if ("GSM".equalsIgnoreCase(subtypeName)) {
                    return "2G";
                }
                return ("TD-SCDMA".equalsIgnoreCase(subtypeName) || "WCDMA".equalsIgnoreCase(subtypeName) || "CDMA2000".equalsIgnoreCase(subtypeName)) ? "3G" : subtypeName;
        }
    }

    public static double a(double d2) {
        return z(d2);
    }

    public static boolean a0(String str) {
        try {
            return Build.MANUFACTURER.equalsIgnoreCase(str) || Build.BRAND.toLowerCase().contains(str);
        } catch (Throwable unused) {
            zp5.c();
            return false;
        }
    }

    public static float b(float f) {
        return (float) (((long) (((double) f) * 100.0d)) / 100.0d);
    }

    public static String b0(Context context) {
        String strG = wq5.G();
        if (TextUtils.isEmpty(strG) || strG.equals("00:00:00:00:00:00")) {
            strG = eq5.d(context);
        }
        return TextUtils.isEmpty(strG) ? "00:00:00:00:00:00" : strG;
    }

    public static float c(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        return e(new double[]{aMapLocation.getLatitude(), aMapLocation.getLongitude(), aMapLocation2.getLatitude(), aMapLocation2.getLongitude()});
    }

    public static boolean c0(Context context) {
        return context.getApplicationInfo().targetSdkVersion >= 28;
    }

    public static float d(DPoint dPoint, DPoint dPoint2) {
        return e(new double[]{dPoint.getLatitude(), dPoint.getLongitude(), dPoint2.getLatitude(), dPoint2.getLongitude()});
    }

    public static boolean d0(Context context) {
        ServiceInfo serviceInfo;
        try {
            serviceInfo = context.getPackageManager().getServiceInfo(new ComponentName(context, "com.amap.api.location.APSService"), bc.d);
        } catch (Throwable unused) {
            serviceInfo = null;
        }
        return serviceInfo != null;
    }

    public static float e(double[] dArr) {
        float[] fArr = new float[1];
        Location.distanceBetween(dArr[0], dArr[1], dArr[2], dArr[3], fArr);
        return fArr[0];
    }

    public static String e0(Context context) {
        String str = d;
        if (str != null) {
            return str;
        }
        String strB = lp5.b("MD5", tq5.g(context));
        d = strB;
        return strB;
    }

    public static int f(NetworkInfo networkInfo) {
        if (networkInfo != null && networkInfo.isAvailable() && networkInfo.isConnected()) {
            return networkInfo.getType();
        }
        return -1;
    }

    public static boolean f0(Context context) {
        try {
            return i0(context) || h0(context) || g0(context);
        } catch (Throwable unused) {
            zp5.c();
            return false;
        }
    }

    public static long g() {
        return System.currentTimeMillis();
    }

    public static boolean g0(Context context) {
        return a0("huawei") && j0(context) && l0(context);
    }

    public static Object h(Context context, String str) {
        if (context == null) {
            return null;
        }
        try {
            return context.getApplicationContext().getSystemService(str);
        } catch (Throwable th) {
            xp5.h(th, "Utils", "getServ");
            return null;
        }
    }

    public static boolean h0(Context context) {
        return a0("vivo") && j0(context) && k0(context);
    }

    public static String i(int i) {
        if (i == 33) {
            return "补偿定位失败，未命中缓存";
        }
        switch (i) {
            case 0:
                return "success";
            case 1:
                return "重要参数为空";
            case 2:
                return "WIFI信息不足";
            case 3:
                return "请求参数获取出现异常";
            case 4:
                return "网络连接异常";
            case 5:
                return "解析数据异常";
            case 6:
                return "定位结果错误";
            case 7:
                return "KEY错误";
            case 8:
                return "其他错误";
            case 9:
                return "初始化异常";
            case 10:
                return "定位服务启动失败";
            case 11:
                return "错误的基站信息，请检查是否插入SIM卡";
            case 12:
                return "缺少定位权限";
            case 13:
                return "网络定位失败，请检查设备是否插入sim卡，是否开启移动网络或开启了wifi模块";
            case 14:
                return "GPS 定位失败，由于设备当前 GPS 状态差,建议持设备到相对开阔的露天场所再次尝试";
            case 15:
                return "当前返回位置为模拟软件返回，请关闭模拟软件，或者在option中设置允许模拟";
            default:
                switch (i) {
                    case 18:
                        return "定位失败，飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关";
                    case 19:
                        return "定位失败，没有检查到SIM卡，并且关闭了WIFI开关，请打开WIFI开关或者插入SIM卡";
                    case TRTCCloudDef.TRTCRoleAnchor /* 20 */:
                        return "模糊定位失败，具体可查看错误信息/详细信息描述";
                    default:
                        return "其他错误";
                }
        }
    }

    public static boolean i0(Context context) {
        try {
            return Build$VERSION.SDK_INT >= 31 && context != null && context.checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0 && context.checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0;
        } catch (Throwable unused) {
            zp5.c();
            return false;
        }
    }

    public static String j(long j, String str) {
        SimpleDateFormat simpleDateFormat;
        if (TextUtils.isEmpty(str)) {
            str = "yyyy-MM-dd HH:mm:ss";
        }
        SimpleDateFormat simpleDateFormat2 = null;
        try {
            simpleDateFormat = new SimpleDateFormat(str, Locale.CHINA);
            try {
                simpleDateFormat.applyPattern(str);
            } catch (Throwable th) {
                th = th;
                simpleDateFormat2 = simpleDateFormat;
                xp5.h(th, "Utils", "formatUTC");
                simpleDateFormat = simpleDateFormat2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (j <= 0) {
            j = g();
        }
        return simpleDateFormat == null ? "NULL" : simpleDateFormat.format(Long.valueOf(j));
    }

    public static boolean j0(Context context) {
        try {
            int i = Build$VERSION.SDK_INT;
            int i2 = context.getApplicationInfo().targetSdkVersion;
            return ((i == 30) && (i2 >= 23)) || ((i == 31) && (i2 <= 30 && i2 >= 23));
        } catch (Throwable unused) {
            zp5.c();
            return false;
        }
    }

    public static String k(ConnectivityManager connectivityManager) {
        int subtype = 0;
        if (connectivityManager != null) {
            try {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null) {
                    subtype = activeNetworkInfo.getSubtype();
                }
            } catch (Throwable unused) {
            }
        }
        switch (subtype) {
            case 1:
                return "GPRS";
            case 2:
                return "EDGE";
            case 3:
                return "UMTS";
            case 4:
                return "CDMA";
            case 5:
                return "EVDO_0";
            case 6:
                return "EVDO_A";
            case 7:
                return "1xRTT";
            case 8:
                return "HSDPA";
            case 9:
                return "HSUPA";
            case 10:
                return "HSPA";
            case 11:
                return "IDEN";
            case 12:
                return "EVDO_B";
            case 13:
                return "LTE";
            case 14:
                return "EHRPD";
            case 15:
                return "HSPAP";
            default:
                return "UNKWN";
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    public static boolean k0(Context context) {
        Cursor cursorQuery;
        boolean z = false;
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse("content://com.vivo.permissionmanager.provider.permission/fuzzy_location_apps"), new String[]{bv.o, "selected_fuzzy"}, "package_name=?", new String[]{context.getPackageName()}, null);
            boolean z2 = false;
            while (cursorQuery != null) {
                try {
                    if (!cursorQuery.moveToNext()) {
                        break;
                    }
                    if (cursorQuery.getString(0) != null && cursorQuery.getInt(1) == 1) {
                        z2 = true;
                    }
                } catch (Throwable unused) {
                    z = z2;
                    try {
                        zp5.c();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    } catch (Throwable unused2) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                    return z;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return z2;
        } catch (Throwable unused3) {
            cursorQuery = null;
        }
    }

    public static List l(File file) {
        FileInputStream fileInputStreamC;
        InputStreamReader inputStreamReader;
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = null;
        try {
            try {
                fileInputStreamC = C(file);
                try {
                    inputStreamReader = new InputStreamReader(fileInputStreamC, Charset.defaultCharset());
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                        while (true) {
                            try {
                                String line = bufferedReader2.readLine();
                                if (line == null) {
                                    bufferedReader2.close();
                                    inputStreamReader.close();
                                    fileInputStreamC.close();
                                    return arrayList;
                                }
                                arrayList.add(line);
                            } catch (Throwable unused) {
                                bufferedReader = bufferedReader2;
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (fileInputStreamC != null) {
                                    fileInputStreamC.close();
                                }
                                return arrayList;
                            }
                        }
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    inputStreamReader = null;
                }
            } catch (Throwable unused4) {
                fileInputStreamC = null;
                inputStreamReader = null;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static boolean l0(Context context) {
        if (context != null) {
            try {
                try {
                    if (context.checkSelfPermission("com.huawei.permission.ACCESS_APPROXIMATELY_LOCATION") == 0) {
                        return true;
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                zp5.c();
            }
        }
        return false;
    }

    public static void m(File file, String str) {
        FileOutputStream fileOutputStreamM = null;
        try {
            try {
                try {
                    fileOutputStreamM = M(file);
                    if (str != null) {
                        fileOutputStreamM.write(str.getBytes());
                    }
                    fileOutputStreamM.close();
                } catch (IOException e) {
                    e.printStackTrace();
                    if (fileOutputStreamM != null) {
                        fileOutputStreamM.close();
                    }
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } catch (Throwable th) {
            if (fileOutputStreamM != null) {
                try {
                    fileOutputStreamM.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static boolean n(Context context) {
        if (context == null) {
            return false;
        }
        try {
            return R(context, K() < 17 ? "android.provider.Settings$System" : "android.provider.Settings$Global");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean o(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorQuery;
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strReplace = "2.0.201501131131".replace(".", "");
        if (sQLiteDatabase != null) {
            try {
                if (sQLiteDatabase.isOpen()) {
                    cursorQuery = sQLiteDatabase.query("sqlite_master", new String[]{"count(*) as c"}, "type = 'table' AND name = '" + str.trim() + strReplace + "'", null, null, null, null);
                    if (cursorQuery != null) {
                        try {
                            if (cursorQuery.moveToFirst() && cursorQuery.getInt(0) > 0) {
                                z = true;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return z;
                }
            } catch (Throwable unused2) {
                cursorQuery = null;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return true;
        }
        return false;
    }

    public static boolean p(Location location, int i) {
        boolean zIsFromMockProvider;
        try {
            zIsFromMockProvider = location.isFromMockProvider();
        } catch (Throwable unused) {
            zIsFromMockProvider = false;
        }
        if (zIsFromMockProvider) {
            return true;
        }
        try {
            Bundle extras = location.getExtras();
            if ((extras != null ? extras.getInt("satellites") : 0) <= 0) {
                return true;
            }
            if (i == 0 && location.getAltitude() == 0.0d && location.getBearing() == 0.0f && location.getSpeed() == 0.0f) {
                return true;
            }
        } catch (Throwable unused2) {
        }
        return false;
    }

    public static boolean q(AMapLocation aMapLocation) {
        if (aMapLocation != null && aMapLocation.getErrorCode() == 0) {
            return G(aMapLocation);
        }
        return false;
    }

    public static boolean r(yo5 yo5Var) {
        if (yo5Var == null || "8".equals(yo5Var.A()) || "5".equals(yo5Var.A()) || "6".equals(yo5Var.A())) {
            return false;
        }
        return G(yo5Var);
    }

    public static boolean s(String str) {
        return (TextUtils.isEmpty(str) || "00:00:00:00:00:00".equals(str) || "02:00:00:00:00:00".equals(str) || str.contains(" :")) ? false : true;
    }

    public static boolean t(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ArrayList arrayListE = E(str);
            String[] strArrSplit = str2.toString().split("#");
            int i = 0;
            int i2 = 0;
            for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                if (strArrSplit[i3].contains(",nb") || strArrSplit[i3].contains(",access")) {
                    i++;
                    if (arrayListE.contains(strArrSplit[i3])) {
                        i2++;
                    }
                }
            }
            if (i2 * 2 >= ((double) (arrayListE.size() + i)) * 0.618d) {
                return true;
            }
        }
        return false;
    }

    public static boolean u(JSONObject jSONObject, String str) {
        return fr5.l(jSONObject, str);
    }

    public static byte[] v(int i, byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            bArr = new byte[2];
        }
        bArr[0] = (byte) (i & 255);
        bArr[1] = (byte) ((i & 65280) >> 8);
        return bArr;
    }

    public static byte[] w(long j) {
        byte[] bArr = new byte[8];
        for (int i = 0; i < 8; i++) {
            bArr[i] = (byte) ((j >> (i * 8)) & 255);
        }
        return bArr;
    }

    public static byte[] x(byte[] bArr) {
        return fr5.s(bArr);
    }

    public static String[] y(TelephonyManager telephonyManager) {
        int i;
        String[] strArr;
        String networkOperator = telephonyManager != null ? telephonyManager.getNetworkOperator() : null;
        String[] strArr2 = {"0", "0"};
        if (!TextUtils.isEmpty(networkOperator) && TextUtils.isDigitsOnly(networkOperator) && networkOperator.length() > 4) {
            strArr2[0] = networkOperator.substring(0, 3);
            char[] charArray = networkOperator.substring(3).toCharArray();
            int i2 = 0;
            while (i2 < charArray.length && Character.isDigit(charArray[i2])) {
                i2++;
            }
            strArr2[1] = networkOperator.substring(3, i2 + 3);
        }
        try {
            i = Integer.parseInt(strArr2[0]);
        } catch (Throwable th) {
            xp5.h(th, "Utils", "getMccMnc");
            i = 0;
        }
        if (i == 0) {
            strArr2[0] = "0";
        }
        if ("0".equals(strArr2[0]) || "0".equals(strArr2[1])) {
            return ("0".equals(strArr2[0]) && "0".equals(strArr2[1]) && (strArr = b) != null) ? strArr : strArr2;
        }
        b = strArr2;
        return strArr2;
    }

    public static double z(double d2) {
        return ((long) (d2 * 1000000.0d)) / 1000000.0d;
    }
}
