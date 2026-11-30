package defpackage;

import android.content.Context;
import android.content.res.Resources$NotFoundException;
import android.content.res.Resources$Theme;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class o31 {
    public static volatile boolean a = true;

    public static Drawable a(Context context, int i, Resources$Theme resources$Theme) {
        return c(context, context, i, resources$Theme);
    }

    public static Drawable b(Context context, Context context2, int i) {
        return c(context, context2, i, null);
    }

    public static Drawable c(Context context, Context context2, int i, Resources$Theme resources$Theme) {
        try {
            if (a) {
                return e(context2, i, resources$Theme);
            }
        } catch (Resources$NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return mk0.d(context2, i);
        } catch (NoClassDefFoundError unused2) {
            a = false;
        }
        if (resources$Theme == null) {
            resources$Theme = context2.getTheme();
        }
        return d(context2, i, resources$Theme);
    }

    public static Drawable d(Context context, int i, Resources$Theme resources$Theme) {
        return k74.e(context.getResources(), i, resources$Theme);
    }

    public static Drawable e(Context context, int i, Resources$Theme resources$Theme) {
        if (resources$Theme != null) {
            ok0 ok0Var = new ok0(context, resources$Theme);
            ok0Var.a(resources$Theme.getResources().getConfiguration());
            context = ok0Var;
        }
        return ic.b(context, i);
    }
}
