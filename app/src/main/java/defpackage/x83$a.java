package defpackage;

import java.lang.invoke.MethodType;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class x83$a {
    public final Class a;
    public final MethodType b;
    public final MethodType c;
    public final MethodType d;

    public x83$a(Class cls, Class cls2) {
        this.a = cls;
        Class cls3 = Void.TYPE;
        this.b = MethodType.methodType(cls3, Object.class, cls);
        this.c = MethodType.methodType((Class<?>) cls3, (Class<?>) cls);
        this.d = MethodType.methodType(cls2);
    }
}
