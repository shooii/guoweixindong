package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build$VERSION;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class l55 {
    public static Typeface a(Context context, Typeface typeface) {
        return b(context.getResources().getConfiguration(), typeface);
    }

    public static Typeface b(Configuration configuration, Typeface typeface) {
        int iA;
        if (Build$VERSION.SDK_INT < 31 || (iA = k55.a(configuration)) == Integer.MAX_VALUE || iA == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, zs2.a(typeface.getWeight() + k55.a(configuration), 1, 1000), typeface.isItalic());
    }
}
