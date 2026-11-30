package cn.jiguang.commons.L;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager$NameNotFoundException;
import android.os.Build;
import android.text.TextUtils;
import cn.jpush.android.service.WakedResultReceiver;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class y {
    private static final String[] a = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su", "/su/bin", "/system/xbin/daemonsu", "/system/etc/init.d/99SuperSUDaemon", "/dev/com.koushikdutta.superuser.daemon/", "/system/etc/.has_su_daemon", "/system/etc/.installed_su_daemon", "/dev/.mount_rw/"};
    private static final String[] c = {"com.devadvance.rootcloak", "com.devadvance.rootcloakplus", "com.koushikdutta.superuser", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.noshufou.android.su", "com.yellowes.su", "com.topjohnwu.magisk", "com.kingroot.kinguser", "com.kingo.root", "com.alephzain.framaroot"};
    private static final String[] d = {"android.permission.WRITE_SECURE_SETTINGS", "android.permission.WRITE_SETTINGS"};
    private static final byte[] e = {15, 106, 113, 101, 101, 85, 77, Command.COMMAND_BASS_ENGINE, 112, 116, 120, 94, 15, 110, 96, 127, 114, 88};

    private static boolean a() {
        try {
            String[] strArr = {"ro.debuggable", "ro.secure", "ro.build.type"};
            for (int i = 0; i < 3; i++) {
                String str = strArr[i];
                String strF = ad.f(str);
                if (strF != null) {
                    if (str.equals("ro.debuggable") && WakedResultReceiver.CONTEXT_KEY.equals(strF)) {
                        cn.jiguang.commons.w.a.a("RootUtils", "Device is debuggable");
                        return true;
                    }
                    if (str.equals("ro.secure") && "0".equals(strF)) {
                        cn.jiguang.commons.w.a.a("RootUtils", "Device is not secure");
                        return true;
                    }
                    if (str.equals("ro.build.type") && "userdebug".equals(strF)) {
                        cn.jiguang.commons.w.a.a("RootUtils", "Build type is userdebug");
                        return true;
                    }
                }
            }
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.f("RootUtils", "Error checking build properties: " + e2.getMessage());
        }
        return false;
    }

    private static boolean c() {
        Context contextA = h.a();
        if (contextA == null) {
            cn.jiguang.commons.w.a.f("RootUtils", "Context is null, cannot check dangerous permissions");
            return false;
        }
        PackageManager packageManager = contextA.getPackageManager();
        for (String str : d) {
            try {
                if (packageManager.checkPermission(str, contextA.getPackageName()) == 0) {
                    cn.jiguang.commons.w.a.a("RootUtils", "Dangerous permission granted: " + str);
                    return true;
                }
                continue;
            } catch (Exception e2) {
                cn.jiguang.commons.w.a.f("RootUtils", "Error checking permission " + str + ": " + e2.getMessage());
            }
        }
        return false;
    }

    private static boolean d() {
        String[] strArr = {"/system", "/system/bin", "/system/sbin", "/system/xbin", "/vendor/bin", "/sbin", "/cache", "/data", "/dev"};
        for (int i = 0; i < 9; i++) {
            String str = strArr[i];
            try {
                File file = new File(str);
                if (file.exists() && file.canWrite()) {
                    cn.jiguang.commons.w.a.a("RootUtils", "Writable system path found: " + str);
                    return true;
                }
            } catch (Exception e2) {
                cn.jiguang.commons.w.a.f("RootUtils", "Error checking path " + str + ": " + e2.getMessage());
            }
        }
        return false;
    }

    private static boolean e() {
        StringBuilder sb;
        for (String str : a) {
            try {
                if (new File(str).exists()) {
                    cn.jiguang.commons.w.a.a("RootUtils", "Root file found: " + str);
                    return true;
                }
                continue;
            } catch (SecurityException e2) {
                e = e2;
                sb = new StringBuilder("Security exception checking root file ");
                sb.append(str);
                sb.append(": ");
                sb.append(e.getMessage());
                cn.jiguang.commons.w.a.f("RootUtils", sb.toString());
            } catch (Exception e3) {
                e = e3;
                sb = new StringBuilder("Error checking root file ");
                sb.append(str);
                sb.append(": ");
                sb.append(e.getMessage());
                cn.jiguang.commons.w.a.f("RootUtils", sb.toString());
            }
        }
        return false;
    }

    private static boolean f() {
        Context contextA = h.a();
        if (contextA == null) {
            cn.jiguang.commons.w.a.f("RootUtils", "Context null, cannot check root packages");
            return false;
        }
        PackageManager packageManager = contextA.getPackageManager();
        for (String str : c) {
            try {
                packageManager.getPackageInfo(str, 0);
                cn.jiguang.commons.w.a.a("RootUtils", "Root package found: " + str);
                return true;
            } catch (PackageManager$NameNotFoundException unused) {
            } catch (Exception e2) {
                cn.jiguang.commons.w.a.f("RootUtils", "Error checking package " + str + ": " + e2.getMessage());
            }
        }
        return false;
    }

    private static boolean g() {
        StringBuilder sb;
        Process process = null;
        try {
            try {
                Process processA = aa.a(new String[]{n.c(e), "su"});
                if (processA != null) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processA.getInputStream(), "UTF-8"));
                    try {
                        String line = bufferedReader.readLine();
                        if (!TextUtils.isEmpty(line)) {
                            cn.jiguang.commons.w.a.a("RootUtils", "SU binary found at: " + line);
                            bufferedReader.close();
                            try {
                                processA.destroy();
                                return true;
                            } catch (Exception e2) {
                                cn.jiguang.commons.w.a.f("RootUtils", "Error destroying process: " + e2.getMessage());
                                return true;
                            }
                        }
                        bufferedReader.close();
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (processA == null) {
                    return false;
                }
                try {
                    processA.destroy();
                    return false;
                } catch (Exception e3) {
                    e = e3;
                    sb = new StringBuilder("Error destroying process: ");
                    sb.append(e.getMessage());
                    cn.jiguang.commons.w.a.f("RootUtils", sb.toString());
                    return false;
                }
            } catch (Throwable th3) {
                if (0 != 0) {
                    try {
                        process.destroy();
                    } catch (Exception e4) {
                        cn.jiguang.commons.w.a.f("RootUtils", "Error destroying process: " + e4.getMessage());
                    }
                }
                throw th3;
            }
        } catch (IOException e5) {
            cn.jiguang.commons.w.a.a("RootUtils", "SU binary not found: " + e5.getMessage());
            if (0 == 0) {
                return false;
            }
            try {
                process.destroy();
                return false;
            } catch (Exception e6) {
                e = e6;
                sb = new StringBuilder("Error destroying process: ");
                sb.append(e.getMessage());
                cn.jiguang.commons.w.a.f("RootUtils", sb.toString());
                return false;
            }
        } catch (Exception e7) {
            cn.jiguang.commons.w.a.f("RootUtils", "Error checking SU binary: " + e7.getMessage());
            if (0 == 0) {
                return false;
            }
            try {
                process.destroy();
                return false;
            } catch (Exception e8) {
                e = e8;
                sb = new StringBuilder("Error destroying process: ");
                sb.append(e.getMessage());
                cn.jiguang.commons.w.a.f("RootUtils", sb.toString());
                return false;
            }
        }
    }

    private static boolean h() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    public static boolean i() {
        return h() || e() || g() || f() || c() || a() || d();
    }
}
