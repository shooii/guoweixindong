package androidx.emoji2.text;

import android.content.Context;
import android.database.ContentObserver;
import android.graphics.Typeface;
import defpackage.rr1;
import defpackage.vr1;
import defpackage.vr1$a;
import defpackage.vr1$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$a {
    public Typeface a(Context context, vr1$b vr1_b) {
        return vr1.a(context, null, new vr1$b[]{vr1_b});
    }

    public vr1$a b(Context context, rr1 rr1Var) {
        return vr1.b(context, null, rr1Var);
    }

    public void c(Context context, ContentObserver contentObserver) {
        context.getContentResolver().unregisterContentObserver(contentObserver);
    }
}
