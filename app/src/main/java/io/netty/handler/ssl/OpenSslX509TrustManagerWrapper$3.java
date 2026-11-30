package io.netty.handler.ssl;

import io.netty.util.internal.PlatformDependent;
import java.security.PrivilegedAction;
import javax.net.ssl.SSLContext;
import javax.net.ssl.X509ExtendedTrustManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class OpenSslX509TrustManagerWrapper$3 implements PrivilegedAction<Object> {
    final /* synthetic */ SSLContext val$finalContext;

    public OpenSslX509TrustManagerWrapper$3(SSLContext sSLContext) {
        this.val$finalContext = sSLContext;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            try {
                long jObjectFieldOffset = PlatformDependent.objectFieldOffset(SSLContext.class.getDeclaredField("contextSpi"));
                Object object = PlatformDependent.getObject(this.val$finalContext, jObjectFieldOffset);
                if (object != null) {
                    Class<?> superclass = object.getClass();
                    do {
                        try {
                            long jObjectFieldOffset2 = PlatformDependent.objectFieldOffset(superclass.getDeclaredField("trustManager"));
                            if (PlatformDependent.getObject(object, jObjectFieldOffset2) instanceof X509ExtendedTrustManager) {
                                return new OpenSslX509TrustManagerWrapper$UnsafeTrustManagerWrapper(jObjectFieldOffset, jObjectFieldOffset2);
                            }
                        } catch (NoSuchFieldException unused) {
                        }
                        superclass = superclass.getSuperclass();
                    } while (superclass != null);
                }
                throw new NoSuchFieldException();
            } catch (NoSuchFieldException e) {
                return e;
            }
        } catch (SecurityException e2) {
            return e2;
        }
    }
}
