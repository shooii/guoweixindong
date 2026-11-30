package io.netty.handler.ssl;

import java.security.PrivilegedAction;
import java.security.Provider;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BouncyCastlePemReader$1 implements PrivilegedAction<Void> {
    @Override // java.security.PrivilegedAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public Void run2() {
        try {
            ClassLoader classLoader = BouncyCastlePemReader$1.class.getClassLoader();
            Class<?> cls = Class.forName("org.bouncycastle.jce.provider.BouncyCastleProvider", true, classLoader);
            Class.forName("org.bouncycastle.openssl.PEMParser", true, classLoader);
            BouncyCastlePemReader.access$002((Provider) cls.getConstructor(null).newInstance(null));
            BouncyCastlePemReader.access$100().debug("Bouncy Castle provider available");
            BouncyCastlePemReader.access$202(true);
        } catch (Throwable th) {
            BouncyCastlePemReader.access$100().debug("Cannot load Bouncy Castle provider", th);
            BouncyCastlePemReader.access$302(th);
            BouncyCastlePemReader.access$202(true);
        }
        return null;
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ Void run() {
        return run2();
    }
}
