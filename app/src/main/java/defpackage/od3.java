package defpackage;

import android.os.IBinder;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class od3 extends i52$a {
    public final Object a;

    public od3(Object obj) {
        this.a = obj;
    }

    public static Object y(i52 i52Var) {
        if (i52Var instanceof od3) {
            return ((od3) i52Var).a;
        }
        IBinder iBinderAsBinder = i52Var.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            wk5.a("Unexpected number of IObjectWrapper declared fields: ", declaredFields.length);
            return null;
        }
        ew3.k(field);
        if (field.isAccessible()) {
            xm5.a("IObjectWrapper declared field not private!");
            return null;
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
        } catch (NullPointerException e2) {
            throw new IllegalArgumentException("Binder object is null.", e2);
        }
    }

    public static i52 z(Object obj) {
        return new od3(obj);
    }
}
