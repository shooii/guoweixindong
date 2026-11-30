package defpackage;

import android.app.Application;
import androidx.lifecycle.q;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class zb4 {
    public static final List a = hf0.n(new Class[]{Application.class, q.class});
    public static final List b = gf0.e(q.class);

    public static final /* synthetic */ List a() {
        return a;
    }

    public static final /* synthetic */ List b() {
        return b;
    }

    public static final Constructor c(Class cls, List list) {
        cls.getClass();
        list.getClass();
        Iterator itA = ld.a(cls.getConstructors());
        while (itA.hasNext()) {
            Constructor constructor = (Constructor) itA.next();
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            parameterTypes.getClass();
            List listG = be.G(parameterTypes);
            if (nc2.a(list, listG)) {
                return constructor;
            }
            if (list.size() == listG.size() && listG.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final hb5 d(Class cls, Constructor constructor, Object... objArr) {
        cls.getClass();
        constructor.getClass();
        objArr.getClass();
        try {
            return (hb5) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            z34.a("Failed to access ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            a44.a("A ", cls, " cannot be instantiated.", e2);
            return null;
        } catch (InvocationTargetException e3) {
            uy4.a("An exception happened in constructor of " + cls, e3.getCause());
            return null;
        }
    }
}
