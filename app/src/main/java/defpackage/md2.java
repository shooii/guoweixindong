package defpackage;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles$Lookup;
import java.lang.invoke.MethodType;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class md2 {
    public static final MethodHandle A;
    public static final Predicate B;
    public static final MethodHandles$Lookup C;
    public static volatile MethodHandle D;
    public static volatile boolean E;
    public static volatile Throwable F;
    public static volatile Throwable G;
    public static final AtomicInteger H;
    public static final Unsafe a;
    public static final long b;
    public static final int c;
    public static final Byte d;
    public static final Byte e;
    public static final Field f;
    public static final long g;
    public static volatile boolean h;
    public static final long i;
    public static final Field j;
    public static final long k;
    public static volatile boolean l;
    public static final Class m;
    public static final Class n;
    public static final boolean o;
    public static final boolean p;
    public static final boolean q;
    public static final boolean r;
    public static final Class s;
    public static final boolean t;
    public static final boolean u;
    public static final int v;
    public static final BiFunction w;
    public static final BiFunction x;
    public static final ToIntFunction y;
    public static final Function z;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:158:0x0097
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    static {
        /*
            Method dump skipped, instruction units count: 808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.md2.<clinit>():void");
    }

    public static /* synthetic */ int a(String str) {
        return 1;
    }

    public static char[] b(String str) {
        if (!h) {
            try {
                return (char[]) a.getObject(str, g);
            } catch (Exception unused) {
                h = true;
            }
        }
        return str.toCharArray();
    }

    public static boolean c(Class cls) {
        Class cls2 = m;
        if (cls2 != null && cls2.isAssignableFrom(cls)) {
            return true;
        }
        Class cls3 = n;
        return cls3 != null && cls3.isAssignableFrom(cls);
    }

    public static void d(Throwable th) {
        H.incrementAndGet();
        G = th;
    }

    public static MethodHandles$Lookup e(Class cls) {
        if (!E) {
            try {
                MethodHandle methodHandleFindConstructor = D;
                int i2 = c;
                Class cls2 = Integer.TYPE;
                Class cls3 = Void.TYPE;
                if (i2 < 15) {
                    if (methodHandleFindConstructor == null) {
                        methodHandleFindConstructor = C.findConstructor(MethodHandles$Lookup.class, MethodType.methodType(cls3, Class.class, cls2));
                        D = methodHandleFindConstructor;
                    }
                    return (MethodHandles$Lookup) methodHandleFindConstructor.invoke(cls, r ? 31 : -1);
                }
                if (methodHandleFindConstructor == null) {
                    methodHandleFindConstructor = C.findConstructor(MethodHandles$Lookup.class, MethodType.methodType(cls3, Class.class, Class.class, cls2));
                    D = methodHandleFindConstructor;
                }
                return (MethodHandles$Lookup) methodHandleFindConstructor.invoke(cls, null, -1);
            } catch (Throwable unused) {
                E = true;
            }
        }
        return C.in(cls);
    }
}
