package defpackage;

import android.hardware.Camera;
import android.hardware.Camera$AutoFocusCallback;
import android.os.Handler;
import android.os.Handler$Callback;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class pi {
    public static final String i = "pi";
    public static final Collection j;
    public boolean a;
    public boolean b;
    public final boolean c;
    public final Camera d;
    public Handler e;
    public int f = 1;
    public final Handler$Callback g;
    public final Camera$AutoFocusCallback h;

    static {
        ArrayList arrayList = new ArrayList(2);
        j = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    public pi(Camera camera, c60 c60Var) {
        pi$a pi_a = new pi$a(this);
        this.g = pi_a;
        this.h = new pi$b(this);
        this.e = new Handler(pi_a);
        this.d = camera;
        this.c = c60Var.c() && j.contains(camera.getParameters().getFocusMode());
        i();
    }

    public static /* synthetic */ int a(pi piVar) {
        return piVar.f;
    }

    public static /* synthetic */ void b(pi piVar) {
        piVar.h();
    }

    public static /* synthetic */ Handler c(pi piVar) {
        return piVar.e;
    }

    public static /* synthetic */ boolean d(pi piVar, boolean z) {
        piVar.b = z;
        return z;
    }

    public static /* synthetic */ void e(pi piVar) {
        piVar.f();
    }

    public final synchronized void f() {
        if (!this.a && !this.e.hasMessages(this.f)) {
            Handler handler = this.e;
            handler.sendMessageDelayed(handler.obtainMessage(this.f), 2000L);
        }
    }

    public final void g() {
        this.e.removeMessages(this.f);
    }

    public final void h() {
        if (!this.c || this.a || this.b) {
            return;
        }
        try {
            this.d.autoFocus(this.h);
            this.b = true;
        } catch (RuntimeException e) {
            Log.w(i, "Unexpected exception while focusing", e);
            f();
        }
    }

    public void i() {
        this.a = false;
        h();
    }

    public void j() {
        this.a = true;
        this.b = false;
        g();
        if (this.c) {
            try {
                this.d.cancelAutoFocus();
            } catch (RuntimeException e) {
                Log.w(i, "Unexpected exception while cancelling focusing", e);
            }
        }
    }
}
