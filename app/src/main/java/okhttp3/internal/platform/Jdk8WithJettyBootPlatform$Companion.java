package okhttp3.internal.platform;

import defpackage.ts0;
import java.lang.reflect.Method;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Jdk8WithJettyBootPlatform$Companion {
    public /* synthetic */ Jdk8WithJettyBootPlatform$Companion(ts0 ts0Var) {
        this();
    }

    public final Platform buildIfSupported() {
        String property = System.getProperty("java.specification.version", "unknown");
        try {
            property.getClass();
            if (Integer.parseInt(property) >= 9) {
                return null;
            }
        } catch (NumberFormatException unused) {
        }
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
            Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
            Method method = cls.getMethod("put", SSLSocket.class, cls2);
            Method method2 = cls.getMethod("get", SSLSocket.class);
            Method method3 = cls.getMethod("remove", SSLSocket.class);
            method.getClass();
            method2.getClass();
            method3.getClass();
            cls3.getClass();
            cls4.getClass();
            return new Jdk8WithJettyBootPlatform(method, method2, method3, cls3, cls4);
        } catch (ClassNotFoundException | NoSuchMethodException unused2) {
            return null;
        }
    }

    private Jdk8WithJettyBootPlatform$Companion() {
    }
}
