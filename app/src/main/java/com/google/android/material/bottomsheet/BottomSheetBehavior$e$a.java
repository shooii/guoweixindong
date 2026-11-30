package com.google.android.material.bottomsheet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BottomSheetBehavior$e$a implements Runnable {
    public final /* synthetic */ BottomSheetBehavior$e a;

    public BottomSheetBehavior$e$a(BottomSheetBehavior$e bottomSheetBehavior$e) {
        this.a = bottomSheetBehavior$e;
    }

    @Override // java.lang.Runnable
    public void run() {
        BottomSheetBehavior$e.a(this.a, false);
        this.a.d.getClass();
        BottomSheetBehavior$e bottomSheetBehavior$e = this.a;
        BottomSheetBehavior bottomSheetBehavior = bottomSheetBehavior$e.d;
        if (bottomSheetBehavior.M == 2) {
            bottomSheetBehavior.F(BottomSheetBehavior$e.b(bottomSheetBehavior$e));
        }
    }
}
