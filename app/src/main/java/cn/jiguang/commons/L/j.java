package cn.jiguang.commons.L;

import android.media.MediaDrm;
import android.os.Build;
import android.os.Build$VERSION;
import android.os.SystemClock;
import android.provider.Settings$Secure;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import cn.jiguang.internal.JConstants;
import com.amap.api.services.core.AMapException;
import com.bluetrum.devicemanager.cmd.Command;
import defpackage.wt3;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map$Entry;
import java.util.TimeZone;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class j {
    private static long A;
    private static final byte[] a = {123, 98, 112, 68, 0, Command.COMMAND_VOICE_RECOGNITION, 110, Command.COMMAND_BASS_ENGINE};
    private static final byte[] c = {67, 84, 120, 124, Command.COMMAND_BASS_ENGINE};
    private static final String d;
    private static final String e;
    private static final String f;
    private static final String g;
    private static final String h;
    private static final String i;
    private static final String j;
    private static final String k;
    private static final String l;
    private static final String m;
    private static final String n;
    private static final String o;
    private static final String p;
    private static final String q;
    private static final String r;
    private static final String s;
    private static final String t;
    private static final String u;
    private static final String v;
    private static Map w;
    private static List x;
    private static List y;
    private static SimpleDateFormat z;

    static {
        String strC = n.c(new byte[]{Command.COMMAND_BASS_ENGINE});
        d = strC;
        String strC2 = n.c(new byte[]{62, 84, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 109, 105, 57, 117, 81, 84, 120});
        e = strC2;
        String strC3 = n.c(new byte[]{Command.INFO_BASS_ENGINE_VALUE, 83, 96, 123, 98, 116, 93, 15, 124, 124, 117});
        f = strC3;
        String strC4 = n.c(new byte[]{Command.INFO_BASS_ENGINE_VALUE, 83, 109, 103, 100, 112, 87, 69, Command.COMMAND_BASS_ENGINE, 109, 123, 100, 92, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 109, 109, 114});
        g = strC4;
        String strC5 = n.c(new byte[]{Command.COMMAND_BASS_ENGINE, 123, 98, 126, 66, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 126, 109, 57, 116, 93, 85, 117, 105, 98, 116, 84, 15, Command.COMMAND_LANGUAGE});
        h = strC5;
        String strC6 = n.c(new byte[]{62, 84, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 109, 105, 57, 100, 67, 69, 107});
        i = strC6;
        String strC7 = n.c(new byte[]{62, 93, 78, 109});
        j = strC7;
        String strC8 = n.c(new byte[]{Command.INFO_BASS_ENGINE_VALUE, 83, 96, 123, 98, 116, 93, 15, 120, 120, 102});
        k = strC8;
        String strC9 = n.c(new byte[]{62, 67, 89, 106, 124, 115, 124, Command.INFO_BASS_ENGINE_VALUE, 80, 107, 97, 96, Command.COMMAND_RECORD_STATE, 81, 80, 105});
        l = strC9;
        String strC10 = n.c(new byte[]{Command.INFO_BASS_ENGINE_VALUE, 83, 96, 123, 98, 116, 93, 15, 123, 97, 120});
        m = strC10;
        String strC11 = n.c(new byte[]{Command.INFO_BASS_ENGINE_VALUE, 83, 96, 123, 98, 116, 93, 15, 108, 123, 100});
        n = strC11;
        String strC12 = n.c(new byte[]{Command.INFO_BASS_ENGINE_VALUE, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 122, 107, 98});
        o = strC12;
        String strC13 = n.c(new byte[]{62, 84, 69, 111});
        p = strC13;
        String strC14 = n.c(new byte[]{Command.COMMAND_BASS_ENGINE, 107, 121, 127, 86, 73, 126});
        q = strC14;
        String strC15 = n.c(new byte[]{Command.INFO_BASS_ENGINE_VALUE, 68, 120, 124, 119});
        r = strC15;
        String strC16 = n.c(new byte[]{Command.COMMAND_DEVICE_INFO, 102, 99, 95, 68, 108, 107, 98});
        s = strC16;
        String strC17 = n.c(new byte[]{62, 67, 89, 106});
        t = strC17;
        String strC18 = n.c(new byte[]{Command.COMMAND_BASS_ENGINE, 123, 111, 98, 68, 69, 116, Command.COMMAND_DEVICE_INFO, 112, 126, 94, 84, 106});
        u = strC18;
        String strC19 = n.c(new byte[]{Command.INFO_BASS_ENGINE_VALUE, 83, 96, 123, 98, 116, 93, 15, 127, 122, 119, 124, 85, 87, 118, 122, 125});
        v = strC19;
        w = new HashMap();
        x = new ArrayList();
        y = new ArrayList();
        z = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSSSSSSSS Z");
        A = 31536000000L;
        w.put(strC, "p_root");
        w.put(strC2, "p_data");
        w.put(strC3, "p_etc");
        w.put(strC4, "p_emu");
        w.put(strC5, "p_emu0");
        w.put(strC6, "p_user");
        w.put(strC7, "p_mnt");
        w.put(strC8, "p_app");
        w.put(strC9, "p_papp");
        w.put(strC10, "p_bin");
        w.put(strC11, "p_usr");
        w.put(strC12, "p_acct");
        w.put(strC13, "p_dev");
        w.put(strC14, "p_con");
        w.put(strC15, "p_datas");
        w.put(strC16, "p_pro");
        w.put(strC17, "p_sys");
        w.put(strC18, "p_sfont");
        w.put(strC19, "p_fram");
        x.add(strC2);
        x.add(strC6);
        y.add(":00:00.");
    }

    private static String a(String str) {
        for (String str2 : aa.a(new String[]{n.c(c) + str}, 1)) {
            if (str2.startsWith("Access:")) {
                try {
                    String strTrim = str2.replace("Access:", "").trim();
                    Iterator it = y.iterator();
                    while (it.hasNext()) {
                        if (strTrim.contains((String) it.next())) {
                            return null;
                        }
                    }
                    if (Math.abs(z.parse(strTrim).getTime() - System.currentTimeMillis()) > A) {
                        return strTrim;
                    }
                } catch (Throwable unused) {
                    continue;
                }
            }
        }
        return null;
    }

    private static String c(String str) {
        List<String> listA = aa.a(new String[]{n.c(a) + str}, 1);
        StringBuilder sb = new StringBuilder();
        for (String str2 : listA) {
            if (str2.startsWith("Blocks")) {
                int iIndexOf = str2.indexOf("Blocks:");
                int iIndexOf2 = str2.indexOf("Free:");
                if (iIndexOf >= 0 && iIndexOf2 >= 0) {
                    sb.append(str2.substring(iIndexOf + 15, iIndexOf2));
                }
            }
            if (str2.contains("ID")) {
                int iIndexOf3 = str2.indexOf("ID:");
                int iIndexOf4 = str2.indexOf("Namelen:");
                if (iIndexOf3 >= 0 && iIndexOf4 >= 0) {
                    sb.append(str2.substring(iIndexOf3 + 3, iIndexOf4));
                }
            }
        }
        return sb.toString();
    }

    public static JSONArray d() {
        JSONArray jSONArray = new JSONArray();
        for (String str : Build.SUPPORTED_ABIS) {
            jSONArray.put(str);
        }
        return jSONArray;
    }

    public static String e() {
        try {
            String radioVersion = Build.getRadioVersion();
            if (!TextUtils.isEmpty(radioVersion)) {
                return radioVersion;
            }
            String strF = ad.f("gsm.version.baseband");
            if (!TextUtils.isEmpty(strF)) {
                return strF;
            }
            String[] strArr = {"ro.baseband", "ro.boot.baseband", "ro.radio.version", "ril.version"};
            for (int i2 = 0; i2 < 4; i2++) {
                String strF2 = ad.f(strArr[i2]);
                if (!TextUtils.isEmpty(strF2)) {
                    return strF2;
                }
            }
            List listA = aa.a(new String[]{"getprop", "gsm.version.baseband"}, 1);
            if (listA != null && !listA.isEmpty()) {
                String str = (String) listA.get(0);
                if (!TextUtils.isEmpty(str)) {
                    return str;
                }
            }
            cn.jiguang.commons.w.a.f("DeviceUtils", "Failed to get baseband information");
            return "";
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.c("DeviceUtils", "Error getting baseband: " + e2.getMessage());
            return "";
        }
    }

    public static String f() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/proc/sys/kernel/random/boot_id"));
            try {
                String line = bufferedReader.readLine();
                try {
                    bufferedReader.close();
                    return line;
                } catch (IOException unused) {
                    return line;
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused2) {
            return null;
        }
    }

    public static String g() {
        String str = Build.BRAND;
        return str != null ? str : "";
    }

    public static String h() {
        String str = Build.FINGERPRINT;
        return str != null ? str : "";
    }

    public static String i() {
        return String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime());
    }

    public static String j() {
        return String.valueOf(h.a().getResources().getConfiguration().fontScale);
    }

    public static String k() {
        Locale locale = h.a().getResources().getConfiguration().locale;
        return locale != null ? locale.toString() : "";
    }

    public static String l() {
        String str = Build.MANUFACTURER;
        return str != null ? str : "";
    }

    public static String m() throws Throwable {
        String string;
        String strG = "";
        MediaDrm mediaDrm = null;
        try {
            MediaDrm mediaDrm2 = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L));
            try {
                try {
                    byte[] propertyByteArray = mediaDrm2.getPropertyByteArray("deviceUniqueId");
                    if (propertyByteArray != null && propertyByteArray.length > 0) {
                        try {
                            strG = k.g(propertyByteArray);
                            if (TextUtils.isEmpty(strG)) {
                                StringBuilder sb = new StringBuilder();
                                for (byte b : propertyByteArray) {
                                    sb.append(String.format("%02x", Byte.valueOf(b)));
                                }
                                string = sb.toString();
                                strG = string;
                            }
                        } catch (Exception unused) {
                            StringBuilder sb2 = new StringBuilder();
                            for (byte b2 : propertyByteArray) {
                                sb2.append(String.format("%02x", Byte.valueOf(b2)));
                            }
                            string = sb2.toString();
                        }
                    }
                    mediaDrm2.close();
                } catch (Exception unused2) {
                    mediaDrm = mediaDrm2;
                    if (mediaDrm != null) {
                        mediaDrm.close();
                    }
                }
            } catch (Throwable th) {
                th = th;
                mediaDrm = mediaDrm2;
                if (mediaDrm != null) {
                    mediaDrm.close();
                }
                throw th;
            }
        } catch (Exception unused3) {
        } catch (Throwable th2) {
            th = th2;
        }
        return strG;
    }

    public static String n() {
        String str = Build.MODEL;
        return str != null ? str : "";
    }

    public static JSONObject o() {
        try {
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder();
            for (Map$Entry map$Entry : w.entrySet()) {
                String str = (String) map$Entry.getKey();
                String strC = c(str);
                String str2 = "";
                if (!x.contains(str)) {
                    str2 = "&" + a(str);
                }
                String str3 = strC + str2;
                sb.append(str3);
                jSONObject.put((String) map$Entry.getValue(), str3);
            }
            String strD = cn.jiguang.commons.p005g.n.a().d(wt3.ERROR_CODE_IO_BAD_HTTP_STATUS);
            sb.append(cn.jiguang.commons.p005g.n.a().d(1013));
            jSONObject.put("p_imei", strD);
            sb.append(strD);
            String strD2 = cn.jiguang.commons.p005g.n.a().d(1001);
            jSONObject.put("p_android_id", strD2);
            sb.append(strD2);
            String strD3 = cn.jiguang.commons.p005g.n.a().d(AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR);
            if (!TextUtils.isEmpty(strD3)) {
                jSONObject.put("p_oaid", strD3);
                sb.append(strD3);
            }
            jSONObject.put("new_cid_all", k.d(sb.toString()));
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String p() {
        String str = Build.PRODUCT;
        return str != null ? str : "";
    }

    public static String q() {
        return h.a().getResources().getDisplayMetrics().widthPixels + "*" + h.a().getResources().getDisplayMetrics().heightPixels;
    }

    public static String r() {
        String strL = l();
        if (TextUtils.isEmpty(strL)) {
            return "";
        }
        String lowerCase = strL.toLowerCase();
        if (lowerCase.contains("huawei")) {
            String strF = ad.f("hw_sc.build.platform.version");
            if (TextUtils.isEmpty(strF)) {
                return ad.f("ro.build.version.emui");
            }
            return "harmony_os_" + strF;
        }
        if (lowerCase.contains("honor")) {
            return ad.f("ro.build.display.id");
        }
        if (lowerCase.contains("xiaomi") || lowerCase.contains("blackshark")) {
            return ad.f("ro.miui.ui.version.name");
        }
        if (lowerCase.contains("meizu")) {
            return ad.f("ro.build.display.id");
        }
        if (lowerCase.contains("oppo") || lowerCase.contains("realme")) {
            String strF2 = ad.f("ro.build.version.oplusrom");
            return !TextUtils.isEmpty(strF2) ? strF2 : ad.f("ro.build.version.opporom");
        }
        if (lowerCase.contains("vivo")) {
            return ad.f("ro.vivo.os.build.display.id");
        }
        if (lowerCase.contains("oneplus")) {
            return ad.f("ro.rom.version");
        }
        return null;
    }

    public static String s() {
        DisplayMetrics displayMetrics = h.a().getResources().getDisplayMetrics();
        return String.format(Locale.ENGLISH, "%.1f", Double.valueOf(Math.sqrt(Math.pow(displayMetrics.widthPixels / displayMetrics.xdpi, 2.0d) + Math.pow(displayMetrics.heightPixels / displayMetrics.ydpi, 2.0d))));
    }

    public static String t() {
        StringBuilder sb;
        long rawOffset = ((long) TimeZone.getDefault().getRawOffset()) / JConstants.HOUR;
        if (rawOffset > 0) {
            sb = new StringBuilder("+");
        } else {
            sb = rawOffset < 0 ? new StringBuilder("-") : new StringBuilder("");
        }
        sb.append(rawOffset);
        return sb.toString().replace("--", "-");
    }

    public static String a() {
        String string = Settings$Secure.getString(h.a().getContentResolver(), "android_id");
        return string != null ? string : "";
    }

    public static String c() {
        String str = Build$VERSION.RELEASE;
        return str != null ? str : "";
    }
}
