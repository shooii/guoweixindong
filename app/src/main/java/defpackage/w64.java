package defpackage;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class w64 implements in0, hn0$a {
    public final in0$a a;
    public final mo0 b;
    public int c;
    public int d = -1;
    public fi2 e;
    public List f;
    public int g;
    public volatile h03$a h;
    public File i;
    public x64 j;

    public w64(mo0 mo0Var, in0$a in0_a) {
        this.b = mo0Var;
        this.a = in0_a;
    }

    private boolean a() {
        return this.g < this.f.size();
    }

    @Override // defpackage.in0
    public boolean b() {
        cy1.a("ResourceCacheGenerator.startNext");
        try {
            List listC = this.b.c();
            boolean z = false;
            if (listC.isEmpty()) {
                cy1.e();
                return false;
            }
            List listM = this.b.m();
            if (listM.isEmpty()) {
                if (File.class.equals(this.b.r())) {
                    cy1.e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.b.i() + " to " + this.b.r());
            }
            while (true) {
                if (this.f != null && a()) {
                    this.h = null;
                    while (!z && a()) {
                        List list = this.f;
                        int i = this.g;
                        this.g = i + 1;
                        this.h = ((h03) list.get(i)).b(this.i, this.b.t(), this.b.f(), this.b.k());
                        if (this.h != null && this.b.u(this.h.c.a())) {
                            this.h.c.d(this.b.l(), this);
                            z = true;
                        }
                    }
                    cy1.e();
                    return z;
                }
                int i2 = this.d + 1;
                this.d = i2;
                if (i2 >= listM.size()) {
                    int i3 = this.c + 1;
                    this.c = i3;
                    if (i3 >= listC.size()) {
                        cy1.e();
                        return false;
                    }
                    this.d = 0;
                }
                fi2 fi2Var = (fi2) listC.get(this.c);
                Class cls = (Class) listM.get(this.d);
                this.j = new x64(this.b.b(), fi2Var, this.b.p(), this.b.t(), this.b.f(), this.b.s(cls), cls, this.b.k());
                File fileA = this.b.d().a(this.j);
                this.i = fileA;
                if (fileA != null) {
                    this.e = fi2Var;
                    this.f = this.b.j(fileA);
                    this.g = 0;
                }
            }
        } catch (Throwable th) {
            cy1.e();
            throw th;
        }
    }

    @Override // defpackage.hn0$a
    public void c(Exception exc) {
        this.a.a(this.j, exc, this.h.c, qn0.RESOURCE_DISK_CACHE);
    }

    @Override // defpackage.in0
    public void cancel() {
        h03$a h03_a = this.h;
        if (h03_a != null) {
            h03_a.c.cancel();
        }
    }

    @Override // defpackage.hn0$a
    public void f(Object obj) {
        this.a.e(this.e, obj, this.h.c, qn0.RESOURCE_DISK_CACHE, this.j);
    }
}
