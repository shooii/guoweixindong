package defpackage;

import android.util.Log;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class aa4 {
    public static final Pattern a = Pattern.compile("\\$\\d+$");
    public static final ThreadLocal b = new ThreadLocal();
    public static final pn2 c;
    public static yn2 d;

    static {
        aa4$a aa4_a = new aa4$a();
        c = aa4_a;
        d = new yn2(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, false, true, aa4_a);
    }

    public static String a() {
        ThreadLocal threadLocal = b;
        String str = (String) threadLocal.get();
        if (str != null) {
            threadLocal.remove();
            return str;
        }
        List listAsList = Arrays.asList(aa4.class.getName(), zn2.class.getName(), ao2.class.getName());
        Throwable th = new Throwable();
        StackTraceElement[] stackTrace = th.getStackTrace();
        int i = 0;
        while (i < stackTrace.length && listAsList.contains(stackTrace[i].getClassName())) {
            i++;
        }
        if (stackTrace.length <= i) {
            wk0.a("Synthetic stacktrace didn't have enough elements: are you using proguard?", th);
            return null;
        }
        String className = stackTrace[i].getClassName();
        Matcher matcher = a.matcher(className);
        if (matcher.find()) {
            className = matcher.replaceAll("");
        }
        String strReplace = className.replace("Impl", "").replace("RxBle", "");
        int iIndexOf = strReplace.indexOf(36);
        return "RxBle#".concat(iIndexOf <= 0 ? strReplace.substring(strReplace.lastIndexOf(46) + 1) : strReplace.substring(strReplace.lastIndexOf(46) + 1, iIndexOf));
    }

    public static void b(Throwable th, String str, Object... objArr) {
        f(6, th, str, objArr);
    }

    public static String c(String str, Object... objArr) {
        return objArr.length == 0 ? str : String.format(str, objArr);
    }

    public static int d() {
        return d.b;
    }

    public static void e(int i, String str, String str2) {
        if (str2.length() < 4000) {
            d.f.a(i, str, str2);
            return;
        }
        for (String str3 : str2.split("\n")) {
            d.f.a(i, str, str3);
        }
    }

    public static void f(int i, Throwable th, String str, Object... objArr) {
        if (i < d.a) {
            return;
        }
        String strC = c(str, objArr);
        if (strC == null || strC.length() == 0) {
            if (th == null) {
                return;
            } else {
                strC = Log.getStackTraceString(th);
            }
        } else if (th != null) {
            strC = strC + "\n" + Log.getStackTraceString(th);
        }
        e(i, a(), strC);
    }
}
