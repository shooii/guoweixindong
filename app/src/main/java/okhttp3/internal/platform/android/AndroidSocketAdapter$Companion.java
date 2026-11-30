package okhttp3.internal.platform.android;

import defpackage.nc2;
import defpackage.ts0;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AndroidSocketAdapter$Companion {
    public /* synthetic */ AndroidSocketAdapter$Companion(ts0 ts0Var) {
        this();
    }

    public static final /* synthetic */ AndroidSocketAdapter access$build(AndroidSocketAdapter$Companion androidSocketAdapter$Companion, Class cls) {
        return androidSocketAdapter$Companion.build(cls);
    }

    private final AndroidSocketAdapter build(Class<? super SSLSocket> cls) {
        Class<? super SSLSocket> superclass = cls;
        while (superclass != null && !nc2.a(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        superclass.getClass();
        return new AndroidSocketAdapter(superclass);
    }

    public final DeferredSocketAdapter$Factory factory(String str) {
        str.getClass();
        return new AndroidSocketAdapter$Companion$factory$1(str);
    }

    public final DeferredSocketAdapter$Factory getPlayProviderFactory() {
        return AndroidSocketAdapter.access$getPlayProviderFactory$cp();
    }

    private AndroidSocketAdapter$Companion() {
    }
}
