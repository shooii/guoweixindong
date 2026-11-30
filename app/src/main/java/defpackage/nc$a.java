package defpackage;

import android.graphics.Typeface;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nc$a extends k74$e {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ WeakReference c;
    public final /* synthetic */ nc d;

    public nc$a(nc ncVar, int i, int i2, WeakReference weakReference) {
        this.d = ncVar;
        this.a = i;
        this.b = i2;
        this.c = weakReference;
    }

    @Override // defpackage.k74$e
    public void g(Typeface typeface) {
        int i = this.a;
        if (i != -1) {
            typeface = nc$f.a(typeface, i, (this.b & 2) != 0);
        }
        this.d.n(this.c, typeface);
    }

    @Override // defpackage.k74$e
    public void f(int i) {
    }
}
