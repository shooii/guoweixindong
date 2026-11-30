package defpackage;

import android.content.Context;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ih0 {
    public final Object a;
    public final ih0$c b;

    public ih0(Object obj, ih0$c ih0_c) {
        this.a = obj;
        this.b = ih0_c;
    }

    public static ih0 b(Context context, Class cls) {
        return new ih0(context, new ih0$b(cls, null));
    }

    public static ComponentRegistrar c(String str) {
        try {
            Class<?> cls = Class.forName(str);
            if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
            }
            throw new tc2(String.format("Class %s is not an instance of %s", str, "com.google.firebase.components.ComponentRegistrar"));
        } catch (ClassNotFoundException unused) {
            Log.w("ComponentDiscovery", String.format("Class %s is not an found.", str));
            return null;
        } catch (IllegalAccessException e) {
            throw new tc2(String.format("Could not instantiate %s.", str), e);
        } catch (InstantiationException e2) {
            throw new tc2(String.format("Could not instantiate %s.", str), e2);
        } catch (NoSuchMethodException e3) {
            throw new tc2(String.format("Could not instantiate %s", str), e3);
        } catch (InvocationTargetException e4) {
            throw new tc2(String.format("Could not instantiate %s", str), e4);
        }
    }

    public static /* synthetic */ ComponentRegistrar d(String str) {
        return c(str);
    }

    public List a() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.b.a(this.a).iterator();
        while (it.hasNext()) {
            arrayList.add(hh0.a((String) it.next()));
        }
        return arrayList;
    }
}
