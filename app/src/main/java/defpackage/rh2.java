package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rh2 {
    public static final rh2 a = new rh2();

    public final hb5 a(Class cls) throws InvocationTargetException {
        cls.getClass();
        try {
            Object objNewInstance = cls.getDeclaredConstructor(null).newInstance(null);
            objNewInstance.getClass();
            return (hb5) objNewInstance;
        } catch (IllegalAccessException e) {
            z34.a("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            z34.a("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            z34.a("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
