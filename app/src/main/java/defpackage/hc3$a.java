package defpackage;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.function.Function;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hc3$a implements Function {
    public final Class a;
    public final Field b;
    public final long c;

    public hc3$a(Class cls) {
        this.a = cls;
        try {
            Field declaredField = cls.getDeclaredField("map");
            this.b = declaredField;
            this.c = md2.a.objectFieldOffset(declaredField);
        } catch (NoSuchFieldException e) {
            od2.a("field map not found", e);
            throw null;
        }
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        if (obj == null) {
            obj = new HashMap();
        }
        try {
            Unsafe unsafe = md2.a;
            Object objAllocateInstance = unsafe.allocateInstance(this.a);
            unsafe.putObject(objAllocateInstance, this.c, obj);
            return objAllocateInstance;
        } catch (InstantiationException e) {
            sj1.a("create ", this.a.getName(), e);
            return null;
        }
    }
}
