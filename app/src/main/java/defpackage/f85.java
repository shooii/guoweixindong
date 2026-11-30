package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.media.AudioFormat;
import android.media.AudioFormat$Builder;
import android.net.Uri;
import android.os.Build;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Handler$Callback;
import android.os.Looper;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.Display;
import android.view.Display$Mode;
import android.view.WindowManager;
import cn.jiguang.android.BuildConfig;
import com.alibaba.fastjson.parser.JSONToken;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.Closeable;
import java.io.IOException;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Formatter;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Locale$Category;
import java.util.MissingResourceException;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class f85 {
    public static final int a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final byte[] f;
    public static final long[] g;
    public static final Pattern h;
    public static final Pattern i;
    public static final Pattern j;
    public static final Pattern k;
    public static HashMap l;
    public static final String[] m;
    public static final String[] n;
    public static final int[] o;
    public static final int[] p;
    public static final int[] q;

    static {
        int i2 = Build$VERSION.SDK_INT;
        a = i2;
        String str = Build.DEVICE;
        b = str;
        String str2 = Build.MANUFACTURER;
        c = str2;
        String str3 = Build.MODEL;
        d = str3;
        e = str + ", " + str3 + ", " + str2 + ", " + i2;
        f = new byte[0];
        g = new long[0];
        h = Pattern.compile("(\\d\\d\\d\\d)\\-(\\d\\d)\\-(\\d\\d)[Tt ](\\d\\d):(\\d\\d):(\\d\\d)([\\.,](\\d+))?([Zz]|((\\+|\\-)(\\d?\\d):?(\\d\\d)?))?");
        i = Pattern.compile("^(-)?P(([0-9]*)Y)?(([0-9]*)M)?(([0-9]*)D)?(T(([0-9]*)H)?(([0-9]*)M)?(([0-9.]*)S)?)?$");
        j = Pattern.compile("%([A-Fa-f0-9]{2})");
        k = Pattern.compile("(?:.*\\.)?isml?(?:/(manifest(.*))?)?", 2);
        m = new String[]{"alb", "sq", "arm", "hy", "baq", "eu", "bur", "my", "tib", "bo", "chi", "zh", "cze", "cs", "dut", "nl", "ger", "de", "gre", "el", "fre", "fr", "geo", "ka", "ice", "is", "mac", "mk", "mao", "mi", "may", "ms", "per", "fa", "rum", "ro", "scc", "hbs-srp", "slo", "sk", "wel", "cy", "id", "ms-ind", "iw", "he", "heb", "he", "ji", "yi", "arb", "ar-arb", "in", "ms-ind", "ind", "ms-ind", "nb", "no-nob", "nob", "no-nob", "nn", "no-nno", "nno", "no-nno", "tw", "ak-twi", "twi", "ak-twi", "bs", "hbs-bos", "bos", "hbs-bos", "hr", "hbs-hrv", "hrv", "hbs-hrv", "sr", "hbs-srp", "srp", "hbs-srp", "cmn", "zh-cmn", "hak", "zh-hak", "nan", "zh-nan", "hsn", "zh-hsn"};
        n = new String[]{"i-lux", "lb", "i-hak", "zh-hak", "i-navajo", "nv", "no-bok", "no-nob", "no-nyn", "no-nno", "zh-guoyu", "zh-cmn", "zh-hakka", "zh-hak", "zh-min-nan", "zh-nan", "zh-xiang", "zh-hsn"};
        o = new int[]{0, 79764919, 159529838, 222504665, 319059676, 398814059, 445009330, 507990021, 638119352, 583659535, 797628118, 726387553, 890018660, 835552979, 1015980042, 944750013, 1276238704, 1221641927, 1167319070, 1095957929, 1595256236, 1540665371, 1452775106, 1381403509, 1780037320, 1859660671, 1671105958, 1733955601, 2031960084, 2111593891, 1889500026, 1952343757, -1742489888, -1662866601, -1851683442, -1788833735, -1960329156, -1880695413, -2103051438, -2040207643, -1104454824, -1159051537, -1213636554, -1284997759, -1389417084, -1444007885, -1532160278, -1603531939, -734892656, -789352409, -575645954, -646886583, -952755380, -1007220997, -827056094, -898286187, -231047128, -151282273, -71779514, -8804623, -515967244, -436212925, -390279782, -327299027, 881225847, 809987520, 1023691545, 969234094, 662832811, 591600412, 771767749, 717299826, 311336399, 374308984, 453813921, 533576470, 25881363, 88864420, 134795389, 214552010, 2023205639, 2086057648, 1897238633, 1976864222, 1804852699, 1867694188, 1645340341, 1724971778, 1587496639, 1516133128, 1461550545, 1406951526, 1302016099, 1230646740, 1142491917, 1087903418, -1398421865, -1469785312, -1524105735, -1578704818, -1079922613, -1151291908, -1239184603, -1293773166, -1968362705, -1905510760, -2094067647, -2014441994, -1716953613, -1654112188, -1876203875, -1796572374, -525066777, -462094256, -382327159, -302564546, -206542021, -143559028, -97365931, -17609246, -960696225, -1031934488, -817968335, -872425850, -709327229, -780559564, -600130067, -654598054, 1762451694, 1842216281, 1619975040, 1682949687, 2047383090, 2127137669, 1938468188, 2001449195, 1325665622, 1271206113, 1183200824, 1111960463, 1543535498, 1489069629, 1434599652, 1363369299, 622672798, 568075817, 748617968, 677256519, 907627842, 853037301, 1067152940, 995781531, 51762726, 131386257, 177728840, 240578815, 269590778, 349224269, 429104020, 491947555, -248556018, -168932423, -122852000, -60002089, -500490030, -420856475, -341238852, -278395381, -685261898, -739858943, -559578920, -630940305, -1004286614, -1058877219, -845023740, -916395085, -1119974018, -1174433591, -1262701040, -1333941337, -1371866206, -1426332139, -1481064244, -1552294533, -1690935098, -1611170447, -1833673816, -1770699233, -2009983462, -1930228819, -2119160460, -2056179517, 1569362073, 1498123566, 1409854455, 1355396672, 1317987909, 1246755826, 1192025387, 1137557660, 2072149281, 2135122070, 1912620623, 1992383480, 1753615357, 1816598090, 1627664531, 1707420964, 295390185, 358241886, 404320391, 483945776, 43990325, 106832002, 186451547, 266083308, 932423249, 861060070, 1041341759, 986742920, 613929101, 542559546, 756411363, 701822548, -978770311, -1050133554, -869589737, -924188512, -693284699, -764654318, -550540341, -605129092, -475935807, -413084042, -366743377, -287118056, -257573603, -194731862, -114850189, -35218492, -1984365303, -1921392450, -2143631769, -2063868976, -1698919467, -1635936670, -1824608069, -1744851700, -1347415887, -1418654458, -1506661409, -1561119128, -1129027987, -1200260134, -1254728445, -1309196108};
        p = new int[]{0, 4129, 8258, 12387, 16516, 20645, 24774, 28903, 33032, 37161, 41290, 45419, 49548, 53677, 57806, 61935};
        q = new int[]{0, 7, 14, 9, 28, 27, 18, 21, 56, 63, 54, 49, 36, 35, 42, 45, 112, 119, 126, 121, 108, 107, 98, 101, 72, 79, 70, 65, 84, 83, 90, 93, 224, 231, BuildConfig.Build_ID, 233, 252, 251, 242, 245, 216, 223, 214, 209, 196, 195, 202, 205, 144, 151, 158, 153, 140, 139, 130, 133, 168, 175, 166, 161, 180, 179, 186, 189, 199, 192, 201, 206, 219, 220, 213, 210, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA, 248, 241, 246, 227, 228, 237, 234, 183, 176, 185, 190, 171, 172, 165, 162, 143, 136, 129, 134, 147, 148, 157, 154, 39, 32, 41, 46, 59, 60, 53, 50, 31, 24, 17, 22, 3, 4, 13, 10, 87, 80, 89, 94, 75, 76, 69, 66, 111, 104, 97, 102, 115, 116, 125, 122, 137, 142, 135, 128, 149, 146, 155, 156, 177, 182, 191, 184, 173, 170, 163, 164, 249, 254, 247, 240, 229, 226, 235, 236, 193, 198, 207, 200, 221, 218, 211, 212, 105, 110, 103, 96, 117, 114, 123, 124, 81, 86, 95, 88, 77, 74, 67, 68, 25, 30, 23, 16, 5, 2, 11, 12, 33, 38, 47, 40, 61, 58, 51, 52, 78, 73, 64, 71, 82, 85, 92, 91, 118, 113, 120, 127, 106, 109, 100, 99, 62, 57, 48, 55, 34, 37, 44, 43, 6, 1, 8, 15, 26, 29, 20, 19, 174, 169, 160, 167, 178, 181, 188, 187, 150, 145, 152, 159, 138, 141, 132, 131, 222, 217, 208, 215, 194, 197, 204, 203, 230, 225, 232, 239, 250, 253, 244, 243};
    }

    public static Handler A(Handler$Callback handler$Callback) {
        return y((Looper) fw3.n(Looper.myLooper()), handler$Callback);
    }

    public static String A0(int i2) {
        return Integer.toString(i2, 36);
    }

    public static Handler B() {
        return C(null);
    }

    public static boolean B0(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
    }

    public static Handler C(Handler$Callback handler$Callback) {
        return y(T(), handler$Callback);
    }

    public static boolean C0(String str) {
        str.getClass();
        switch (str) {
            case "image/avif":
                return Build$VERSION.SDK_INT >= 34;
            case "image/heic":
            case "image/heif":
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return true;
            default:
                return false;
        }
    }

    public static HashMap D() {
        String[] iSOLanguages = Locale.getISOLanguages();
        HashMap map = new HashMap(iSOLanguages.length + m.length);
        int i2 = 0;
        for (String str : iSOLanguages) {
            try {
                String iSO3Language = new Locale(str).getISO3Language();
                if (!TextUtils.isEmpty(iSO3Language)) {
                    map.put(iSO3Language, str);
                }
            } catch (MissingResourceException unused) {
            }
        }
        while (true) {
            String[] strArr = m;
            if (i2 >= strArr.length) {
                return map;
            }
            map.put(strArr[i2], strArr[i2 + 1]);
            i2 += 2;
        }
    }

    public static boolean D0(int i2) {
        return i2 == 21 || i2 == 1342177280 || i2 == 22 || i2 == 1610612736 || i2 == 4;
    }

    public static long E(long j2, int i2) {
        return a1(j2, i2, 1000000L, RoundingMode.UP);
    }

    public static boolean E0(int i2) {
        return i2 == 3 || i2 == 2 || i2 == 268435456 || i2 == 21 || i2 == 1342177280 || i2 == 22 || i2 == 1610612736 || i2 == 4;
    }

    public static String F(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static boolean F0(Context context) {
        if (context.getApplicationInfo().targetSdkVersion < 29) {
            return true;
        }
        int i2 = Build$VERSION.SDK_INT;
        if (i2 == 30) {
            String str = Build.MODEL;
            if (de.a(str, "moto g(20)") || de.a(str, "rmx3231")) {
                return true;
            }
        }
        return i2 == 34 && de.a(Build.MODEL, "sm-x200");
    }

    public static String G(byte[] bArr) {
        return new String(bArr, StandardCharsets.UTF_8);
    }

    public static boolean G0(int i2) {
        return i2 == 10 || i2 == 13;
    }

    public static String H(byte[] bArr, int i2, int i3) {
        return new String(bArr, i2, i3, StandardCharsets.UTF_8);
    }

    public static boolean H0(Uri uri) {
        String scheme = uri.getScheme();
        return TextUtils.isEmpty(scheme) || Objects.equals(scheme, "file");
    }

    public static int I(Context context) {
        int iGenerateAudioSessionId = ig.c(context).generateAudioSessionId();
        if (iGenerateAudioSessionId != -1) {
            return iGenerateAudioSessionId;
        }
        return 0;
    }

    public static boolean I0() {
        String strF = de.f(Build.DEVICE);
        return strF.contains("emulator") || strF.contains("emu64a") || strF.contains("emu64x") || strF.contains("generic");
    }

    public static int J(int i2) {
        if (i2 == 30) {
            return 34;
        }
        switch (i2) {
            case 2:
            case 3:
                return 3;
            case 4:
            case 5:
            case 6:
                return 21;
            case 7:
            case 8:
                return 23;
            case 9:
            case 10:
            case 11:
            case 12:
                return 28;
            default:
                switch (i2) {
                    case 14:
                        return 25;
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        return 28;
                    default:
                        switch (i2) {
                            case 20:
                                return 30;
                            case JSONToken.SET /* 21 */:
                            case JSONToken.TREE_SET /* 22 */:
                                return 31;
                            default:
                                return Integer.MAX_VALUE;
                        }
                }
        }
    }

    public static boolean J0(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getApplicationContext().getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    public static AudioFormat K(int i2, int i3, int i4) {
        return new AudioFormat$Builder().setSampleRate(i2).setChannelMask(i3).setEncoding(i4).build();
    }

    public static boolean K0(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }

    public static int L(int i2) {
        if (i2 == 10) {
            return Build$VERSION.SDK_INT >= 32 ? 737532 : 6396;
        }
        if (i2 == 16) {
            return Build$VERSION.SDK_INT >= 32 ? 205215996 : 0;
        }
        if (i2 == 24) {
            return Build$VERSION.SDK_INT >= 32 ? 67108860 : 0;
        }
        switch (i2) {
            case 1:
                return 4;
            case 2:
                return 12;
            case 3:
                return 28;
            case 4:
                return 204;
            case 5:
                return 220;
            case 6:
                return 252;
            case 7:
                return 1276;
            case 8:
                return 6396;
            default:
                switch (i2) {
                    case 12:
                        return 743676;
                    case 13:
                        return Build$VERSION.SDK_INT >= 32 ? 30136348 : 0;
                    case 14:
                        return Build$VERSION.SDK_INT >= 32 ? 202070268 : 0;
                    default:
                        return 0;
                }
        }
    }

    public static int L0(int[] iArr, int i2) {
        for (int i3 = 0; i3 < iArr.length; i3++) {
            if (iArr[i3] == i2) {
                return i3;
            }
        }
        return -1;
    }

    public static String M(int i2) {
        if (i2 == 0) {
            return "undefined";
        }
        if (i2 == 1) {
            return "original";
        }
        if (i2 == 2) {
            return "depth-linear";
        }
        if (i2 == 3) {
            return "depth-inverse";
        }
        if (i2 == 4) {
            return "depth metadata";
        }
        uk5.a("Unsupported auxiliary track type");
        return null;
    }

    public static boolean M0(op3 op3Var, op3 op3Var2, Inflater inflater) {
        return op3Var.a() > 0 && op3Var.q() == 120 && z0(op3Var, op3Var2, inflater);
    }

    public static fu3$b N(fu3 fu3Var, fu3$b fu3_b) {
        boolean zA = fu3Var.a();
        boolean zM = fu3Var.M();
        boolean zH = fu3Var.H();
        boolean zM2 = fu3Var.m();
        boolean zX = fu3Var.X();
        boolean zQ = fu3Var.q();
        boolean zQ2 = fu3Var.s().q();
        boolean z = false;
        fu3$b$a fu3_b_aD = new fu3$b$a().b(fu3_b).d(4, !zA).d(5, zM && !zA).d(6, zH && !zA).d(7, !zQ2 && (zH || !zX || zM) && !zA).d(8, zM2 && !zA).d(9, !zQ2 && (zM2 || (zX && zQ)) && !zA).d(10, !zA).d(11, zM && !zA);
        if (zM && !zA) {
            z = true;
        }
        return fu3_b_aD.d(12, z).e();
    }

    public static String N0(String str) {
        int i2 = 0;
        while (true) {
            String[] strArr = n;
            if (i2 >= strArr.length) {
                return str;
            }
            if (str.startsWith(strArr[i2])) {
                return strArr[i2 + 1] + str.substring(strArr[i2].length());
            }
            i2 += 2;
        }
    }

    public static int O(ByteBuffer byteBuffer, int i2) {
        int i3 = byteBuffer.getInt(i2);
        return byteBuffer.order() == ByteOrder.BIG_ENDIAN ? i3 : Integer.reverseBytes(i3);
    }

    public static long O0(long j2) {
        return (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? j2 : j2 * 1000;
    }

    public static int P(int i2) {
        if (i2 != 2) {
            if (i2 == 3) {
                return 1;
            }
            if (i2 != 4) {
                if (i2 != 21) {
                    if (i2 != 22) {
                        if (i2 != 268435456) {
                            if (i2 != 1342177280) {
                                if (i2 != 1610612736) {
                                    ce4.a();
                                    return 0;
                                }
                            }
                        }
                    }
                }
                return 3;
            }
            return 4;
        }
        return 2;
    }

    public static ExecutorService P0(String str) {
        return Executors.newSingleThreadExecutor(new w75(str));
    }

    public static String Q(Context context) {
        TelephonyManager telephonyManager;
        if (context != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!TextUtils.isEmpty(networkCountryIso)) {
                return de.g(networkCountryIso);
            }
        }
        return de.g(Locale.getDefault().getCountry());
    }

    public static ScheduledExecutorService Q0(String str) {
        return Executors.newSingleThreadScheduledExecutor(new y75(str));
    }

    public static Point R(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            display = ((WindowManager) fw3.n((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
        }
        return S(context, display);
    }

    public static String R0(String str) {
        if (str == null) {
            return null;
        }
        String strReplace = str.replace('_', '-');
        if (!strReplace.isEmpty() && !strReplace.equals("und")) {
            str = strReplace;
        }
        String strF = de.f(str);
        String str2 = i1(strF, "-")[0];
        HashMap mapD = l;
        if (mapD == null) {
            mapD = D();
            l = mapD;
        }
        String str3 = (String) mapD.get(str2);
        if (str3 != null) {
            strF = str3.concat(strF.substring(str2.length()));
            str2 = str3;
        }
        return ("no".equals(str2) || "i".equals(str2) || "zh".equals(str2)) ? N0(strF) : strF;
    }

    public static Point S(Context context, Display display) {
        if (display.getDisplayId() == 0 && J0(context)) {
            String strQ0 = q0("vendor.display-size");
            if (!TextUtils.isEmpty(strQ0)) {
                try {
                    String[] strArrH1 = h1(strQ0.trim(), "x");
                    if (strArrH1.length == 2) {
                        int i2 = Integer.parseInt(strArrH1[0]);
                        int i3 = Integer.parseInt(strArrH1[1]);
                        if (i2 > 0 && i3 > 0) {
                            return new Point(i2, i3);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
                nn2.c("Util", "Invalid display size: " + strQ0);
            }
            if ("Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                return new Point(3840, 2160);
            }
        }
        Point point = new Point();
        V(display, point);
        return point;
    }

    public static Object[] S0(Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + objArr2.length);
        System.arraycopy(objArr2, 0, objArrCopyOf, objArr.length, objArr2.length);
        return objArrCopyOf;
    }

    public static Looper T() {
        Looper looperMyLooper = Looper.myLooper();
        return looperMyLooper != null ? looperMyLooper : Looper.getMainLooper();
    }

    public static Object[] T0(Object[] objArr, int i2) {
        fw3.d(i2 <= objArr.length);
        return Arrays.copyOf(objArr, i2);
    }

    public static Locale U() {
        return Locale.getDefault(Locale$Category.DISPLAY);
    }

    public static Object[] U0(Object[] objArr, int i2, int i3) {
        fw3.d(i2 >= 0);
        fw3.d(i3 <= objArr.length);
        return Arrays.copyOfRange(objArr, i2, i3);
    }

    public static void V(Display display, Point point) {
        Display$Mode mode = display.getMode();
        point.x = mode.getPhysicalWidth();
        point.y = mode.getPhysicalHeight();
    }

    public static boolean V0(Handler handler, Runnable runnable) {
        Looper looper = handler.getLooper();
        if (!looper.getThread().isAlive()) {
            return false;
        }
        if (looper != Looper.myLooper()) {
            return handler.post(runnable);
        }
        runnable.run();
        return true;
    }

    public static Drawable W(Context context, Resources resources, int i2) {
        return resources.getDrawable(i2, context.getTheme());
    }

    public static void W0(ByteBuffer byteBuffer, int i2) {
        fw3.j(((-16777216) & i2) == 0 || (i2 & (-8388608)) == -8388608, "Value out of range of 24-bit integer: %s", Integer.toHexString(i2));
        fw3.d(byteBuffer.remaining() >= 3);
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byteBuffer.put((byte) (byteOrderOrder == byteOrder ? (i2 & 16711680) >> 16 : i2 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)).put((byte) ((65280 & i2) >> 8)).put((byte) (byteBuffer.order() == byteOrder ? i2 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA : (i2 & 16711680) >> 16));
    }

    public static int X(int i2) {
        if (i2 == 2 || i2 == 4) {
            return wt3.ERROR_CODE_DRM_DISALLOWED_OPERATION;
        }
        if (i2 == 10) {
            return wt3.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
        }
        if (i2 == 7) {
            return wt3.ERROR_CODE_DRM_DISALLOWED_OPERATION;
        }
        if (i2 == 8) {
            return wt3.ERROR_CODE_DRM_CONTENT_ERROR;
        }
        switch (i2) {
            case 15:
                return wt3.ERROR_CODE_DRM_CONTENT_ERROR;
            case 16:
            case 18:
                return wt3.ERROR_CODE_DRM_DISALLOWED_OPERATION;
            case 17:
            case 19:
            case 20:
            case JSONToken.SET /* 21 */:
            case JSONToken.TREE_SET /* 22 */:
                return wt3.ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED;
            default:
                switch (i2) {
                    case JSONToken.SEMI /* 24 */:
                    case JSONToken.DOT /* 25 */:
                    case JSONToken.HEX /* 26 */:
                    case 27:
                    case 28:
                        return wt3.ERROR_CODE_DRM_PROVISIONING_FAILED;
                    default:
                        return wt3.ERROR_CODE_DRM_SYSTEM_ERROR;
                }
        }
    }

    public static long X0(long j2, int i2) {
        return a1(j2, 1000000L, i2, RoundingMode.DOWN);
    }

    public static int Y(String str) {
        String[] strArrH1;
        int length;
        int i2 = 0;
        if (str == null || (length = (strArrH1 = h1(str, "_")).length) < 2) {
            return 0;
        }
        String str2 = strArrH1[length - 1];
        boolean z = length >= 3 && "neg".equals(strArrH1[length - 2]);
        try {
            i2 = Integer.parseInt((String) fw3.n(str2));
            if (z) {
                return -i2;
            }
        } catch (NumberFormatException unused) {
        }
        return i2;
    }

    public static long Y0(long j2, long j3, long j4) {
        return a1(j2, j3, j4, RoundingMode.DOWN);
    }

    public static String Z(int i2) {
        if (i2 == 0) {
            return "NO";
        }
        if (i2 == 1) {
            return "NO_UNSUPPORTED_SUBTYPE";
        }
        if (i2 == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i2 == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i2 == 4) {
            return "YES";
        }
        mq5.a();
        return null;
    }

    public static void Z0(long[] jArr, long j2, long j3) {
        c1(jArr, j2, j3, RoundingMode.DOWN);
    }

    public static /* synthetic */ Thread a(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    public static int a0(ByteBuffer byteBuffer, int i2) {
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        byte b2 = byteBuffer.get(byteOrderOrder == byteOrder ? i2 : i2 + 2);
        byte b3 = byteBuffer.get(i2 + 1);
        if (byteBuffer.order() == byteOrder) {
            i2 += 2;
        }
        return (((byteBuffer.get(i2) << 8) & 65280) | (((b2 << 24) & (-16777216)) | ((b3 << Command.INFO_FW_CHECKSUM) & 16711680))) >> 8;
    }

    public static long a1(long j2, long j3, long j4, RoundingMode roundingMode) {
        if (j2 == 0 || j3 == 0) {
            return 0L;
        }
        if (j4 >= j3 && j4 % j3 == 0) {
            return cp2.b(j2, cp2.b(j4, j3, RoundingMode.UNNECESSARY), roundingMode);
        }
        if (j4 < j3 && j3 % j4 == 0) {
            return cp2.e(j2, cp2.b(j3, j4, RoundingMode.UNNECESSARY));
        }
        if (j4 < j2 || j4 % j2 != 0) {
            return (j4 >= j2 || j2 % j4 != 0) ? b1(j2, j3, j4, roundingMode) : cp2.e(j3, cp2.b(j2, j4, RoundingMode.UNNECESSARY));
        }
        return cp2.b(j3, cp2.b(j4, j2, RoundingMode.UNNECESSARY), roundingMode);
    }

    public static /* synthetic */ Thread b(String str, Runnable runnable) {
        return new Thread(runnable, str);
    }

    public static String b0(Locale locale) {
        return locale.toLanguageTag();
    }

    public static long b1(long j2, long j3, long j4, RoundingMode roundingMode) {
        long jE = cp2.e(j2, j3);
        if (jE != Long.MAX_VALUE && jE != Long.MIN_VALUE) {
            return cp2.b(jE, j4, roundingMode);
        }
        long jC = cp2.c(Math.abs(j3), Math.abs(j4));
        RoundingMode roundingMode2 = RoundingMode.UNNECESSARY;
        long jB = cp2.b(j3, jC, roundingMode2);
        long jB2 = cp2.b(j4, jC, roundingMode2);
        long jC2 = cp2.c(Math.abs(j2), Math.abs(jB2));
        long jB3 = cp2.b(j2, jC2, roundingMode2);
        long jB4 = cp2.b(jB2, jC2, roundingMode2);
        long jE2 = cp2.e(jB3, jB);
        if (jE2 != Long.MAX_VALUE && jE2 != Long.MIN_VALUE) {
            return cp2.b(jE2, jB4, roundingMode);
        }
        double d2 = jB3 * (jB / jB4);
        if (d2 > 9.223372036854776E18d) {
            return Long.MAX_VALUE;
        }
        if (d2 < -9.223372036854776E18d) {
            return Long.MIN_VALUE;
        }
        return b31.f(d2, roundingMode);
    }

    public static long c(long j2, long j3, long j4) {
        long jD = cp2.d(j2, j3);
        return ((jD != Long.MIN_VALUE || j2 + j3 == Long.MIN_VALUE) && (jD != Long.MAX_VALUE || j2 + j3 == Long.MAX_VALUE)) ? jD : j4;
    }

    public static int c0(Context context) {
        return F0(context) ? 1 : 5;
    }

    public static void c1(long[] jArr, long j2, long j3, RoundingMode roundingMode) {
        if (j2 == 0) {
            Arrays.fill(jArr, 0L);
            return;
        }
        int i2 = 0;
        if (j3 >= j2 && j3 % j2 == 0) {
            long jB = cp2.b(j3, j2, RoundingMode.UNNECESSARY);
            while (i2 < jArr.length) {
                jArr[i2] = cp2.b(jArr[i2], jB, roundingMode);
                i2++;
            }
            return;
        }
        if (j3 < j2 && j2 % j3 == 0) {
            long jB2 = cp2.b(j2, j3, RoundingMode.UNNECESSARY);
            while (i2 < jArr.length) {
                jArr[i2] = cp2.e(jArr[i2], jB2);
                i2++;
            }
            return;
        }
        for (int i3 = 0; i3 < jArr.length; i3++) {
            long j4 = jArr[i3];
            if (j4 != 0) {
                if (j3 >= j4 && j3 % j4 == 0) {
                    jArr[i3] = cp2.b(j2, cp2.b(j3, j4, RoundingMode.UNNECESSARY), roundingMode);
                } else if (j3 >= j4 || j4 % j3 != 0) {
                    jArr[i3] = b1(j4, j2, j3, roundingMode);
                } else {
                    jArr[i3] = cp2.e(j2, cp2.b(j4, j3, RoundingMode.UNNECESSARY));
                }
            }
        }
    }

    public static int d(long[] jArr, long j2, boolean z, boolean z2) {
        int i2;
        int i3;
        int iBinarySearch = Arrays.binarySearch(jArr, j2);
        if (iBinarySearch < 0) {
            i3 = ~iBinarySearch;
        } else {
            while (true) {
                i2 = iBinarySearch + 1;
                if (i2 >= jArr.length || jArr[i2] != j2) {
                    break;
                }
                iBinarySearch = i2;
            }
            i3 = z ? iBinarySearch : i2;
        }
        return z2 ? Math.min(jArr.length - 1, i3) : i3;
    }

    public static long d0(long j2, float f2) {
        return f2 == 1.0f ? j2 : Math.round(j2 * ((double) f2));
    }

    public static boolean d1(fu3 fu3Var) {
        if (fu3Var == null || !fu3Var.p(1)) {
            return false;
        }
        return (fu3Var.p(17) && fu3Var.s().q()) ? false : true;
    }

    public static int e(yo2 yo2Var, long j2, boolean z, boolean z2) {
        int i2;
        int iD = yo2Var.d() - 1;
        int i3 = 0;
        while (i3 <= iD) {
            int i4 = (i3 + iD) >>> 1;
            if (yo2Var.c(i4) < j2) {
                i3 = i4 + 1;
            } else {
                iD = i4 - 1;
            }
        }
        if (z && (i2 = iD + 1) < yo2Var.d() && yo2Var.c(i2) == j2) {
            return i2;
        }
        if (z2 && iD == -1) {
            return 0;
        }
        return iD;
    }

    public static long e0(long j2) {
        return j2 == -9223372036854775807L ? System.currentTimeMillis() : SystemClock.elapsedRealtime() + j2;
    }

    public static boolean e1(fu3 fu3Var, boolean z) {
        return fu3Var == null || !fu3Var.z() || fu3Var.getPlaybackState() == 1 || fu3Var.getPlaybackState() == 4 || !(!z || fu3Var.r() == 0 || fu3Var.r() == 4);
    }

    public static int f(int[] iArr, int i2, boolean z, boolean z2) {
        int i3;
        int i4;
        int iBinarySearch = Arrays.binarySearch(iArr, i2);
        if (iBinarySearch < 0) {
            i4 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i3 = iBinarySearch - 1;
                if (i3 < 0 || iArr[i3] != i2) {
                    break;
                }
                iBinarySearch = i3;
            }
            i4 = z ? iBinarySearch : i3;
        }
        return z2 ? Math.max(0, i4) : i4;
    }

    public static int f0(int i2) {
        return g0(i2, ByteOrder.LITTLE_ENDIAN);
    }

    public static void f1(Throwable th) throws Throwable {
        g1(th);
    }

    public static int g(long[] jArr, long j2, boolean z, boolean z2) {
        int i2;
        int i3;
        int iBinarySearch = Arrays.binarySearch(jArr, j2);
        if (iBinarySearch < 0) {
            i3 = -(iBinarySearch + 2);
        } else {
            while (true) {
                i2 = iBinarySearch - 1;
                if (i2 < 0 || jArr[i2] != j2) {
                    break;
                }
                iBinarySearch = i2;
            }
            i3 = z ? iBinarySearch : i2;
        }
        return z2 ? Math.max(0, i3) : i3;
    }

    public static int g0(int i2, ByteOrder byteOrder) {
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 2 : 268435456;
        }
        if (i2 == 24) {
            return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 21 : 1342177280;
        }
        if (i2 != 32) {
            return 0;
        }
        return byteOrder.equals(ByteOrder.LITTLE_ENDIAN) ? 22 : 1610612736;
    }

    public static zr1 h0(int i2, int i3, int i4) {
        return new zr1$b().y0("audio/raw").T(i3).z0(i4).s0(i2).P();
    }

    public static String[] h1(String str, String str2) {
        return str.split(str2, -1);
    }

    public static int i0(int i2, int i3) {
        return P(i2) * i3;
    }

    public static String[] i1(String str, String str2) {
        return str.split(str2, 2);
    }

    public static int j(int i2, int i3) {
        return ((i2 + i3) - 1) / i3;
    }

    public static long j0(long j2, float f2) {
        return f2 == 1.0f ? j2 : Math.round(j2 / ((double) f2));
    }

    public static String[] j1(String str) {
        return TextUtils.isEmpty(str) ? new String[0] : h1(str.trim(), "(\\s*,\\s*)");
    }

    public static long k(long j2, long j3) {
        return ((j2 + j3) - 1) / j3;
    }

    public static List k0(int i2) {
        ArrayList arrayList = new ArrayList();
        if ((i2 & 1) != 0) {
            arrayList.add("main");
        }
        if ((i2 & 2) != 0) {
            arrayList.add("alt");
        }
        if ((i2 & 4) != 0) {
            arrayList.add("supplementary");
        }
        if ((i2 & 8) != 0) {
            arrayList.add("commentary");
        }
        if ((i2 & 16) != 0) {
            arrayList.add("dub");
        }
        if ((i2 & 32) != 0) {
            arrayList.add("emergency");
        }
        if ((i2 & 64) != 0) {
            arrayList.add("caption");
        }
        if ((i2 & 128) != 0) {
            arrayList.add("subtitle");
        }
        if ((i2 & 256) != 0) {
            arrayList.add("sign");
        }
        if ((i2 & 512) != 0) {
            arrayList.add("describes-video");
        }
        if ((i2 & DataUtil.SIZE_1K) != 0) {
            arrayList.add("describes-music");
        }
        if ((i2 & 2048) != 0) {
            arrayList.add("enhanced-intelligibility");
        }
        if ((i2 & 4096) != 0) {
            arrayList.add("transcribes-dialog");
        }
        if ((i2 & 8192) != 0) {
            arrayList.add("easy-read");
        }
        if ((i2 & 16384) != 0) {
            arrayList.add("trick-play");
        }
        if ((i2 & 32768) != 0) {
            arrayList.add("auxiliary");
        }
        return arrayList;
    }

    public static long k1(long j2, long j3, long j4) {
        long jF = cp2.f(j2, j3);
        return ((jF != Long.MIN_VALUE || j2 - j3 == Long.MIN_VALUE) && (jF != Long.MAX_VALUE || j2 - j3 == Long.MAX_VALUE)) ? jF : j4;
    }

    public static void l(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static List l0(int i2) {
        ArrayList arrayList = new ArrayList();
        if ((i2 & 4) != 0) {
            arrayList.add("auto");
        }
        if ((i2 & 1) != 0) {
            arrayList.add("default");
        }
        if ((i2 & 2) != 0) {
            arrayList.add("forced");
        }
        return arrayList;
    }

    public static boolean l1(SQLiteDatabase sQLiteDatabase, String str) {
        return DatabaseUtils.queryNumEntries(sQLiteDatabase, "sqlite_master", "tbl_name = ?", new String[]{str}) > 0;
    }

    public static float m(float f2, float f3, float f4) {
        return Math.max(f3, Math.min(f2, f4));
    }

    public static String m0(StringBuilder sb, Formatter formatter, long j2) {
        if (j2 == -9223372036854775807L) {
            j2 = 0;
        }
        String str = j2 < 0 ? "-" : "";
        long jAbs = (Math.abs(j2) + 500) / 1000;
        long j3 = jAbs % 60;
        long j4 = (jAbs / 60) % 60;
        long j5 = jAbs / 3600;
        sb.setLength(0);
        return j5 > 0 ? formatter.format("%s%d:%02d:%02d", str, Long.valueOf(j5), Long.valueOf(j4), Long.valueOf(j3)).toString() : formatter.format("%s%02d:%02d", str, Long.valueOf(j4), Long.valueOf(j3)).toString();
    }

    public static String m1(int i2) {
        return new String(qc2.o(i2), StandardCharsets.US_ASCII);
    }

    public static int n(int i2, int i3, int i4) {
        return Math.max(i3, Math.min(i2, i4));
    }

    public static String[] n0() {
        String[] strArrO0 = o0();
        for (int i2 = 0; i2 < strArrO0.length; i2++) {
            strArrO0[i2] = R0(strArrO0[i2]);
        }
        return strArrO0;
    }

    public static String n1(byte[] bArr) {
        return wn.a().e().b(bArr);
    }

    public static long o(long j2, long j3, long j4) {
        return Math.max(j3, Math.min(j2, j4));
    }

    public static String[] o0() {
        return p0(Resources.getSystem().getConfiguration());
    }

    public static long o1(int i2, int i3) {
        return p1(i3) | (p1(i2) << 32);
    }

    public static boolean p(SparseArray sparseArray, int i2) {
        return sparseArray.indexOfKey(i2) >= 0;
    }

    public static String[] p0(Configuration configuration) {
        return h1(configuration.getLocales().toLanguageTags(), ",");
    }

    public static long p1(int i2) {
        return ((long) i2) & 4294967295L;
    }

    public static boolean q(Object[] objArr, Object obj) {
        for (Object obj2 : objArr) {
            if (Objects.equals(obj2, obj)) {
                return true;
            }
        }
        return false;
    }

    public static String q0(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e2) {
            nn2.d("Util", "Failed to read system property " + str, e2);
            return null;
        }
    }

    public static String q1(String str) {
        int length = str.length();
        int iEnd = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.charAt(i3) == '%') {
                i2++;
            }
        }
        if (i2 == 0) {
            return str;
        }
        int i4 = length - (i2 * 2);
        StringBuilder sb = new StringBuilder(i4);
        Matcher matcher = j.matcher(str);
        while (i2 > 0 && matcher.find()) {
            char c2 = (char) Integer.parseInt((String) fw3.n(matcher.group(1)), 16);
            sb.append((CharSequence) str, iEnd, matcher.start());
            sb.append(c2);
            iEnd = matcher.end();
            i2--;
        }
        if (iEnd < length) {
            sb.append((CharSequence) str, iEnd, length);
        }
        if (sb.length() != i4) {
            return null;
        }
        return sb.toString();
    }

    public static boolean r(SparseArray sparseArray, SparseArray sparseArray2) {
        if (sparseArray == null) {
            return sparseArray2 == null;
        }
        if (sparseArray2 == null) {
            return false;
        }
        if (Build$VERSION.SDK_INT >= 31) {
            return sparseArray.contentEquals(sparseArray2);
        }
        int size = sparseArray.size();
        if (size != sparseArray2.size()) {
            return false;
        }
        for (int i2 = 0; i2 < size; i2++) {
            if (!Objects.equals(sparseArray.valueAt(i2), sparseArray2.get(sparseArray.keyAt(i2)))) {
                return false;
            }
        }
        return true;
    }

    public static String r0(int i2) {
        switch (i2) {
            case -2:
                return "none";
            case -1:
                return "unknown";
            case 0:
                return "default";
            case 1:
                return "audio";
            case 2:
                return "video";
            case 3:
                return "text";
            case 4:
                return "image";
            case 5:
                return "metadata";
            case 6:
                return "camera motion";
            default:
                if (i2 < 10000) {
                    return "?";
                }
                return "custom (" + i2 + ")";
        }
    }

    public static long r1(long j2) {
        return (j2 == -9223372036854775807L || j2 == Long.MIN_VALUE) ? j2 : j2 / 1000;
    }

    public static int s(SparseArray sparseArray) {
        if (Build$VERSION.SDK_INT >= 31) {
            return sparseArray.contentHashCode();
        }
        int iKeyAt = 17;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            iKeyAt = (((iKeyAt * 31) + sparseArray.keyAt(i2)) * 31) + Objects.hashCode(sparseArray.valueAt(i2));
        }
        return iKeyAt;
    }

    public static byte[] s0(String str) {
        return str.getBytes(StandardCharsets.UTF_8);
    }

    public static Bundle t(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader((ClassLoader) fw3.n(f85.class.getClassLoader()));
        try {
            bundle.isEmpty();
            return bundle;
        } catch (RuntimeException e2) {
            nn2.d("Util", "Ignoring invalid bundle", e2);
            return null;
        }
    }

    public static boolean t0(fu3 fu3Var) {
        if (fu3Var == null || !fu3Var.p(1)) {
            return false;
        }
        fu3Var.pause();
        return true;
    }

    public static int u(byte[] bArr, int i2, int i3, int i4) {
        while (i2 < i3) {
            int iB = k65.b(bArr[i2]);
            i4 = v(iB & 15, v(iB >> 4, i4));
            i2++;
        }
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:20:0x002e A[RETURN] */
    public static boolean u0(fu3 fu3Var) {
        boolean z = false;
        if (fu3Var == null) {
            return false;
        }
        int playbackState = fu3Var.getPlaybackState();
        if (playbackState != 1 || !fu3Var.p(2)) {
            if (playbackState == 4 && fu3Var.p(4)) {
                fu3Var.e();
            }
            if (fu3Var.p(1)) {
                return z;
            }
            fu3Var.play();
            return true;
        }
        fu3Var.prepare();
        z = true;
        if (fu3Var.p(1)) {
            return z;
        }
        fu3Var.play();
        return true;
    }

    public static int v(int i2, int i3) {
        return (p[(i2 ^ ((i3 >> 12) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA] ^ ((i3 << 4) & 65535)) & 65535;
    }

    public static boolean v0(fu3 fu3Var, boolean z) {
        return e1(fu3Var, z) ? u0(fu3Var) : t0(fu3Var);
    }

    public static int w(byte[] bArr, int i2, int i3, int i4) {
        while (i2 < i3) {
            i4 = o[((i4 >>> 24) ^ (bArr[i2] & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA] ^ (i4 << 8);
            i2++;
        }
        return i4;
    }

    public static int w0(Uri uri) {
        int iX0;
        String scheme = uri.getScheme();
        if (scheme != null && (de.a("rtsp", scheme) || de.a("rtspt", scheme))) {
            return 3;
        }
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return 4;
        }
        int iLastIndexOf = lastPathSegment.lastIndexOf(46);
        if (iLastIndexOf >= 0 && (iX0 = x0(lastPathSegment.substring(iLastIndexOf + 1))) != 4) {
            return iX0;
        }
        Matcher matcher = k.matcher((CharSequence) fw3.n(uri.getPath()));
        if (!matcher.matches()) {
            return 4;
        }
        String strGroup = matcher.group(2);
        if (strGroup != null) {
            if (strGroup.contains("format=mpd-time-csf")) {
                return 0;
            }
            if (strGroup.contains("format=m3u8-aapl")) {
                return 2;
            }
        }
        return 1;
    }

    public static int x(byte[] bArr, int i2, int i3, int i4) {
        while (i2 < i3) {
            i4 = q[i4 ^ (bArr[i2] & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)];
            i2++;
        }
        return i4;
    }

    public static int x0(String str) {
        String strF = de.f(str);
        strF.getClass();
        switch (strF) {
            case "ism":
            case "isml":
                return 1;
            case "mpd":
                return 0;
            case "m3u8":
                return 2;
            default:
                return 4;
        }
    }

    public static Handler y(Looper looper, Handler$Callback handler$Callback) {
        return new Handler(looper, handler$Callback);
    }

    public static int y0(Uri uri, String str) {
        if (str == null) {
            return w0(uri);
        }
        switch (str) {
            case "application/x-mpegURL":
                return 2;
            case "application/vnd.ms-sstr+xml":
                return 1;
            case "application/dash+xml":
                return 0;
            case "application/x-rtsp":
                return 3;
            default:
                return 4;
        }
    }

    public static Handler z() {
        return A(null);
    }

    public static boolean z0(op3 op3Var, op3 op3Var2, Inflater inflater) {
        if (op3Var.a() == 0) {
            return false;
        }
        if (op3Var2.b() < op3Var.a()) {
            op3Var2.d(op3Var.a() * 2);
        }
        if (inflater == null) {
            inflater = new Inflater();
        }
        inflater.setInput(op3Var.f(), op3Var.g(), op3Var.a());
        int iInflate = 0;
        while (true) {
            try {
                iInflate += inflater.inflate(op3Var2.f(), iInflate, op3Var2.b() - iInflate);
                if (inflater.finished()) {
                    op3Var2.e0(iInflate);
                    inflater.reset();
                    return true;
                }
                if (!inflater.needsDictionary() && !inflater.needsInput()) {
                    if (iInflate == op3Var2.b()) {
                        op3Var2.d(op3Var2.b() * 2);
                    }
                }
                inflater.reset();
                return false;
            } catch (DataFormatException unused) {
                inflater.reset();
                return false;
            } catch (Throwable th) {
                inflater.reset();
                throw th;
            }
        }
    }

    public static void g1(Throwable th) throws Throwable {
        throw th;
    }

    public static Object h(Object obj) {
        return obj;
    }

    public static Object[] i(Object[] objArr) {
        return objArr;
    }
}
