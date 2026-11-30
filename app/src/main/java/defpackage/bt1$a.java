package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.g;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bt1$a extends ht1 implements sl3, nm3, am3, em3, ob5, hl3, g3, yb4, ut1, uw2 {
    public final /* synthetic */ bt1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt1$a(bt1 bt1Var) {
        super(bt1Var);
        this.f = bt1Var;
    }

    public void A() {
        this.f.T();
    }

    public bt1 B() {
        return this.f;
    }

    @Override // defpackage.ut1
    public void a(qt1 qt1Var, ws1 ws1Var) {
        this.f.g0(ws1Var);
    }

    @Override // defpackage.uw2
    public void b(bx2 bx2Var) {
        this.f.b(bx2Var);
    }

    @Override // defpackage.dt1
    public View d(int i) {
        return this.f.findViewById(i);
    }

    @Override // defpackage.dt1
    public boolean e() {
        Window window = this.f.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // defpackage.em3
    public void f(yj0 yj0Var) {
        this.f.f(yj0Var);
    }

    @Override // defpackage.g3
    public f3 g() {
        return this.f.g();
    }

    @Override // defpackage.uk2
    public g getLifecycle() {
        return this.f.x;
    }

    @Override // defpackage.ob5
    public nb5 i() {
        return this.f.i();
    }

    @Override // defpackage.yb4
    public tb4 j() {
        return this.f.j();
    }

    @Override // defpackage.sl3
    public void m(yj0 yj0Var) {
        this.f.m(yj0Var);
    }

    @Override // defpackage.am3
    public void n(yj0 yj0Var) {
        this.f.n(yj0Var);
    }

    @Override // defpackage.ht1
    public void o(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f.dump(str, fileDescriptor, printWriter, strArr);
    }

    @Override // defpackage.hl3
    public fl3 p() {
        return this.f.p();
    }

    @Override // defpackage.ht1
    public /* bridge */ /* synthetic */ Object q() {
        return B();
    }

    @Override // defpackage.ht1
    public LayoutInflater r() {
        return this.f.getLayoutInflater().cloneInContext(this.f);
    }

    @Override // defpackage.am3
    public void s(yj0 yj0Var) {
        this.f.s(yj0Var);
    }

    @Override // defpackage.nm3
    public void t(yj0 yj0Var) {
        this.f.t(yj0Var);
    }

    @Override // defpackage.nm3
    public void u(yj0 yj0Var) {
        this.f.u(yj0Var);
    }

    @Override // defpackage.uw2
    public void w(bx2 bx2Var) {
        this.f.w(bx2Var);
    }

    @Override // defpackage.sl3
    public void x(yj0 yj0Var) {
        this.f.x(yj0Var);
    }

    @Override // defpackage.ht1
    public void y() {
        A();
    }

    @Override // defpackage.em3
    public void z(yj0 yj0Var) {
        this.f.z(yj0Var);
    }
}
