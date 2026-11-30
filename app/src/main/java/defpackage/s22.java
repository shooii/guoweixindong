package defpackage;

import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class s22 implements Runnable {
    public final /* synthetic */ t32 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ LinearLayout c;

    public /* synthetic */ s22(t32 t32Var, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.a = t32Var;
        this.b = linearLayout;
        this.c = linearLayout2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t32.c3(this.a, this.b, this.c);
    }
}
