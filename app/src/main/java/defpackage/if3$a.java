package defpackage;

import java.lang.invoke.MethodType;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class if3$a {
    public final Class a;
    public final Class b;
    public final String c;
    public final MethodType d;
    public final MethodType e;
    public final MethodType f;

    public if3$a(Class cls, Class cls2, String str) {
        this.a = cls;
        this.b = cls2;
        this.c = str;
        this.d = MethodType.methodType(cls);
        this.e = MethodType.methodType(cls2);
        this.f = MethodType.methodType((Class<?>) cls, (Class<?>) Object.class);
    }
}
