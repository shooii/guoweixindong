package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jy$a implements Runnable {
    public final /* synthetic */ vr1$c a;
    public final /* synthetic */ Typeface b;
    public final /* synthetic */ jy c;

    public jy$a(jy jyVar, vr1$c vr1_c, Typeface typeface) {
        this.c = jyVar;
        this.a = vr1_c;
        this.b = typeface;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.b(this.b);
    }
}
