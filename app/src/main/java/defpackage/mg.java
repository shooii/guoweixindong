package defpackage;

import com.google.common.collect.p;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mg {
    public final p a;
    public final List b = new ArrayList();
    public ByteBuffer[] c = new ByteBuffer[0];
    public ng$a d;
    public ng$a e;
    public boolean f;

    public mg(p pVar) {
        this.a = pVar;
        ng$a ng_a = ng$a.e;
        this.d = ng_a;
        this.e = ng_a;
        this.f = false;
    }

    public ng$a a(ng$a ng_a) throws ng$c {
        if (ng_a.equals(ng$a.e)) {
            throw new ng$c(ng_a);
        }
        for (int i = 0; i < this.a.size(); i++) {
            ng ngVar = (ng) this.a.get(i);
            ng$a ng_aH = ngVar.h(ng_a);
            if (ngVar.isActive()) {
                fw3.s(!ng_aH.equals(ng$a.e));
                ng_a = ng_aH;
            }
        }
        this.e = ng_a;
        return ng_a;
    }

    public void b() {
        c(ng$b.b);
    }

    public void c(ng$b ng_b) {
        this.b.clear();
        this.d = this.e;
        this.f = false;
        long j = ng_b.a;
        for (int i = 0; i < this.a.size(); i++) {
            ng ngVar = (ng) this.a.get(i);
            ngVar.f(new ng$b(j));
            if (ngVar.isActive()) {
                j = ngVar.j(j);
                fw3.s(j >= 0);
                this.b.add(ngVar);
            }
        }
        this.c = new ByteBuffer[this.b.size()];
        for (int i2 = 0; i2 <= d(); i2++) {
            this.c[i2] = ((ng) this.b.get(i2)).e();
        }
    }

    public final int d() {
        return this.c.length - 1;
    }

    public ByteBuffer e() {
        if (!g()) {
            return ng.a;
        }
        ByteBuffer byteBuffer = this.c[d()];
        if (byteBuffer.hasRemaining()) {
            return byteBuffer;
        }
        h(ng.a);
        return this.c[d()];
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mg)) {
            return false;
        }
        mg mgVar = (mg) obj;
        if (this.a.size() != mgVar.a.size()) {
            return false;
        }
        for (int i = 0; i < this.a.size(); i++) {
            if (this.a.get(i) != mgVar.a.get(i)) {
                return false;
            }
        }
        return true;
    }

    public boolean f() {
        return this.f && ((ng) this.b.get(d())).d() && !this.c[d()].hasRemaining();
    }

    public boolean g() {
        return !this.b.isEmpty();
    }

    public final void h(ByteBuffer byteBuffer) {
        boolean z;
        for (boolean z2 = true; z2; z2 = z) {
            z = false;
            for (int i = 0; i <= d(); i++) {
                if (!this.c[i].hasRemaining()) {
                    ng ngVar = (ng) this.b.get(i);
                    if (!ngVar.d()) {
                        ByteBuffer byteBuffer2 = i > 0 ? this.c[i - 1] : byteBuffer.hasRemaining() ? byteBuffer : ng.a;
                        long jRemaining = byteBuffer2.remaining();
                        ngVar.g(byteBuffer2);
                        this.c[i] = ngVar.e();
                        z |= jRemaining - ((long) byteBuffer2.remaining()) > 0 || this.c[i].hasRemaining();
                    } else if (!this.c[i].hasRemaining() && i < d()) {
                        ((ng) this.b.get(i + 1)).i();
                    }
                }
            }
        }
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public void i() {
        if (!g() || this.f) {
            return;
        }
        this.f = true;
        ((ng) this.b.get(0)).i();
    }

    public void j(ByteBuffer byteBuffer) {
        if (!g() || this.f) {
            return;
        }
        h(byteBuffer);
    }

    public void k() {
        for (int i = 0; i < this.a.size(); i++) {
            ng ngVar = (ng) this.a.get(i);
            ngVar.f(ng$b.b);
            ngVar.reset();
        }
        this.b.clear();
        this.c = new ByteBuffer[0];
        ng$a ng_a = ng$a.e;
        this.d = ng_a;
        this.e = ng_a;
        this.f = false;
    }
}
