package cn.jiguang.commons.L;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Build$VERSION;
import android.provider.Settings$Global;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import cn.jpush.android.service.WakedResultReceiver;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.services.core.AMapException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class i {
    private static final String[] a = {"vendor.display.foldable", "sys.foldphone.status"};
    private static final String[] c = {"ro.vivo.device.type"};
    private static final String[] d = {"ro.mi.os.flavor"};
    private static final String[] e = {"ro.config.fold_disp"};
    private static final String[] f = {"ro.boot.foldable_state"};
    private static final String[] g = {"ro.vendor.foldable_state", "sys.foldable.state", "vendor.foldable.state", "ro.vendor.vivo.hardware.display.xdr:foldable"};
    private static final String[] h = {"hw_sc.build.os.phonetype"};
    private static final String[] i = {"ro.config.hw_fold_disp"};
    private static final String[] j = {"dev.mnt.blk.data", "dev.mnt.blk.odm", "dev.mnt.blk.product", "dev.mnt.blk.vendor", "dev.mnt.blk.system_ext"};
    private static final String[] k = {"fold", "flip", "foldable", "duo", "mate x", "galaxy z", "galaxy fold", "galaxy flip", "pixel fold", "oppo find n", "xiaomi mix fold", "vivo x fold"};
    private static final String[] l = {"sm-f", "sm-g"};
    private static final String[] m = {"tab", "pad", "tablet", "mediapad", "sm-t", "lenovo tab"};
    private static final String[] n = {"car", "auto", "automotive", "vehicle", "drive"};
    private static final String[] o = {"watch", "wear", "gear", "wrist", "smartwatch"};
    private static final String[] p = {"tv", "androidtv", "television", "settop", "stb", "settopbox", "leanback", "mi box", "nexus player"};
    private static final String[] q = {"vr", "virtualreality", "daydream", "oculus", "gearvr", "cardboard", "pico"};
    private static final String[] r = {"embedded", "industrial", "medical", "panel", "hmi", "kiosk"};
    private static final String[] s = {"iot", "sbc", "rpi", "raspberry", "beaglebone", "orangepi", "nanopi"};

    private static JSONObject a() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            String strA = a(k());
            String strA2 = a(j());
            String str2 = Build.DEVICE;
            if (str2 == null) {
                str2 = "";
            }
            String strA3 = a(str2);
            String str3 = Build.BOARD;
            String strA4 = a(str3 != null ? str3 : "");
            String strI = i();
            if (!TextUtils.isEmpty(strA4)) {
                jSONObject.put("b", strA4);
            }
            cn.jiguang.commons.w.a.a("DeviceTypeUtils", "build property check - product:" + strA + ", model:" + strA2 + ", device:" + strA3 + ", board:" + strA4 + ", manufacturer:" + strI);
            StringBuilder sb = new StringBuilder();
            sb.append(strA);
            sb.append(" ");
            sb.append(strA2);
            sb.append(" ");
            sb.append(strA3);
            sb.append(" ");
            sb.append(strA4);
            String string = sb.toString();
            if (!a(jSONObject, strA, strA2, strA3, strA4, string, n, 3) && !a(jSONObject, strA, strA2, strA3, strA4, string, o, 2) && !a(jSONObject, strA, strA2, strA3, strA4, string, p, 4) && !a(jSONObject, strA, strA2, strA3, strA4, string, q, 7) && !a(jSONObject, strA, strA2, strA3, strA4, string, r, 9) && !a(jSONObject, strA, strA2, strA3, strA4, string, s, 8) && !a(jSONObject, strA, strA2, strA3, strA4, string, m, 1)) {
                if (a(strA2, strA, strI)) {
                    jSONObject.put("result", 1);
                    cn.jiguang.commons.w.a.a("DeviceTypeUtils", "build property detected as tablet by known model");
                    return jSONObject;
                }
                if (!TextUtils.isEmpty(strI) && strI.contains("xiaomi") && !TextUtils.isEmpty(strA2) && strA2.matches("^[0-9]+.*")) {
                    cn.jiguang.commons.w.a.a("DeviceTypeUtils", "build property: xiaomi device with numeric model pattern, but cannot confirm without additional evidence");
                }
                Context contextA = h.a();
                if (contextA != null) {
                    try {
                        if (!contextA.getPackageManager().hasSystemFeature("android.hardware.telephony")) {
                            str = "build property: no telephony feature, no result set";
                        } else {
                            if (!a(contextA.getResources().getConfiguration())) {
                                jSONObject.put("result", 0);
                                cn.jiguang.commons.w.a.a("DeviceTypeUtils", "build property detected as phone by telephony + small screen");
                                return jSONObject;
                            }
                            str = "build property: has telephony but tablet size, no result set";
                        }
                        cn.jiguang.commons.w.a.a("DeviceTypeUtils", str);
                    } catch (Throwable th) {
                        cn.jiguang.commons.w.a.f("DeviceTypeUtils", "build property check telephony err: " + th.getMessage());
                    }
                } else {
                    cn.jiguang.commons.w.a.a("DeviceTypeUtils", "build property: context is null, no result set");
                }
                if (!jSONObject.has("result")) {
                    cn.jiguang.commons.w.a.a("DeviceTypeUtils", "build property: no keywords matched, result unknown");
                }
            }
        } catch (JSONException e2) {
            cn.jiguang.commons.w.a.f("DeviceTypeUtils", "collect build property raw data err: " + e2.getMessage());
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b1 A[Catch: JSONException -> 0x0037, TryCatch #0 {JSONException -> 0x0037, blocks: (B:3:0x000c, B:5:0x0031, B:9:0x003c, B:11:0x0043, B:12:0x004d, B:31:0x00b1, B:35:0x00c0, B:37:0x00c6, B:38:0x00cb, B:42:0x00db, B:44:0x00e3, B:47:0x00ea, B:48:0x00ed, B:50:0x00f6, B:52:0x00fb, B:54:0x0100, B:56:0x0108, B:58:0x0111, B:59:0x0115, B:60:0x0118, B:72:0x014d, B:30:0x009e, B:62:0x011f, B:67:0x013d, B:69:0x0146, B:15:0x0061, B:17:0x0067, B:19:0x0077, B:21:0x0084, B:26:0x008f, B:28:0x0098), top: B:76:0x000c, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c6 A[Catch: JSONException -> 0x0037, TryCatch #0 {JSONException -> 0x0037, blocks: (B:3:0x000c, B:5:0x0031, B:9:0x003c, B:11:0x0043, B:12:0x004d, B:31:0x00b1, B:35:0x00c0, B:37:0x00c6, B:38:0x00cb, B:42:0x00db, B:44:0x00e3, B:47:0x00ea, B:48:0x00ed, B:50:0x00f6, B:52:0x00fb, B:54:0x0100, B:56:0x0108, B:58:0x0111, B:59:0x0115, B:60:0x0118, B:72:0x014d, B:30:0x009e, B:62:0x011f, B:67:0x013d, B:69:0x0146, B:15:0x0061, B:17:0x0067, B:19:0x0077, B:21:0x0084, B:26:0x008f, B:28:0x0098), top: B:76:0x000c, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3 A[Catch: JSONException -> 0x0037, TryCatch #0 {JSONException -> 0x0037, blocks: (B:3:0x000c, B:5:0x0031, B:9:0x003c, B:11:0x0043, B:12:0x004d, B:31:0x00b1, B:35:0x00c0, B:37:0x00c6, B:38:0x00cb, B:42:0x00db, B:44:0x00e3, B:47:0x00ea, B:48:0x00ed, B:50:0x00f6, B:52:0x00fb, B:54:0x0100, B:56:0x0108, B:58:0x0111, B:59:0x0115, B:60:0x0118, B:72:0x014d, B:30:0x009e, B:62:0x011f, B:67:0x013d, B:69:0x0146, B:15:0x0061, B:17:0x0067, B:19:0x0077, B:21:0x0084, B:26:0x008f, B:28:0x0098), top: B:76:0x000c, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f6 A[Catch: JSONException -> 0x0037, EDGE_INSN: B:50:0x00f6->B:51:0x00f9 BREAK  A[LOOP:0: B:40:0x00d7->B:47:0x00ea], TryCatch #0 {JSONException -> 0x0037, blocks: (B:3:0x000c, B:5:0x0031, B:9:0x003c, B:11:0x0043, B:12:0x004d, B:31:0x00b1, B:35:0x00c0, B:37:0x00c6, B:38:0x00cb, B:42:0x00db, B:44:0x00e3, B:47:0x00ea, B:48:0x00ed, B:50:0x00f6, B:52:0x00fb, B:54:0x0100, B:56:0x0108, B:58:0x0111, B:59:0x0115, B:60:0x0118, B:72:0x014d, B:30:0x009e, B:62:0x011f, B:67:0x013d, B:69:0x0146, B:15:0x0061, B:17:0x0067, B:19:0x0077, B:21:0x0084, B:26:0x008f, B:28:0x0098), top: B:76:0x000c, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fb A[Catch: JSONException -> 0x0037, TryCatch #0 {JSONException -> 0x0037, blocks: (B:3:0x000c, B:5:0x0031, B:9:0x003c, B:11:0x0043, B:12:0x004d, B:31:0x00b1, B:35:0x00c0, B:37:0x00c6, B:38:0x00cb, B:42:0x00db, B:44:0x00e3, B:47:0x00ea, B:48:0x00ed, B:50:0x00f6, B:52:0x00fb, B:54:0x0100, B:56:0x0108, B:58:0x0111, B:59:0x0115, B:60:0x0118, B:72:0x014d, B:30:0x009e, B:62:0x011f, B:67:0x013d, B:69:0x0146, B:15:0x0061, B:17:0x0067, B:19:0x0077, B:21:0x0084, B:26:0x008f, B:28:0x0098), top: B:76:0x000c, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0100 A[Catch: JSONException -> 0x0037, TryCatch #0 {JSONException -> 0x0037, blocks: (B:3:0x000c, B:5:0x0031, B:9:0x003c, B:11:0x0043, B:12:0x004d, B:31:0x00b1, B:35:0x00c0, B:37:0x00c6, B:38:0x00cb, B:42:0x00db, B:44:0x00e3, B:47:0x00ea, B:48:0x00ed, B:50:0x00f6, B:52:0x00fb, B:54:0x0100, B:56:0x0108, B:58:0x0111, B:59:0x0115, B:60:0x0118, B:72:0x014d, B:30:0x009e, B:62:0x011f, B:67:0x013d, B:69:0x0146, B:15:0x0061, B:17:0x0067, B:19:0x0077, B:21:0x0084, B:26:0x008f, B:28:0x0098), top: B:76:0x000c, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0111 A[Catch: JSONException -> 0x0037, EDGE_INSN: B:58:0x0111->B:60:0x0118 BREAK  A[LOOP:1: B:53:0x00fe->B:59:0x0115], TryCatch #0 {JSONException -> 0x0037, blocks: (B:3:0x000c, B:5:0x0031, B:9:0x003c, B:11:0x0043, B:12:0x004d, B:31:0x00b1, B:35:0x00c0, B:37:0x00c6, B:38:0x00cb, B:42:0x00db, B:44:0x00e3, B:47:0x00ea, B:48:0x00ed, B:50:0x00f6, B:52:0x00fb, B:54:0x0100, B:56:0x0108, B:58:0x0111, B:59:0x0115, B:60:0x0118, B:72:0x014d, B:30:0x009e, B:62:0x011f, B:67:0x013d, B:69:0x0146, B:15:0x0061, B:17:0x0067, B:19:0x0077, B:21:0x0084, B:26:0x008f, B:28:0x0098), top: B:76:0x000c, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0115 A[Catch: JSONException -> 0x0037, LOOP:1: B:53:0x00fe->B:59:0x0115, LOOP_END, TryCatch #0 {JSONException -> 0x0037, blocks: (B:3:0x000c, B:5:0x0031, B:9:0x003c, B:11:0x0043, B:12:0x004d, B:31:0x00b1, B:35:0x00c0, B:37:0x00c6, B:38:0x00cb, B:42:0x00db, B:44:0x00e3, B:47:0x00ea, B:48:0x00ed, B:50:0x00f6, B:52:0x00fb, B:54:0x0100, B:56:0x0108, B:58:0x0111, B:59:0x0115, B:60:0x0118, B:72:0x014d, B:30:0x009e, B:62:0x011f, B:67:0x013d, B:69:0x0146, B:15:0x0061, B:17:0x0067, B:19:0x0077, B:21:0x0084, B:26:0x008f, B:28:0x0098), top: B:76:0x000c, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0138  */
    /* JADX WARN: Code duplicated, block: B:66:0x013b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x0146 A[Catch: all -> 0x014c, TRY_LEAVE, TryCatch #1 {all -> 0x014c, blocks: (B:62:0x011f, B:67:0x013d, B:69:0x0146), top: B:77:0x011f, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x011f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00ed A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x00fb, please report this as an issue */
    private static JSONObject c() {
        String str;
        String lowerCase;
        String lowerCase2;
        int i2;
        int i3;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("det", false);
            String strI = i();
            boolean zEquals = "vivo".equals(strI);
            boolean zContains = strI.contains("huawei");
            boolean zContains2 = strI.contains("samsung");
            boolean zContains3 = strI.contains("xiaomi");
            Context contextA = h.a();
            if (zEquals) {
                f(jSONObject, c);
            }
            if (zContains3) {
                e(jSONObject, d);
            }
            if (zContains) {
                c(jSONObject, h);
                h(jSONObject, i);
            }
            d(jSONObject, a);
            a(jSONObject, e);
            g(jSONObject, f);
            if (contextA != null) {
                try {
                    if (Build$VERSION.SDK_INT >= 31) {
                        String string = Settings$Global.getString(contextA.getContentResolver(), "device_folded");
                        if (TextUtils.isEmpty(string)) {
                            String strJ = j();
                            str = Build.DEVICE;
                            if (!TextUtils.isEmpty(str)) {
                                str = "";
                            }
                            if (!TextUtils.isEmpty(str)) {
                                jSONObject.put("bd", str);
                            }
                            lowerCase = strJ.toLowerCase();
                            lowerCase2 = str.toLowerCase();
                            while (true) {
                                if (lowerCase.contains(str)) {
                                }
                                jSONObject.put("det", true);
                                if (jSONObject.has("m")) {
                                    jSONObject.put("m", "keyword");
                                    break;
                                }
                                break;
                                if (zContains2) {
                                    for (String str2 : l) {
                                        if (lowerCase.startsWith(str2)) {
                                            jSONObject.put("det", true);
                                            if (jSONObject.has("m")) {
                                                jSONObject.put("m", "keyword");
                                                break;
                                            }
                                            break;
                                        }
                                    }
                                }
                                a(jSONObject, g, zEquals);
                                if (contextA != null) {
                                    i3 = contextA.getResources().getConfiguration().screenLayout & 15;
                                    boolean zHasSystemFeature = contextA.getPackageManager().hasSystemFeature("android.software.freeform_window_management");
                                    if (i3 != 3) {
                                        jSONObject.put("det", true);
                                        if (!jSONObject.has("m")) {
                                            jSONObject.put("m", "multiwindow");
                                        }
                                    } else {
                                        jSONObject.put("det", true);
                                        if (!jSONObject.has("m")) {
                                            jSONObject.put("m", "multiwindow");
                                        }
                                    }
                                }
                            }
                        } else {
                            jSONObject.put("folded", string);
                            if (WakedResultReceiver.CONTEXT_KEY.equals(string) || "true".equals(string)) {
                                jSONObject.put("det", true);
                                if (jSONObject.has("m")) {
                                    String strJ2 = j();
                                    str = Build.DEVICE;
                                    if (!TextUtils.isEmpty(str)) {
                                        str = "";
                                    }
                                    if (!TextUtils.isEmpty(str)) {
                                        jSONObject.put("bd", str);
                                    }
                                    lowerCase = strJ2.toLowerCase();
                                    lowerCase2 = str.toLowerCase();
                                    while (true) {
                                        if (lowerCase.contains(str)) {
                                        }
                                        jSONObject.put("det", true);
                                        if (jSONObject.has("m")) {
                                            break;
                                        }
                                        jSONObject.put("m", "keyword");
                                        break;
                                        if (zContains2) {
                                            while (i < r8) {
                                                if (lowerCase.startsWith(str2)) {
                                                    jSONObject.put("det", true);
                                                    if (jSONObject.has("m")) {
                                                        break;
                                                    }
                                                    jSONObject.put("m", "keyword");
                                                    break;
                                                }
                                            }
                                        }
                                        a(jSONObject, g, zEquals);
                                        if (contextA != null) {
                                            i3 = contextA.getResources().getConfiguration().screenLayout & 15;
                                            boolean zHasSystemFeature2 = contextA.getPackageManager().hasSystemFeature("android.software.freeform_window_management");
                                            if (i3 != 3) {
                                                jSONObject.put("det", true);
                                                if (!jSONObject.has("m")) {
                                                    jSONObject.put("m", "multiwindow");
                                                }
                                            } else {
                                                jSONObject.put("det", true);
                                                if (!jSONObject.has("m")) {
                                                    jSONObject.put("m", "multiwindow");
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    jSONObject.put("m", "settings");
                                    String strJ3 = j();
                                    str = Build.DEVICE;
                                    if (!TextUtils.isEmpty(str)) {
                                        str = "";
                                    }
                                    if (!TextUtils.isEmpty(str)) {
                                        jSONObject.put("bd", str);
                                    }
                                    lowerCase = strJ3.toLowerCase();
                                    lowerCase2 = str.toLowerCase();
                                    for (String str3 : k) {
                                        i2 = (lowerCase.contains(str3) || lowerCase2.contains(str3)) ? 0 : i2 + 1;
                                        jSONObject.put("det", true);
                                        if (jSONObject.has("m")) {
                                            break;
                                        }
                                        jSONObject.put("m", "keyword");
                                        break;
                                    }
                                    if (zContains2) {
                                        while (i < r8) {
                                            if (lowerCase.startsWith(str2)) {
                                                jSONObject.put("det", true);
                                                if (jSONObject.has("m")) {
                                                    break;
                                                }
                                                jSONObject.put("m", "keyword");
                                                break;
                                            }
                                        }
                                    }
                                    a(jSONObject, g, zEquals);
                                    if (contextA != null) {
                                        try {
                                            i3 = contextA.getResources().getConfiguration().screenLayout & 15;
                                            boolean zHasSystemFeature3 = contextA.getPackageManager().hasSystemFeature("android.software.freeform_window_management");
                                            if ((i3 != 3 || i3 == 4) && zHasSystemFeature3) {
                                                jSONObject.put("det", true);
                                                if (!jSONObject.has("m")) {
                                                    jSONObject.put("m", "multiwindow");
                                                }
                                            }
                                        } catch (Throwable th) {
                                            cn.jiguang.commons.w.a.f("DeviceTypeUtils", "check screen config for foldable err: " + th.getMessage());
                                        }
                                    }
                                }
                            } else {
                                String strJ4 = j();
                                str = Build.DEVICE;
                                if (!TextUtils.isEmpty(str)) {
                                    str = "";
                                }
                                if (!TextUtils.isEmpty(str)) {
                                    jSONObject.put("bd", str);
                                }
                                lowerCase = strJ4.toLowerCase();
                                lowerCase2 = str.toLowerCase();
                                while (true) {
                                    if (lowerCase.contains(str3)) {
                                    }
                                    jSONObject.put("det", true);
                                    if (jSONObject.has("m")) {
                                        break;
                                    }
                                    jSONObject.put("m", "keyword");
                                    break;
                                    if (zContains2) {
                                        while (i < r8) {
                                            if (lowerCase.startsWith(str2)) {
                                                jSONObject.put("det", true);
                                                if (jSONObject.has("m")) {
                                                    break;
                                                }
                                                jSONObject.put("m", "keyword");
                                                break;
                                            }
                                        }
                                    }
                                    a(jSONObject, g, zEquals);
                                    if (contextA != null) {
                                        i3 = contextA.getResources().getConfiguration().screenLayout & 15;
                                        boolean zHasSystemFeature4 = contextA.getPackageManager().hasSystemFeature("android.software.freeform_window_management");
                                        if (i3 != 3) {
                                            jSONObject.put("det", true);
                                            if (!jSONObject.has("m")) {
                                                jSONObject.put("m", "multiwindow");
                                            }
                                        } else {
                                            jSONObject.put("det", true);
                                            if (!jSONObject.has("m")) {
                                                jSONObject.put("m", "multiwindow");
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        String strJ5 = j();
                        str = Build.DEVICE;
                        if (!TextUtils.isEmpty(str)) {
                            str = "";
                        }
                        if (!TextUtils.isEmpty(str)) {
                            jSONObject.put("bd", str);
                        }
                        lowerCase = strJ5.toLowerCase();
                        lowerCase2 = str.toLowerCase();
                        while (true) {
                            if (lowerCase.contains(str3)) {
                            }
                            jSONObject.put("det", true);
                            if (jSONObject.has("m")) {
                                break;
                            }
                            jSONObject.put("m", "keyword");
                            break;
                            if (zContains2) {
                                while (i < r8) {
                                    if (lowerCase.startsWith(str2)) {
                                        jSONObject.put("det", true);
                                        if (jSONObject.has("m")) {
                                            break;
                                        }
                                        jSONObject.put("m", "keyword");
                                        break;
                                    }
                                }
                            }
                            a(jSONObject, g, zEquals);
                            if (contextA != null) {
                                i3 = contextA.getResources().getConfiguration().screenLayout & 15;
                                boolean zHasSystemFeature5 = contextA.getPackageManager().hasSystemFeature("android.software.freeform_window_management");
                                if (i3 != 3) {
                                    jSONObject.put("det", true);
                                    if (!jSONObject.has("m")) {
                                        jSONObject.put("m", "multiwindow");
                                    }
                                } else {
                                    jSONObject.put("det", true);
                                    if (!jSONObject.has("m")) {
                                        jSONObject.put("m", "multiwindow");
                                    }
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    cn.jiguang.commons.w.a.f("DeviceTypeUtils", "get device_folded setting err: " + th2.getMessage());
                }
            } else {
                String strJ6 = j();
                str = Build.DEVICE;
                if (!TextUtils.isEmpty(str)) {
                    str = "";
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("bd", str);
                }
                lowerCase = strJ6.toLowerCase();
                lowerCase2 = str.toLowerCase();
                while (true) {
                    if (lowerCase.contains(str3)) {
                    }
                    jSONObject.put("det", true);
                    if (jSONObject.has("m")) {
                        break;
                    }
                    jSONObject.put("m", "keyword");
                    break;
                    if (zContains2) {
                        while (i < r8) {
                            if (lowerCase.startsWith(str2)) {
                                jSONObject.put("det", true);
                                if (jSONObject.has("m")) {
                                    break;
                                }
                                jSONObject.put("m", "keyword");
                                break;
                            }
                        }
                    }
                    a(jSONObject, g, zEquals);
                    if (contextA != null) {
                        i3 = contextA.getResources().getConfiguration().screenLayout & 15;
                        boolean zHasSystemFeature6 = contextA.getPackageManager().hasSystemFeature("android.software.freeform_window_management");
                        if (i3 != 3) {
                            jSONObject.put("det", true);
                            if (!jSONObject.has("m")) {
                                jSONObject.put("m", "multiwindow");
                            }
                        } else {
                            jSONObject.put("det", true);
                            if (!jSONObject.has("m")) {
                                jSONObject.put("m", "multiwindow");
                            }
                        }
                    }
                }
            }
        } catch (JSONException e2) {
            cn.jiguang.commons.w.a.f("DeviceTypeUtils", "collect foldable raw data err: " + e2.getMessage());
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0086  */
    private static JSONObject d() {
        float fSqrt;
        int i2;
        JSONObject jSONObject = new JSONObject();
        try {
            Context contextA = h.a();
            if (contextA == null) {
                return jSONObject;
            }
            Resources resources = contextA.getResources();
            Configuration configuration = resources.getConfiguration();
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            int i3 = configuration.screenLayout & 15;
            jSONObject.put("size_m", i3);
            int i4 = configuration.smallestScreenWidthDp;
            jSONObject.put("sw_dp", i4);
            float f2 = displayMetrics.xdpi;
            if (f2 > BitmapDescriptorFactory.HUE_RED) {
                float f3 = displayMetrics.ydpi;
                if (f3 > BitmapDescriptorFactory.HUE_RED) {
                    float f4 = displayMetrics.widthPixels / f2;
                    float f5 = displayMetrics.heightPixels / f3;
                    fSqrt = (float) Math.sqrt((f4 * f4) + (f5 * f5));
                    jSONObject.put("diag", fSqrt);
                } else {
                    fSqrt = 0.0f;
                }
            } else {
                fSqrt = 0.0f;
            }
            int i5 = 0;
            if (i4 >= 600) {
                i2 = 1;
            } else {
                i2 = i4 >= 480 ? 0 : -1;
            }
            if (i2 == -1 && fSqrt > BitmapDescriptorFactory.HUE_RED) {
                if (fSqrt >= 7.0f) {
                    i2 = 1;
                } else if (fSqrt >= 5.5f) {
                    i2 = 0;
                }
            }
            if (i2 != -1) {
                i5 = i2;
            } else if (i3 == 3 || i3 == 4) {
                i5 = 1;
            } else if (i3 != 1 && i3 != 2) {
                i5 = i2;
            }
            jSONObject.put("result", i5);
            return jSONObject;
        } catch (JSONException e2) {
            cn.jiguang.commons.w.a.f("DeviceTypeUtils", "collect screen raw data err: " + e2.getMessage());
            return jSONObject;
        }
    }

    private static JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("p_det", false);
            jSONObject.put("t_det", false);
            for (String str : j) {
                String strF = ad.f(str);
                if (!TextUtils.isEmpty(strF)) {
                    if (strF.startsWith("dm-") || strF.startsWith("sdc") || strF.startsWith("sda")) {
                        jSONObject.put("p_det", true);
                    }
                    if (strF.startsWith("mmcblk0p")) {
                        jSONObject.put("t_det", true);
                    }
                }
            }
            return jSONObject;
        } catch (JSONException e2) {
            cn.jiguang.commons.w.a.f("DeviceTypeUtils", "collect storage raw data err: " + e2.getMessage());
            return jSONObject;
        }
    }

    private static JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            Context contextA = h.a();
            if (contextA == null) {
                return jSONObject;
            }
            PackageManager packageManager = contextA.getPackageManager();
            Resources resources = contextA.getResources();
            boolean zHasSystemFeature = packageManager.hasSystemFeature("android.hardware.telephony");
            boolean zA = a(resources.getConfiguration());
            boolean zA2 = a(packageManager, "android.hardware.type.automotive");
            boolean zA3 = a(packageManager, "android.hardware.type.watch");
            boolean zA4 = a(packageManager, "android.hardware.type.television");
            boolean zA5 = a(packageManager, "android.hardware.type.embedded");
            boolean zA6 = a(packageManager, "android.software.vr.mode");
            boolean zA7 = a(packageManager, "android.hardware.type.pc");
            boolean zA8 = a(packageManager, "android.hardware.vr.high_performance");
            jSONObject.put("tel", zHasSystemFeature);
            jSONObject.put("lg_s", zA);
            if (zA2) {
                jSONObject.put("auto", true);
            }
            if (zA3) {
                jSONObject.put("watch", true);
            }
            if (zA4) {
                jSONObject.put("tv", true);
            }
            if (zA6 || zA8) {
                jSONObject.put("vr", true);
            }
            if (zA7) {
                jSONObject.put("desk", true);
            }
            if (zA5) {
                jSONObject.put("emb", true);
            }
            if (zA2) {
                jSONObject.put("result", 3);
                return jSONObject;
            }
            if (zA3) {
                jSONObject.put("result", 2);
                return jSONObject;
            }
            if (!zA6 && !zA8) {
                if (zA4) {
                    jSONObject.put("result", 4);
                    return jSONObject;
                }
                if (zA5) {
                    jSONObject.put("result", 9);
                    return jSONObject;
                }
                if (zA7) {
                    jSONObject.put("result", 6);
                    return jSONObject;
                }
                if (zHasSystemFeature) {
                    if (!zA) {
                        jSONObject.put("result", 0);
                        return jSONObject;
                    }
                } else if (zA) {
                    jSONObject.put("result", 1);
                    return jSONObject;
                }
                jSONObject.put("result", -1);
                return jSONObject;
            }
            jSONObject.put("result", 7);
            return jSONObject;
        } catch (JSONException e2) {
            cn.jiguang.commons.w.a.f("DeviceTypeUtils", "collect system feature raw data err: " + e2.getMessage());
            return jSONObject;
        }
    }

    private static JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            Context contextA = h.a();
            if (contextA == null) {
                return jSONObject;
            }
            int i2 = contextA.getResources().getConfiguration().uiMode & 15;
            jSONObject.put("ui_t", i2);
            int i3 = 3;
            if (i2 != 3) {
                i3 = 4;
                if (i2 != 4) {
                    i3 = 5;
                    if (i2 != 5) {
                        if (i2 != 6) {
                            i3 = 7;
                            if (i2 != 7) {
                                i3 = -1;
                            }
                        } else {
                            i3 = 2;
                        }
                    }
                }
            }
            jSONObject.put("result", i3);
            return jSONObject;
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("DeviceTypeUtils", "collect ui mode raw data err: " + th.getMessage());
            return jSONObject;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x007f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0086  */
    /* JADX WARN: Code duplicated, block: B:18:0x009a  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:32:0x0120  */
    public static JSONObject h() {
        int iOptInt;
        boolean zOptBoolean;
        boolean zOptBoolean2;
        int iOptInt2;
        boolean z;
        String str;
        cn.jiguang.commons.w.a.a("DeviceTypeUtils", "start detect device type");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectF = f();
        a(jSONObject, "sf", jSONObjectF);
        int iOptInt3 = jSONObjectF.optInt("result", -1);
        if (iOptInt3 != -1) {
            cn.jiguang.commons.w.a.a("DeviceTypeUtils", "detected by system feature: " + a(iOptInt3));
        }
        JSONObject jSONObjectC = c();
        a(jSONObject, "fold", jSONObjectC);
        boolean zOptBoolean3 = jSONObjectC.optBoolean("det", false);
        boolean zOptBoolean4 = jSONObjectC.optBoolean("mw_c", false);
        if (!zOptBoolean3) {
            str = zOptBoolean4 ? "detected foldable candidate (large screen + multiwindow)" : "detected as foldable phone";
            JSONObject jSONObjectA = a();
            a(jSONObject, "bp", jSONObjectA);
            iOptInt = jSONObjectA.optInt("result", -1);
            a("build property", iOptInt);
            JSONObject jSONObjectE = e();
            a(jSONObject, "stor", jSONObjectE);
            zOptBoolean = jSONObjectE.optBoolean("p_det", false);
            zOptBoolean2 = jSONObjectE.optBoolean("t_det", false);
            if (zOptBoolean) {
                cn.jiguang.commons.w.a.a("DeviceTypeUtils", "detected as phone by storage mount");
            }
            if (zOptBoolean2) {
                cn.jiguang.commons.w.a.a("DeviceTypeUtils", "detected as tablet by storage mount");
            }
            JSONObject jSONObjectD = d();
            a(jSONObject, "scr", jSONObjectD);
            iOptInt2 = jSONObjectD.optInt("result", -1);
            if (iOptInt2 == 0) {
                cn.jiguang.commons.w.a.a("DeviceTypeUtils", "detected as phone by screen size");
            }
            if (iOptInt2 == 1) {
                a(jSONObjectC, zOptBoolean3, iOptInt2);
                zOptBoolean3 = jSONObjectC.optBoolean("det", false);
                cn.jiguang.commons.w.a.a("DeviceTypeUtils", "detected as tablet by screen size");
            }
            JSONObject jSONObjectG = g();
            a(jSONObject, "ui", jSONObjectG);
            int iOptInt4 = jSONObjectG.optInt("result", -1);
            a("ui mode", iOptInt4);
            if (iOptInt == 1 && iOptInt2 == -1) {
                cn.jiguang.commons.w.a.a("DeviceTypeUtils", "enhanced screen result by build property");
                iOptInt2 = 1;
            }
            cn.jiguang.commons.w.a.a("DeviceTypeUtils", "=== detection summary ===");
            cn.jiguang.commons.w.a.a("DeviceTypeUtils", "system_feature:" + iOptInt3 + ", foldable:" + zOptBoolean3 + ", build_property:" + iOptInt + ", phone_storage:" + zOptBoolean + ", tablet_storage:" + zOptBoolean2 + ", screen:" + iOptInt2 + ", ui_mode:" + iOptInt4);
            if (zOptBoolean3 && zOptBoolean4 && iOptInt2 == 1) {
                cn.jiguang.commons.w.a.a("DeviceTypeUtils", "enhanced foldable detection: multiwindow candidate + tablet screen");
                z = true;
            } else {
                z = zOptBoolean3;
            }
            i$a i_aA = a(iOptInt3, iOptInt4, z, iOptInt2, iOptInt, zOptBoolean, zOptBoolean2);
            cn.jiguang.commons.w.a.a("DeviceTypeUtils", "final result: " + a(i_aA.a) + " (" + i_aA.c + ")");
            return a(i_aA.a, i_aA.b, jSONObject);
        }
        cn.jiguang.commons.w.a.a("DeviceTypeUtils", str);
        JSONObject jSONObjectA2 = a();
        a(jSONObject, "bp", jSONObjectA2);
        iOptInt = jSONObjectA2.optInt("result", -1);
        a("build property", iOptInt);
        JSONObject jSONObjectE2 = e();
        a(jSONObject, "stor", jSONObjectE2);
        zOptBoolean = jSONObjectE2.optBoolean("p_det", false);
        zOptBoolean2 = jSONObjectE2.optBoolean("t_det", false);
        if (zOptBoolean) {
            cn.jiguang.commons.w.a.a("DeviceTypeUtils", "detected as phone by storage mount");
        }
        if (zOptBoolean2) {
            cn.jiguang.commons.w.a.a("DeviceTypeUtils", "detected as tablet by storage mount");
        }
        JSONObject jSONObjectD2 = d();
        a(jSONObject, "scr", jSONObjectD2);
        iOptInt2 = jSONObjectD2.optInt("result", -1);
        if (iOptInt2 == 0) {
            cn.jiguang.commons.w.a.a("DeviceTypeUtils", "detected as phone by screen size");
        }
        if (iOptInt2 == 1) {
            a(jSONObjectC, zOptBoolean3, iOptInt2);
            zOptBoolean3 = jSONObjectC.optBoolean("det", false);
            cn.jiguang.commons.w.a.a("DeviceTypeUtils", "detected as tablet by screen size");
        }
        JSONObject jSONObjectG2 = g();
        a(jSONObject, "ui", jSONObjectG2);
        int iOptInt5 = jSONObjectG2.optInt("result", -1);
        a("ui mode", iOptInt5);
        if (iOptInt == 1) {
            cn.jiguang.commons.w.a.a("DeviceTypeUtils", "enhanced screen result by build property");
            iOptInt2 = 1;
        }
        cn.jiguang.commons.w.a.a("DeviceTypeUtils", "=== detection summary ===");
        cn.jiguang.commons.w.a.a("DeviceTypeUtils", "system_feature:" + iOptInt3 + ", foldable:" + zOptBoolean3 + ", build_property:" + iOptInt + ", phone_storage:" + zOptBoolean + ", tablet_storage:" + zOptBoolean2 + ", screen:" + iOptInt2 + ", ui_mode:" + iOptInt5);
        if (zOptBoolean3) {
            z = zOptBoolean3;
        } else {
            z = zOptBoolean3;
        }
        i$a i_aA2 = a(iOptInt3, iOptInt5, z, iOptInt2, iOptInt, zOptBoolean, zOptBoolean2);
        cn.jiguang.commons.w.a.a("DeviceTypeUtils", "final result: " + a(i_aA2.a) + " (" + i_aA2.c + ")");
        return a(i_aA2.a, i_aA2.b, jSONObject);
    }

    private static String i() {
        String strD = cn.jiguang.commons.p005g.n.a().d(AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS, false);
        return strD != null ? strD.toLowerCase() : "";
    }

    private static String j() {
        String strD = cn.jiguang.commons.p005g.n.a().d(1013, false);
        return !TextUtils.isEmpty(strD) ? strD : "";
    }

    private static String k() {
        String strD = cn.jiguang.commons.p005g.n.a().d(1015, false);
        return !TextUtils.isEmpty(strD) ? strD : "";
    }

    private static void g(JSONObject jSONObject, String[] strArr) throws JSONException {
        a(jSONObject, strArr, 4, "prop_exists");
    }

    private static void e(JSONObject jSONObject, String[] strArr) throws JSONException {
        a(jSONObject, strArr, 7, "prop_xiaomi_fold");
    }

    private static void d(JSONObject jSONObject, String[] strArr) throws JSONException {
        a(jSONObject, strArr, 1, "prop_1");
    }

    private static void f(JSONObject jSONObject, String[] strArr) throws JSONException {
        a(jSONObject, strArr, 2, "prop_foldable");
    }

    private static void h(JSONObject jSONObject, String[] strArr) throws JSONException {
        a(jSONObject, strArr, 6, "prop_fold_disp");
    }

    private static void c(JSONObject jSONObject, String[] strArr) throws JSONException {
        a(jSONObject, strArr, 5, "prop_foldphone");
    }

    private static i$a a(int i2, int i3, boolean z, int i4, int i5, boolean z2, boolean z3) {
        if (i2 == 3) {
            return new i$a(3, 0, "system feature");
        }
        if (i2 == 2) {
            return new i$a(2, 1, "system feature");
        }
        if (i2 == 7) {
            return new i$a(7, 2, "system feature");
        }
        if (i2 == 4) {
            return new i$a(4, 3, "system feature");
        }
        if (i2 == 6) {
            return new i$a(6, 4, "system feature");
        }
        if (i3 == 5) {
            return new i$a(5, 6, "ui mode");
        }
        if (z) {
            return new i$a(0, 7, "foldable");
        }
        if (i2 == 0) {
            return new i$a(0, 8, "system feature");
        }
        if (i2 == 1) {
            return new i$a(1, 9, "system feature");
        }
        if (i5 == 7) {
            return new i$a(7, 10, "build property");
        }
        if (i5 == 8) {
            return new i$a(8, 11, "build property");
        }
        if (i5 == 9) {
            return new i$a(9, 12, "build property");
        }
        if (i5 == 1) {
            return new i$a(1, 13, "build property");
        }
        if (i5 == 0) {
            return new i$a(0, 14, "build property");
        }
        if (i4 == 0) {
            return new i$a(0, 15, "screen size");
        }
        if (i4 == 1) {
            return new i$a(1, 16, "screen size");
        }
        if (i3 == 0) {
            return new i$a(0, 17, "ui mode");
        }
        if (i3 == 1) {
            return new i$a(1, 18, "ui mode");
        }
        if (z2) {
            return new i$a(0, 19, "storage mount (weak)");
        }
        return z3 ? new i$a(1, 20, "storage mount (weak)") : new i$a(-1, 21, "unknown");
    }

    private static String a(int i2) {
        switch (i2) {
            case 0:
                return "phone";
            case 1:
                return "tablet";
            case 2:
                return "watch";
            case 3:
                return "automotive";
            case 4:
                return "tv";
            case 5:
                return "appliance";
            case 6:
                return "desktop";
            case 7:
                return "vr";
            case 8:
                return "iot";
            case 9:
                return "embedded";
            default:
                return "unknown";
        }
    }

    private static String a(String str) {
        return !TextUtils.isEmpty(str) ? str.toLowerCase() : "";
    }

    private static int a(String str, String str2, String str3, String str4, String[] strArr, int i2) {
        if (a(str, strArr) || a(str2, strArr) || a(str3, strArr) || a(str4, strArr)) {
            return i2;
        }
        return -1;
    }

    private static JSONObject a(int i2, int i3, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("result", i2);
            jSONObject2.put("resultDesc", i3);
            if (jSONObject.length() > 0) {
                jSONObject2.put("evidences", jSONObject);
                return jSONObject2;
            }
        } catch (JSONException e2) {
            cn.jiguang.commons.w.a.f("DeviceTypeUtils", "build json result err: " + e2.getMessage());
            try {
                jSONObject2.put("result", i2);
                jSONObject2.put("resultDesc", i3);
            } catch (JSONException e3) {
                cn.jiguang.commons.w.a.f("DeviceTypeUtils", "build basic json result err: " + e3.getMessage());
                return new JSONObject();
            }
        }
        return jSONObject2;
    }

    private static void a(String str, int i2) {
        if (i2 != -1) {
            cn.jiguang.commons.w.a.a("DeviceTypeUtils", "detected as " + a(i2) + " by " + str);
        }
    }

    private static void a(JSONObject jSONObject, String str, JSONObject jSONObject2) {
        if (jSONObject2 == null || jSONObject2.length() <= 0) {
            return;
        }
        try {
            jSONObject.put(str, jSONObject2);
        } catch (JSONException e2) {
            cn.jiguang.commons.w.a.f("DeviceTypeUtils", "put " + str + " data err: " + e2.getMessage());
        }
    }

    private static void a(JSONObject jSONObject, boolean z, int i2) {
        Context contextA;
        if (z || i2 != 1 || (contextA = h.a()) == null) {
            return;
        }
        try {
            if (contextA.getPackageManager().hasSystemFeature("android.software.freeform_window_management")) {
                try {
                    jSONObject.put("det", true);
                    if (!jSONObject.has("m")) {
                        jSONObject.put("m", "multiwindow");
                    }
                } catch (JSONException e2) {
                    cn.jiguang.commons.w.a.f("DeviceTypeUtils", "put foldable multiwindow data err: " + e2.getMessage());
                }
                cn.jiguang.commons.w.a.a("DeviceTypeUtils", "large screen with multiwindow support, detected as foldable phone");
            }
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.a("DeviceTypeUtils", "check multiwindow err: " + th.getMessage());
        }
    }

    private static void a(JSONObject jSONObject, String[] strArr) throws JSONException {
        a(jSONObject, strArr, 3, "prop_comma");
    }

    private static void a(JSONObject jSONObject, String[] strArr, int i2, String str) throws JSONException {
        JSONObject jSONObject2;
        String str2;
        boolean zEquals;
        try {
            jSONObject2 = jSONObject.has("fp") ? jSONObject.getJSONObject("fp") : null;
        } catch (JSONException unused) {
        }
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        boolean z = false;
        for (String str3 : strArr) {
            String strF = ad.f(str3);
            if (!TextUtils.isEmpty(strF)) {
                jSONObject2.put(str3, strF);
                switch (i2) {
                    case 1:
                        str2 = WakedResultReceiver.CONTEXT_KEY;
                        zEquals = str2.equals(strF);
                        break;
                    case 2:
                        str2 = "foldable";
                        zEquals = str2.equals(strF);
                        break;
                    case 3:
                        zEquals = strF.contains(",");
                        break;
                    case 4:
                        zEquals = true;
                        break;
                    case 5:
                        zEquals = "foldphone".equals(strF.toLowerCase()) || strF.toLowerCase().contains("fold");
                        break;
                    case 6:
                        zEquals = strF.contains(",") && strF.matches(".*\\d+.*,.*\\d+.*");
                        break;
                    case 7:
                        zEquals = "fold".equals(strF);
                        break;
                    default:
                        zEquals = false;
                        break;
                }
                if (zEquals) {
                    jSONObject.put("det", true);
                    if (!jSONObject.has("m")) {
                        jSONObject.put("m", str);
                    }
                }
                z = true;
            }
        }
        if (z) {
            jSONObject.put("fp", jSONObject2);
        }
    }

    private static void a(JSONObject jSONObject, String[] strArr, boolean z) throws JSONException {
        JSONObject jSONObject2;
        try {
            jSONObject2 = jSONObject.has("fp") ? jSONObject.getJSONObject("fp") : null;
        } catch (JSONException unused) {
        }
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        boolean z2 = false;
        for (String str : strArr) {
            if (!str.contains("vivo") || z) {
                String strF = ad.f(str);
                if (!TextUtils.isEmpty(strF)) {
                    jSONObject2.put(str, strF);
                    if ("true".equals(strF) || WakedResultReceiver.CONTEXT_KEY.equals(strF)) {
                        jSONObject.put("det", true);
                        if (!jSONObject.has("m")) {
                            jSONObject.put("m", "prop_true1");
                        }
                    }
                    z2 = true;
                }
            }
        }
        if (z2) {
            jSONObject.put("fp", jSONObject2);
        }
    }

    private static boolean a(PackageManager packageManager, String str) {
        try {
            return packageManager.hasSystemFeature(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean a(Configuration configuration) {
        try {
            return configuration.smallestScreenWidthDp >= 600;
        } catch (Throwable unused) {
        }
    }

    private static boolean a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && str.startsWith("sm-t")) {
            return true;
        }
        if (!TextUtils.isEmpty(str3) && str3.contains("lenovo") && !TextUtils.isEmpty(str) && (str.contains("tab") || str.contains("yb"))) {
            return true;
        }
        if (TextUtils.isEmpty(str3) || !str3.contains("huawei") || TextUtils.isEmpty(str) || !(str.contains("m2") || str.contains("m3") || str.contains("m5") || str.contains("m6"))) {
            return !TextUtils.isEmpty(str3) && str3.contains("xiaomi") && !TextUtils.isEmpty(str) && str.contains("pad");
        }
        return true;
    }

    private static boolean a(String str, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        for (String str2 : strArr) {
            if (lowerCase.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(JSONObject jSONObject, String str, String str2, String str3, String str4, String str5, String[] strArr, int i2) {
        try {
            int iA = a(str, str2, str3, str4, strArr, i2);
            if (iA == -1) {
                return false;
            }
            jSONObject.put("result", iA);
            return true;
        } catch (JSONException e2) {
            cn.jiguang.commons.w.a.f("DeviceTypeUtils", "detect keyword result err: " + e2.getMessage());
            return false;
        }
    }
}
