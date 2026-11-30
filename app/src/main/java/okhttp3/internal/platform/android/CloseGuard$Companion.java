package okhttp3.internal.platform.android;

import defpackage.ts0;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CloseGuard$Companion {
    public /* synthetic */ CloseGuard$Companion(ts0 ts0Var) {
        this();
    }

    public final CloseGuard get() throws NoSuchMethodException {
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls.getMethod("get", null);
            method2 = cls.getMethod("open", String.class);
            method = cls.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        return new CloseGuard(method3, method2, method);
    }

    private CloseGuard$Companion() {
    }
}
