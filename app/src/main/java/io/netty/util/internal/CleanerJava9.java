package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.AccessController;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class CleanerJava9 implements Cleaner {
    private static final Method INVOKE_CLEANER;
    private static final InternalLogger logger;

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    static {
        Throwable unsupportedOperationException;
        Method method;
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) CleanerJava9.class);
        logger = internalLoggerFactory;
        Throwable th = null;
        if (PlatformDependent0.hasUnsafe()) {
            Object objDoPrivileged = AccessController.doPrivileged(new CleanerJava9$1(ByteBuffer.allocateDirect(1)));
            if (objDoPrivileged instanceof Throwable) {
                unsupportedOperationException = (Throwable) objDoPrivileged;
            } else {
                method = (Method) objDoPrivileged;
            }
            if (th == null) {
                internalLoggerFactory.debug("java.nio.ByteBuffer.cleaner(): available");
            } else {
                internalLoggerFactory.debug("java.nio.ByteBuffer.cleaner(): unavailable", th);
            }
            INVOKE_CLEANER = method;
        }
        unsupportedOperationException = new UnsupportedOperationException("sun.misc.Unsafe unavailable");
        th = unsupportedOperationException;
        method = null;
        if (th == null) {
            internalLoggerFactory.debug("java.nio.ByteBuffer.cleaner(): available");
        } else {
            internalLoggerFactory.debug("java.nio.ByteBuffer.cleaner(): unavailable", th);
        }
        INVOKE_CLEANER = method;
    }

    public static /* synthetic */ Method access$000() {
        return INVOKE_CLEANER;
    }

    private static void freeDirectBufferPrivileged(ByteBuffer byteBuffer) {
        Exception exc = (Exception) AccessController.doPrivileged(new CleanerJava9$2(byteBuffer));
        if (exc != null) {
            PlatformDependent0.throwException(exc);
        }
    }

    public static boolean isSupported() {
        return INVOKE_CLEANER != null;
    }

    @Override // io.netty.util.internal.Cleaner
    public void freeDirectBuffer(ByteBuffer byteBuffer) {
        if (System.getSecurityManager() != null) {
            freeDirectBufferPrivileged(byteBuffer);
            return;
        }
        try {
            INVOKE_CLEANER.invoke(PlatformDependent0.UNSAFE, byteBuffer);
        } catch (Throwable th) {
            PlatformDependent0.throwException(th);
        }
    }
}
