package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.AccessController;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class CleanerJava6 implements Cleaner {
    private static final Field CLEANER_FIELD;
    private static final long CLEANER_FIELD_OFFSET;
    private static final Method CLEAN_METHOD;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) CleanerJava6.class);

    static {
        Field field;
        Method declaredMethod;
        Object object;
        long jObjectFieldOffset;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(1);
        long j = -1;
        Throwable th = null;
        try {
            Object objDoPrivileged = AccessController.doPrivileged(new CleanerJava6$1(byteBufferAllocateDirect));
            if (objDoPrivileged instanceof Throwable) {
                throw ((Throwable) objDoPrivileged);
            }
            field = (Field) objDoPrivileged;
            if (PlatformDependent.hasUnsafe()) {
                jObjectFieldOffset = PlatformDependent0.objectFieldOffset(field);
                object = PlatformDependent0.getObject(byteBufferAllocateDirect, jObjectFieldOffset);
            } else {
                object = field.get(byteBufferAllocateDirect);
                jObjectFieldOffset = -1;
            }
            declaredMethod = object.getClass().getDeclaredMethod("clean", null);
            declaredMethod.invoke(object, null);
            j = jObjectFieldOffset;
            if (th == null) {
                logger.debug("java.nio.ByteBuffer.cleaner(): available");
            } else {
                logger.debug("java.nio.ByteBuffer.cleaner(): unavailable", th);
            }
            CLEANER_FIELD = field;
            CLEANER_FIELD_OFFSET = j;
            CLEAN_METHOD = declaredMethod;
        } catch (Throwable th2) {
            field = null;
            declaredMethod = null;
            th = th2;
        }
    }

    public static /* synthetic */ void access$000(ByteBuffer byteBuffer) throws Exception {
        freeDirectBuffer0(byteBuffer);
    }

    private static void freeDirectBuffer0(ByteBuffer byteBuffer) throws Exception {
        long j = CLEANER_FIELD_OFFSET;
        Object object = j == -1 ? CLEANER_FIELD.get(byteBuffer) : PlatformDependent0.getObject(byteBuffer, j);
        if (object != null) {
            CLEAN_METHOD.invoke(object, null);
        }
    }

    private static void freeDirectBufferPrivileged(ByteBuffer byteBuffer) {
        Throwable th = (Throwable) AccessController.doPrivileged(new CleanerJava6$2(byteBuffer));
        if (th != null) {
            PlatformDependent0.throwException(th);
        }
    }

    public static boolean isSupported() {
        return (CLEANER_FIELD_OFFSET == -1 && CLEANER_FIELD == null) ? false : true;
    }

    @Override // io.netty.util.internal.Cleaner
    public void freeDirectBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer.isDirect()) {
            if (System.getSecurityManager() != null) {
                freeDirectBufferPrivileged(byteBuffer);
                return;
            }
            try {
                freeDirectBuffer0(byteBuffer);
            } catch (Throwable th) {
                PlatformDependent0.throwException(th);
            }
        }
    }
}
