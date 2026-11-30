package io.netty.util.internal;

import java.lang.reflect.Method;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class NativeLibraryLoader$2 implements PrivilegedAction<Class<?>> {
    final /* synthetic */ byte[] val$classBinary;
    final /* synthetic */ Class val$helper;
    final /* synthetic */ ClassLoader val$loader;

    public NativeLibraryLoader$2(ClassLoader classLoader, Class cls, byte[] bArr) {
        this.val$loader = classLoader;
        this.val$helper = cls;
        this.val$classBinary = bArr;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.security.PrivilegedAction
    public Class<?> run() {
        try {
            Class cls = Integer.TYPE;
            Method declaredMethod = ClassLoader.class.getDeclaredMethod("defineClass", String.class, byte[].class, cls, cls);
            declaredMethod.setAccessible(true);
            return (Class) declaredMethod.invoke(this.val$loader, this.val$helper.getName(), this.val$classBinary, 0, Integer.valueOf(this.val$classBinary.length));
        } catch (Exception e) {
            wk0.a("Define class failed!", e);
            return null;
        }
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ Class<?> run() {
        return run();
    }
}
