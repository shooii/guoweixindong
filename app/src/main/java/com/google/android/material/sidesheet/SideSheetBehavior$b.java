package com.google.android.material.sidesheet;

import android.view.View;
import defpackage.nh4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SideSheetBehavior$b {
    public int a;
    public boolean b;
    public final Runnable c = new nh4(this);
    public final /* synthetic */ SideSheetBehavior d;

    public SideSheetBehavior$b(SideSheetBehavior sideSheetBehavior) {
        this.d = sideSheetBehavior;
    }

    public static /* synthetic */ void a(SideSheetBehavior$b sideSheetBehavior$b) {
        sideSheetBehavior$b.b = false;
        SideSheetBehavior.e(sideSheetBehavior$b.d);
        if (SideSheetBehavior.c(sideSheetBehavior$b.d) == 2) {
            sideSheetBehavior$b.d.v(sideSheetBehavior$b.a);
        }
    }

    public void b(int i) {
        if (SideSheetBehavior.d(this.d) == null || SideSheetBehavior.d(this.d).get() == null) {
            return;
        }
        this.a = i;
        if (this.b) {
            return;
        }
        va5.V((View) SideSheetBehavior.d(this.d).get(), this.c);
        this.b = true;
    }
}
