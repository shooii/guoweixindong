package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build$VERSION;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class pk0 {
    public static Context a(Context context) {
        int iB;
        Context applicationContext = context.getApplicationContext();
        int i = Build$VERSION.SDK_INT;
        if (i >= 34 && (iB = pk0$b.b(context)) != pk0$b.b(applicationContext)) {
            applicationContext = pk0$b.a(applicationContext, iB);
        }
        if (i >= 30) {
            String strB = pk0$a.b(context);
            if (!Objects.equals(strB, pk0$a.b(applicationContext))) {
                return pk0$a.a(applicationContext, strB);
            }
        }
        return applicationContext;
    }

    public static Application b(Context context) {
        for (Context contextA = a(context); contextA instanceof ContextWrapper; contextA = ((ContextWrapper) contextA).getBaseContext()) {
            if (contextA instanceof Application) {
                return (Application) contextA;
            }
        }
        return null;
    }
}
