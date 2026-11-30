package okio;

import defpackage.da0;
import defpackage.ev1;
import defpackage.f92;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class _JvmPlatformKt {
    public static final byte[] asUtf8ToByteArray(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(da0.b);
        bytes.getClass();
        return bytes;
    }

    public static final ReentrantLock newLock() {
        return new ReentrantLock();
    }

    public static final String toUtf8String(byte[] bArr) {
        bArr.getClass();
        return new String(bArr, da0.b);
    }

    public static final <T> T withLock(ReentrantLock reentrantLock, ev1 ev1Var) {
        reentrantLock.getClass();
        ev1Var.getClass();
        reentrantLock.lock();
        try {
            return (T) ev1Var.invoke();
        } finally {
            f92.b(1);
            reentrantLock.unlock();
            f92.a(1);
        }
    }
}
