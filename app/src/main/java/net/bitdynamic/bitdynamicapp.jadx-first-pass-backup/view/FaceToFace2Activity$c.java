package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Handler;
import android.os.Looper;
import defpackage.mf1;
import defpackage.nf1;
import defpackage.of1;
import defpackage.rz2.b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FaceToFace2Activity$c implements rz2.b {
    public final /* synthetic */ int a;
    public final /* synthetic */ FaceToFace2Activity b;

    public FaceToFace2Activity$c(FaceToFace2Activity faceToFace2Activity, int i) {
        this.b = faceToFace2Activity;
        this.a = i;
    }

    public static /* synthetic */ void d(FaceToFace2Activity$c faceToFace2Activity.c) {
        faceToFace2Activity.c.h();
    }

    public static /* synthetic */ void e(FaceToFace2Activity$c faceToFace2Activity.c) {
        faceToFace2Activity.c.i();
    }

    public static /* synthetic */ void f(FaceToFace2Activity$c faceToFace2Activity.c) {
        faceToFace2Activity.c.g();
    }

    @Override // defpackage.rz2.b
    public void a() {
        new Handler(Looper.getMainLooper()).postDelayed(new mf1(this), 500L);
    }

    @Override // defpackage.rz2.b
    public void b(String str) {
        if (str == null || str.trim().equals("")) {
            return;
        }
        FaceToFace2Activity.I1(this.b, this.a, str);
    }

    @Override // defpackage.rz2.b
    public void c(String str) {
        FaceToFace2Activity.F1(this.b, false);
        this.b.runOnUiThread(new of1(this));
        if (str == null || str.trim().equals("")) {
            FaceToFace2Activity.J1(this.b);
            return;
        }
        FaceToFace2Activity.G1(this.b, true);
        FaceToFace2Activity.I1(this.b, this.a, str);
        int i = this.a;
        FaceToFace2Activity faceToFace2Activity = this.b;
        if (i == 1) {
            FaceToFace2Activity.L1(faceToFace2Activity, FaceToFace2Activity.u1(faceToFace2Activity), FaceToFace2Activity.C1(this.b), FaceToFace2Activity.y1(this.b));
        } else {
            FaceToFace2Activity.L1(faceToFace2Activity, FaceToFace2Activity.u1(faceToFace2Activity), FaceToFace2Activity.y1(this.b), FaceToFace2Activity.C1(this.b));
        }
    }

    public final /* synthetic */ void g() {
        if (FaceToFace2Activity.w1(this.b)) {
            FaceToFace2Activity.J1(this.b);
            if (FaceToFace2Activity.x1(this.b) || FaceToFace2Activity.u1(this.b) == null) {
                return;
            }
            FaceToFace2Activity.z1(this.b).remove(FaceToFace2Activity.z1(this.b).size() - 1);
        }
    }

    public final /* synthetic */ void h() {
        FaceToFace2Activity.D1(this.b).c();
    }

    public final /* synthetic */ void i() {
        if (FaceToFace2Activity.w1(this.b)) {
            FaceToFace2Activity.J1(this.b);
            if (FaceToFace2Activity.x1(this.b) || FaceToFace2Activity.u1(this.b) == null) {
                return;
            }
            FaceToFace2Activity.z1(this.b).remove(FaceToFace2Activity.z1(this.b).size() - 1);
        }
    }

    @Override // defpackage.rz2.b
    public void onCanceled() {
        new Handler(Looper.getMainLooper()).postDelayed(new nf1(this), 500L);
    }
}
