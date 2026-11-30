package defpackage;

import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class mh4 implements Runnable {
    public final /* synthetic */ SideSheetBehavior a;
    public final /* synthetic */ int b;

    public /* synthetic */ mh4(SideSheetBehavior sideSheetBehavior, int i) {
        this.a = sideSheetBehavior;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SideSheetBehavior.b(this.a, this.b);
    }
}
