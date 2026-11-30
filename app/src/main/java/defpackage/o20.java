package defpackage;

import android.hardware.camera2.CameraManager$AvailabilityCallback;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o20 extends m0 {
    public static final o20$a i = new o20$a(null);
    public final d50 f;
    public final Executor g;
    public CameraManager$AvailabilityCallback h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o20(List list, d50 d50Var, Executor executor) {
        super(list);
        list.getClass();
        d50Var.getClass();
        executor.getClass();
        this.f = d50Var;
        this.g = executor;
    }

    public static void k(o20 o20Var, iy$a iy_a) {
        try {
            String[] strArrD = o20Var.f.d();
            strArrD.getClass();
            ArrayList arrayList = new ArrayList(strArrD.length);
            for (String str : strArrD) {
                u40$a u40_a = u40.c;
                str.getClass();
                arrayList.add(u40$a.d(u40_a, str, null, null, 6, null));
            }
            pf0.b0(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
            o20Var.h(arrayList);
            iy_a.c(arrayList);
        } catch (s20 e) {
            Log.e("Camera2PresenceSrc", "[FetchData] Failed to get camera list for refresh.", e);
            l60 l60VarA = m60.a(e);
            l60VarA.getClass();
            o20Var.i(l60VarA);
            iy_a.f(l60VarA);
        }
    }

    public static Object l(o20 o20Var, iy$a iy_a) {
        iy_a.getClass();
        o20Var.g.execute(new n20(o20Var, iy_a));
        return "FetchData for CameraAvailability";
    }

    public static final /* synthetic */ void m(o20 o20Var, yl2 yl2Var) {
        o20Var.n(yl2Var);
    }

    @Override // defpackage.gi3
    public yl2 a() {
        yl2 yl2VarA = iy.a(new m20(this));
        yl2VarA.getClass();
        return yl2VarA;
    }

    @Override // defpackage.m0
    public void f() {
        if (this.h != null) {
            Log.w("Camera2PresenceSrc", "Monitoring already started. Unregistering existing callback.");
            g();
        }
        o20$b o20_b = new o20$b(this);
        this.h = o20_b;
        this.f.g(this.g, o20_b);
        n(a());
    }

    @Override // defpackage.m0
    public void g() {
        CameraManager$AvailabilityCallback cameraManager$AvailabilityCallback = this.h;
        if (cameraManager$AvailabilityCallback != null) {
            try {
                try {
                    this.f.h(cameraManager$AvailabilityCallback);
                    y55 y55Var = y55.a;
                } catch (Exception e) {
                    Log.w("Camera2PresenceSrc", "Failed to unregister system availability callback.", e);
                }
            } finally {
                this.h = null;
            }
        }
    }

    public final void n(yl2 yl2Var) {
        vw1.z(yl2Var);
    }
}
