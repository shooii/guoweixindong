package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class z45 {
    public final Type a;
    public final Class b;

    public z45(Type type) {
        type.getClass();
        this.a = xp.r(type);
        this.b = xp.W(type);
    }

    public static Type a(Class cls, Class cls2) {
        return new kp3(cls, cls2);
    }

    public static z45 b(Type type) {
        return new z45$a(type);
    }

    public final Class c() {
        return this.b;
    }

    public final Type d() {
        return this.a;
    }

    public /* synthetic */ z45(Type type, z45$a z45_a) {
        this(type);
    }
}
