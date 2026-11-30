package io.netty.util.internal.logging;

import java.security.PrivilegedAction;
import org.apache.logging.log4j.Logger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Log4J2Logger$1 implements PrivilegedAction<Boolean> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.security.PrivilegedAction
    public Boolean run() {
        try {
            Logger.class.getMethod("debug", String.class, Object.class);
            return Boolean.FALSE;
        } catch (NoSuchMethodException unused) {
            return Boolean.TRUE;
        } catch (SecurityException unused2) {
            return Boolean.FALSE;
        }
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ Boolean run() {
        return run();
    }
}
