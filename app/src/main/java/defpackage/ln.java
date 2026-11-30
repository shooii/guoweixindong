package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ln implements ng {
    public ng$a b;
    public ng$a c;
    public ng$a d;
    public ng$a e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public ln() {
        ByteBuffer byteBuffer = ng.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        ng$a ng_a = ng$a.e;
        this.d = ng_a;
        this.e = ng_a;
        this.b = ng_a;
        this.c = ng_a;
    }

    public final boolean a() {
        return this.g.hasRemaining();
    }

    public abstract ng$a b(ng$a ng_a);

    @Override // defpackage.ng
    public boolean d() {
        return this.h && this.g == ng.a;
    }

    @Override // defpackage.ng
    public ByteBuffer e() {
        ByteBuffer byteBuffer = this.g;
        this.g = ng.a;
        return byteBuffer;
    }

    @Override // defpackage.ng
    public final void f(ng$b ng_b) {
        this.g = ng.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        k(ng_b);
    }

    @Override // defpackage.ng
    public final ng$a h(ng$a ng_a) {
        this.d = ng_a;
        this.e = b(ng_a);
        return isActive() ? this.e : ng$a.e;
    }

    @Override // defpackage.ng
    public final void i() {
        this.h = true;
        l();
    }

    @Override // defpackage.ng
    public boolean isActive() {
        return this.e != ng$a.e;
    }

    public void k(ng$b ng_b) {
        c();
    }

    public final ByteBuffer n(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // defpackage.ng
    public final void reset() {
        ByteBuffer byteBuffer = ng.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        ng$a ng_a = ng$a.e;
        this.d = ng_a;
        this.e = ng_a;
        this.b = ng_a;
        this.c = ng_a;
        m();
    }

    public void c() {
    }

    public void l() {
    }

    public void m() {
    }
}
