package defpackage;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.ILoggerFactory;
import org.slf4j.impl.StaticLoggerBinder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class xn2 {
    public static volatile int a;
    public static final up4 b = new up4();
    public static final m33 c = new m33();
    public static boolean d = e85.c("slf4j.detectLoggerNameMismatch");
    public static final String[] e = {"1.6", "1.7"};
    public static String f = "org/slf4j/impl/StaticLoggerBinder.class";

    public static final void a() {
        Set setF;
        try {
            try {
                if (k()) {
                    setF = null;
                } else {
                    setF = f();
                    r(setF);
                }
                StaticLoggerBinder.getSingleton();
                a = 3;
                q(setF);
                n();
            } catch (Exception e2) {
                e(e2);
                throw new IllegalStateException("Unexpected initialization failure", e2);
            } catch (NoClassDefFoundError e3) {
                if (!l(e3.getMessage())) {
                    e(e3);
                    throw e3;
                }
                a = 4;
                e85.a("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
                e85.a("Defaulting to no-operation (NOP) logger implementation");
                e85.a("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
                n();
            } catch (NoSuchMethodError e4) {
                String message = e4.getMessage();
                if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                    a = 2;
                    e85.a("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                    e85.a("Your binding is version 1.5.5 or earlier.");
                    e85.a("Upgrade your binding to version 1.6.x.");
                }
                throw e4;
            }
        } catch (Throwable th) {
            n();
            throw th;
        }
    }

    public static void b(vp4 vp4Var, int i) {
        if (vp4Var.a().c()) {
            c(i);
        } else {
            if (vp4Var.a().d()) {
                return;
            }
            d();
        }
    }

    public static void c(int i) {
        e85.a("A number (" + i + ") of logging calls during the initialization phase have been intercepted and are");
        e85.a("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        e85.a("See also http://www.slf4j.org/codes.html#replay");
    }

    public static void d() {
        e85.a("The following set of substitute loggers may have been accessed");
        e85.a("during the initialization phase. Logging calls during this");
        e85.a("phase were not honored. However, subsequent logging calls to these");
        e85.a("loggers will work as normally expected.");
        e85.a("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    public static void e(Throwable th) {
        a = 2;
        e85.b("Failed to instantiate SLF4J LoggerFactory", th);
    }

    public static Set f() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = xn2.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources(f) : classLoader.getResources(f);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
            return linkedHashSet;
        } catch (IOException e2) {
            e85.b("Error getting resources from path", e2);
            return linkedHashSet;
        }
    }

    public static void g() {
        up4 up4Var = b;
        synchronized (up4Var) {
            try {
                up4Var.e();
                for (tp4 tp4Var : up4Var.d()) {
                    tp4Var.g(i(tp4Var.getName()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static ILoggerFactory h() {
        if (a == 0) {
            synchronized (xn2.class) {
                try {
                    if (a == 0) {
                        a = 1;
                        m();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i = a;
        if (i == 1) {
            return b;
        }
        if (i == 2) {
            uk5.a("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
            return null;
        }
        if (i == 3) {
            return StaticLoggerBinder.getSingleton().getLoggerFactory();
        }
        if (i == 4) {
            return c;
        }
        uk5.a("Unreachable code");
        return null;
    }

    public static vn2 i(String str) {
        return h().a(str);
    }

    public static boolean j(Set set) {
        return set.size() > 1;
    }

    public static boolean k() {
        String strD = e85.d("java.vendor.url");
        if (strD == null) {
            return false;
        }
        return strD.toLowerCase().contains("android");
    }

    public static boolean l(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("org/slf4j/impl/StaticLoggerBinder") || str.contains("org.slf4j.impl.StaticLoggerBinder");
    }

    public static final void m() {
        a();
        if (a == 3) {
            s();
        }
    }

    public static void n() {
        g();
        o();
        b.b();
    }

    public static void o() {
        LinkedBlockingQueue linkedBlockingQueueC = b.c();
        int size = linkedBlockingQueueC.size();
        ArrayList arrayList = new ArrayList(128);
        int i = 0;
        while (linkedBlockingQueueC.drainTo(arrayList, 128) != 0) {
            int size2 = arrayList.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj = arrayList.get(i2);
                i2++;
                vp4 vp4Var = (vp4) obj;
                p(vp4Var);
                int i3 = i + 1;
                if (i == 0) {
                    b(vp4Var, size);
                }
                i = i3;
            }
            arrayList.clear();
        }
    }

    public static void p(vp4 vp4Var) {
        if (vp4Var == null) {
            return;
        }
        tp4 tp4VarA = vp4Var.a();
        String name = tp4VarA.getName();
        if (tp4VarA.e()) {
            uk5.a("Delegate logger cannot be null at this state.");
        } else {
            if (tp4VarA.d()) {
                return;
            }
            if (tp4VarA.c()) {
                tp4VarA.f(vp4Var);
            } else {
                e85.a(name);
            }
        }
    }

    public static void q(Set set) {
        if (set == null || !j(set)) {
            return;
        }
        e85.a("Actual binding is of type [" + StaticLoggerBinder.getSingleton().getLoggerFactoryClassStr() + "]");
    }

    public static void r(Set set) {
        if (j(set)) {
            e85.a("Class path contains multiple SLF4J bindings.");
            Iterator it = set.iterator();
            while (it.hasNext()) {
                e85.a("Found binding in [" + ((URL) it.next()) + "]");
            }
            e85.a("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    public static final void s() {
        try {
            String str = StaticLoggerBinder.REQUESTED_API_VERSION;
            boolean z = false;
            for (String str2 : e) {
                if (str.startsWith(str2)) {
                    z = true;
                }
            }
            if (z) {
                return;
            }
            e85.a("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(e).toString());
            e85.a("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            e85.b("Unexpected problem occured during version sanity check", th);
        }
    }
}
