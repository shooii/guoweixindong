package defpackage;

import android.text.Editable;
import android.text.Editable$Factory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b71 extends Editable$Factory {
    public static final Object a = new Object();
    public static volatile Editable$Factory b;
    public static Class c;

    public b71() {
        try {
            c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, b71.class.getClassLoader());
        } catch (Throwable unused) {
        }
    }

    public static Editable$Factory getInstance() {
        if (b == null) {
            synchronized (a) {
                try {
                    if (b == null) {
                        b = new b71();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    @Override // android.text.Editable$Factory
    public Editable newEditable(CharSequence charSequence) {
        Class cls = c;
        return cls != null ? gk4.c(cls, charSequence) : super.newEditable(charSequence);
    }
}
