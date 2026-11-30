package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import com.huawei.hms.framework.common.BundleUtil;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ao {
    public static boolean a = true;
    public static boolean b = true;
    private static SimpleDateFormat c = null;
    private static int d = 30720;
    private static StringBuilder e = null;
    private static StringBuilder f = null;
    private static boolean g = false;
    private static ao$a h = null;
    private static String i = null;
    private static String j = null;
    private static Context k = null;
    private static String l = null;
    private static boolean m = false;
    private static boolean n = false;
    private static ExecutorService o;
    private static int p;
    private static final Object q = new Object();

    static {
        try {
            c = new SimpleDateFormat("MM-dd HH:mm:ss");
        } catch (Throwable th) {
            al.b(th.getCause());
        }
    }

    public static synchronized void a(Context context) {
        if (m || context == null || !b) {
            return;
        }
        try {
            o = Executors.newSingleThreadExecutor();
            f = new StringBuilder(0);
            e = new StringBuilder(0);
            k = context;
            i = aa.a(context).e;
            j = "";
            l = k.getFilesDir().getPath() + "/buglylog_" + i + BundleUtil.UNDERLINE_TAG + j + ".txt";
            p = Process.myPid();
        } catch (Throwable unused) {
        }
        m = true;
    }

    private static String b() {
        q qVar;
        try {
            aa aaVarB = aa.b();
            if (aaVarB == null || (qVar = aaVarB.O) == null) {
                return null;
            }
            return qVar.getLogFromNative();
        } catch (Throwable th) {
            if (al.a(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    private static byte[] c() {
        File file;
        if (!b) {
            return null;
        }
        if (n) {
            al.a("[LogUtil] Get user log from native.", new Object[0]);
            String strB = b();
            if (strB != null) {
                al.a("[LogUtil] Got user log from native: %d bytes", Integer.valueOf(strB.length()));
                return ap.a(strB, "BuglyNativeLog.txt");
            }
        }
        StringBuilder sb = new StringBuilder();
        synchronized (q) {
            try {
                ao$a ao_a = h;
                if (ao_a != null && ao_a.a && (file = ao_a.b) != null && file.length() > 0) {
                    sb.append(ap.a(h.b, 30720, true));
                }
                StringBuilder sb2 = f;
                if (sb2 != null && sb2.length() > 0) {
                    sb.append(f.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ap.a(sb.toString(), "BuglyLog.txt");
    }

    private static boolean d(String str, String str2, String str3) {
        q qVar;
        try {
            aa aaVarB = aa.b();
            if (aaVarB == null || (qVar = aaVarB.O) == null) {
                return false;
            }
            return qVar.appendLogToNative(str, str2, str3);
        } catch (Throwable th) {
            if (al.a(th)) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private static synchronized void e(String str, String str2, String str3) {
        if (a) {
            f(str, str2, str3);
        } else {
            g(str, str2, str3);
        }
    }

    private static synchronized void f(String str, String str2, String str3) {
        String strA = a(str, str2, str3, Process.myTid());
        synchronized (q) {
            try {
                f.append(strA);
                if (f.length() >= d) {
                    StringBuilder sb = f;
                    f = sb.delete(0, sb.indexOf("\u0001\r\n") + 1);
                }
            } catch (Throwable th) {
                try {
                    if (!al.b(th)) {
                        th.printStackTrace();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053 A[Catch: all -> 0x006c, PHI: r5
  0x0053: PHI (r5v9 com.tencent.bugly.proguard.ao$a) = (r5v8 com.tencent.bugly.proguard.ao$a), (r5v12 com.tencent.bugly.proguard.ao$a) binds: [B:23:0x003d, B:25:0x0051] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x006c, blocks: (B:6:0x000f, B:13:0x0023, B:19:0x002b, B:21:0x0031, B:27:0x0056, B:29:0x0064, B:22:0x003b, B:24:0x003f, B:26:0x0053), top: B:41:0x000f }] */
    private static synchronized void g(String str, String str2, String str3) {
        String strA = a(str, str2, str3, Process.myTid());
        try {
            synchronized (q) {
                try {
                    f.append(strA);
                    if (f.length() <= d) {
                        return;
                    }
                    if (g) {
                        return;
                    }
                    g = true;
                    ao$a ao_a = h;
                    if (ao_a == null) {
                        h = new ao$a(l);
                    } else {
                        File file = ao_a.b;
                        if (file != null) {
                            long length = file.length() + ((long) f.length());
                            ao_a = h;
                            if (length > ao_a.c) {
                                ao_a.a();
                            }
                        } else {
                            ao_a.a();
                        }
                    }
                    if (h.a(f.toString())) {
                        f.setLength(0);
                        g = false;
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ boolean b(String str, String str2, String str3) {
        return d(str, str2, str3);
    }

    public static void a(int i2) {
        synchronized (q) {
            try {
                d = i2;
                if (i2 < 0) {
                    d = 0;
                } else if (i2 > 30720) {
                    d = 30720;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void a(String str, String str2, Throwable th) {
        if (th == null) {
            return;
        }
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        a(str, str2, message + '\n' + ap.b(th));
    }

    public static synchronized void a(String str, String str2, String str3) {
        if (m && b) {
            try {
                if (n) {
                    o.execute(new ao$1(str, str2, str3));
                } else {
                    o.execute(new ao$2(str, str2, str3));
                }
            } catch (Exception e2) {
                al.b(e2);
            }
        }
    }

    public static /* synthetic */ void c(String str, String str2, String str3) {
        e(str, str2, str3);
    }

    private static String a(String str, String str2, String str3, long j2) {
        String string;
        e.setLength(0);
        if (str3.length() > 30720) {
            str3 = str3.substring(str3.length() - 30720, str3.length() - 1);
        }
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = c;
        if (simpleDateFormat != null) {
            string = simpleDateFormat.format(date);
        } else {
            string = date.toString();
        }
        StringBuilder sb = e;
        sb.append(string);
        sb.append(" ");
        sb.append(p);
        sb.append(" ");
        sb.append(j2);
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append(str2);
        sb.append(": ");
        sb.append(str3);
        sb.append("\u0001\r\n");
        return e.toString();
    }

    public static byte[] a() {
        if (a) {
            if (b) {
                return ap.a(f.toString(), "BuglyLog.txt");
            }
            return null;
        }
        return c();
    }
}
