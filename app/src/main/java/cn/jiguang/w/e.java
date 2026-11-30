package cn.jiguang.w;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import cn.jiguang.av.i;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class e {
    public static String a = "jpush_log";
    public static String b = "internal_debug_log.txt";
    private static final SimpleDateFormat c = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.ENGLISH);
    private static final Object d = new Object();

    public static void a(String str, String str2, String str3, String str4, Throwable th) {
        String str5 = (str3 == null || str3.trim().equals("")) ? "Logger" : str3;
        if (str4 == null) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            String str6 = c.format(new Date());
            String strA = cn.jiguang.av.a.a(cn.jiguang.av.c.a());
            int iMyPid = Process.myPid();
            long id = Thread.currentThread().getId();
            String[] strArrSplit = str4.split("\n");
            boolean z = true;
            int i = 0;
            while (i < strArrSplit.length) {
                String str7 = strArrSplit[i];
                if (!z) {
                    sb.append("\n");
                }
                sb.append((CharSequence) str6);
                sb.append(" ");
                sb.append(iMyPid);
                sb.append("-");
                sb.append(id);
                sb.append(" ");
                sb.append(strA);
                sb.append(" ");
                sb.append(str2);
                sb.append(" ");
                sb.append(str);
                sb.append(" ");
                sb.append("[");
                sb.append(str5);
                sb.append("] ");
                sb.append(str7);
                i++;
                strArrSplit = strArrSplit;
                z = false;
            }
            if (th != null) {
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                try {
                    th.printStackTrace(printWriter);
                    printWriter.close();
                    String string = stringWriter.toString();
                    sb.append("\n");
                    sb.append(string);
                } catch (Throwable th2) {
                    try {
                        printWriter.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            }
            if (TextUtils.isEmpty(sb)) {
                return;
            }
            a(sb.toString().trim());
        } catch (Throwable th4) {
            Log.w("Logger", "log2File call failed: " + th4.getMessage());
        }
    }

    private static void b(File file) {
        try {
            if (!file.exists() || file.length() <= 10485760) {
                return;
            }
            synchronized (d) {
                try {
                    if (file.exists() && file.length() > 10485760) {
                        i.b(file);
                        file.createNewFile();
                        f.c("Logger", "Log file exceeded max size, rotated");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e) {
            Log.w("Logger", "Failed to rotate log file: " + e.getMessage());
        }
    }

    public static /* synthetic */ Object b() {
        return d;
    }

    public static /* synthetic */ void a(File file) {
        b(file);
    }

    private static void a(String str) {
        try {
            cn.jiguang.au.d.a("ONCE_TASK", new e$1(str));
        } catch (Throwable th) {
            f.i("Logger", "saveLogs error is " + th.getMessage());
        }
    }

    public static void a() {
        try {
            Context contextA = cn.jiguang.av.c.a(null);
            if (contextA != null && !d.c(contextA)) {
                f.c("Logger", "Skip clearing log files due to active references");
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(contextA.getFilesDir());
            String str = File.separator;
            sb.append(str);
            sb.append(a);
            sb.append(str);
            i.d(sb.toString());
        } catch (Throwable th) {
            f.i("Logger", "clearLogFiles error is " + th.getMessage());
        }
    }
}
