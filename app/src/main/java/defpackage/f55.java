package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class f55 {
    public static final h55 a = new g55();
    public static final sp2 b = new sp2(16);

    public static Typeface a(Context context, Typeface typeface, int i) {
        if (context != null) {
            return Typeface.create(typeface, i);
        }
        xm5.a("Context cannot be null");
        return null;
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, vr1$b[] vr1_bArr, int i) {
        return a.b(context, cancellationSignal, vr1_bArr, i);
    }

    public static Typeface c(Context context, ur1$b ur1_b, Resources resources, int i, String str, int i2, int i3, k74$e k74_e, Handler handler, boolean z) {
        Typeface typefaceA;
        if (ur1_b instanceof ur1$e) {
            ur1$e ur1_e = (ur1$e) ur1_b;
            Typeface typefaceG = g(ur1_e.c());
            if (typefaceG != null) {
                if (k74_e != null) {
                    k74_e.d(typefaceG, handler);
                }
                return typefaceG;
            }
            typefaceA = vr1.c(context, ur1_e.b(), i3, !z ? k74_e != null : ur1_e.a() != 0, z ? ur1_e.d() : -1, k74$e.e(handler), new f55$a(k74_e));
        } else {
            typefaceA = a.a(context, (ur1$c) ur1_b, resources, i3);
            if (k74_e != null) {
                if (typefaceA != null) {
                    k74_e.d(typefaceA, handler);
                } else {
                    k74_e.c(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            b.d(e(resources, i, str, i2, i3), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface d(Context context, Resources resources, int i, String str, int i2, int i3) {
        Typeface typefaceC = a.c(context, resources, i, str, i3);
        if (typefaceC != null) {
            b.d(e(resources, i, str, i2, i3), typefaceC);
        }
        return typefaceC;
    }

    public static String e(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }

    public static Typeface f(Resources resources, int i, String str, int i2, int i3) {
        return (Typeface) b.c(e(resources, i, str, i2, i3));
    }

    public static Typeface g(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }
}
