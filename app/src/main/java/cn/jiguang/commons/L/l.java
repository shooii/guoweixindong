package cn.jiguang.commons.L;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.hardware.SensorManager;
import android.os.Build;
import android.text.TextUtils;
import cn.jpush.android.service.WakedResultReceiver;
import com.amap.api.services.core.AMapException;
import com.iflytek.sparkchain.utils.DataUtil;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class l {
    private static final String[] a = {"/dev/socket/genyd", "/dev/socket/baseband_genyd"};
    private static final String[] c = {"fstab.andy", "ueventd.andy.rc"};
    private static final String[] d = {"fstab.nox", "init.nox.rc", "ueventd.nox.rc"};
    private static final String[] e = {"/dev/socket/qemud", "/dev/qemu_pipe"};
    private static final String[] f = {"ueventd.android_x86.rc", "x86.prop", "ueventd.ttVM_x86.rc", "init.ttVM_x86.rc", "fstab.ttVM_x86", "fstab.vbox86", "init.vbox86.rc", "ueventd.vbox86.rc"};
    private static final String[] g = {"goldfish"};
    private static final l$a[] h = {new l$a("init.svc.qemud", null), new l$a("init.svc.qemu-props", null), new l$a("qemu.hw.mainkeys", null), new l$a("qemu.sf.fake_camera", null), new l$a("qemu.sf.lcd_density", null), new l$a("ro.bootloader", "unknown"), new l$a("ro.bootmode", "unknown"), new l$a("ro.hardware", "goldfish"), new l$a("ro.kernel.android.qemud", null), new l$a("ro.kernel.qemu.gles", null), new l$a("ro.kernel.qemu", WakedResultReceiver.CONTEXT_KEY), new l$a("ro.product.device", "generic"), new l$a("ro.product.model", "sdk"), new l$a("ro.product.name", "sdk")};
    private static boolean i = false;
    private static boolean j = false;
    private static boolean k = true;
    private static boolean l = false;
    private static final List m;

    static {
        ArrayList arrayList = new ArrayList();
        m = arrayList;
        arrayList.add("com.google.android.launcher.layouts.genymotion");
        arrayList.add("com.bluestacks");
        arrayList.add("com.bignox.app");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00db  */
    private static boolean a() {
        boolean z;
        boolean zStartsWith = Build.FINGERPRINT.startsWith("generic");
        String strD = cn.jiguang.commons.p005g.n.a().d(1013);
        boolean z2 = false;
        if (!TextUtils.isEmpty(strD)) {
            zStartsWith = zStartsWith || strD.contains("google_sdk") || strD.toLowerCase().contains("droid4x") || strD.contains("Emulator") || strD.contains("Android SDK built for x86");
        }
        String strD2 = cn.jiguang.commons.p005g.n.a().d(AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS);
        if (!TextUtils.isEmpty(strD2)) {
            zStartsWith = zStartsWith || strD2.contains("Genymotion");
        }
        String strD3 = cn.jiguang.commons.p005g.n.a().d(1015);
        if (!TextUtils.isEmpty(strD3)) {
            zStartsWith = zStartsWith || strD3.equals("sdk") || strD3.equals("google_sdk") || strD3.equals("sdk_x86") || strD3.equals("vbox86p") || strD3.toLowerCase().contains("nox");
        }
        if (zStartsWith) {
            z = true;
        } else {
            String str = Build.HARDWARE;
            if (str.equals("goldfish") || str.equals("vbox86") || Build.BOARD.toLowerCase().contains("nox") || Build.BOOTLOADER.toLowerCase().contains("nox") || str.toLowerCase().contains("nox")) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            return true;
        }
        String strG = j.g();
        if (!TextUtils.isEmpty(strG)) {
            if (strG.startsWith("generic") && Build.DEVICE.startsWith("generic")) {
                z2 = true;
            }
            z |= z2;
        }
        if (z) {
            return true;
        }
        return z | "google_sdk".equals(strD3);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x0077, please report this as an issue */
    private static boolean c() {
        String string;
        int i2;
        if (!u.a("android.permission.INTERNET")) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        try {
            ProcessBuilder processBuilder = new ProcessBuilder("/system/bin/netcfg");
            processBuilder.directory(new File("/system/bin/"));
            processBuilder.redirectErrorStream(true);
            InputStream inputStream = processBuilder.start().getInputStream();
            try {
                byte[] bArr = new byte[DataUtil.SIZE_1K];
                while (true) {
                    int i3 = inputStream.read(bArr);
                    if (i3 == -1) {
                        break;
                    }
                    sb.append(new String(bArr, 0, i3));
                    cn.jiguang.commons.w.a.a("EmulatorDetector", th.getMessage());
                    string = sb.toString();
                    if (i) {
                        cn.jiguang.commons.w.a.a("EmulatorDetector", "netcfg data -> ".concat(string));
                    }
                    if (!TextUtils.isEmpty(string)) {
                        for (String str : string.split("\n")) {
                            if ((!str.contains("wlan0") || str.contains("tunl0") || str.contains("eth0")) && str.contains("10.0.2.15")) {
                                cn.jiguang.commons.w.a.a("EmulatorDetector", "Check IP is detected");
                                return true;
                            }
                        }
                    }
                    return false;
                }
                inputStream.close();
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            cn.jiguang.commons.w.a.a("EmulatorDetector", th3.getMessage());
        }
        string = sb.toString();
        if (i) {
            cn.jiguang.commons.w.a.a("EmulatorDetector", "netcfg data -> ".concat(string));
        }
        if (!TextUtils.isEmpty(string)) {
            while (i2 < r4) {
                if (str.contains("wlan0")) {
                    cn.jiguang.commons.w.a.a("EmulatorDetector", "Check IP is detected");
                    return true;
                }
                cn.jiguang.commons.w.a.a("EmulatorDetector", "Check IP is detected");
                return true;
            }
        }
        return false;
    }

    public static boolean d() {
        Context contextA = h.a();
        if (contextA == null) {
            cn.jiguang.commons.w.a.f("EmulatorDetector", "Context is null, cannot check light sensor");
            return false;
        }
        if (((SensorManager) contextA.getSystemService("sensor")).getDefaultSensor(5) != null) {
            return false;
        }
        cn.jiguang.commons.w.a.a("EmulatorDetector", "Light sensor not found, likely emulator");
        return true;
    }

    private static boolean e() {
        if (!u.n() || !j() || !ae.j().equalsIgnoreCase("android")) {
            return false;
        }
        cn.jiguang.commons.w.a.a("EmulatorDetector", "Check operator name android detected");
        return true;
    }

    private static boolean f() {
        if (j) {
            List<String> list = m;
            if (!list.isEmpty()) {
                Context contextA = h.a();
                if (contextA == null) {
                    cn.jiguang.commons.w.a.f("EmulatorDetector", "Context null, cannot check package names");
                    return false;
                }
                PackageManager packageManager = contextA.getPackageManager();
                for (String str : list) {
                    try {
                        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
                        if (launchIntentForPackage != null && packageManager.resolveActivity(launchIntentForPackage, DataUtil.SIZE_64K) != null) {
                            cn.jiguang.commons.w.a.a("EmulatorDetector", "Emulator package found: " + str);
                            return true;
                        }
                    } catch (Throwable th) {
                        cn.jiguang.commons.w.a.f("EmulatorDetector", "Error checking package " + str + ": " + th.getMessage());
                    }
                }
            }
        }
        return false;
    }

    private static boolean g() {
        return false;
    }

    private static boolean h() {
        int i2 = 0;
        for (l$a l_a : h) {
            if (!"ro.product.name".equals(l_a.a) && !"ro.product.model".equals(l_a.a)) {
                String strA = ad.a(l_a.a, "");
                String str = l_a.b;
                if ((str == null && strA != null) || (str != null && strA != null && strA.contains(str))) {
                    i2++;
                }
            }
        }
        if (i2 < 5) {
            return false;
        }
        cn.jiguang.commons.w.a.a("EmulatorDetector", "Check QEmuProps detected");
        return true;
    }

    private static boolean i() {
        boolean zF = true;
        boolean z = a() || e() || a(a, "Geny") || a(c, "Andy") || a(d, "Nox") || a(e, "Pipes") || g() || c();
        if (z) {
            return z;
        }
        if (!k) {
            zF = z;
        } else if (!h() || !a(f, "X86")) {
            zF = false;
        }
        if (j && !zF) {
            zF = f();
        }
        return (!l || zF) ? zF : d();
    }

    private static boolean j() {
        Context contextA = h.a();
        if (contextA == null) {
            cn.jiguang.commons.w.a.f("EmulatorDetector", "Context is null, cannot check telephony support");
            return false;
        }
        boolean zHasSystemFeature = contextA.getPackageManager().hasSystemFeature("android.hardware.telephony");
        cn.jiguang.commons.w.a.a("EmulatorDetector", "Supported TelePhony: " + zHasSystemFeature);
        return zHasSystemFeature;
    }

    public static boolean k() {
        boolean zI;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            zI = i();
            try {
                if (!i) {
                    return zI;
                }
                cn.jiguang.commons.w.a.a("EmulatorDetector", "sync detect cost time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", isSimulator: " + zI);
                return zI;
            } catch (Throwable th) {
                th = th;
                cn.jiguang.commons.w.a.f("EmulatorDetector", "detect failed, error: " + th.getMessage());
                return zI;
            }
        } catch (Throwable th2) {
            th = th2;
            zI = false;
        }
    }

    private static boolean a(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (new File(str2).exists()) {
                cn.jiguang.commons.w.a.a("EmulatorDetector", "Check " + str + " detected");
                return true;
            }
        }
        return false;
    }
}
