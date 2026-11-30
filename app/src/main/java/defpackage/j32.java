package defpackage;

import android.view.View;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class j32 implements Runnable {
    public final /* synthetic */ t32 a;
    public final /* synthetic */ ImageView b;
    public final /* synthetic */ View c;

    public /* synthetic */ j32(t32 t32Var, ImageView imageView, View view) {
        this.a = t32Var;
        this.b = imageView;
        this.c = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t32.e2(this.a, this.b, this.c);
    }
}
