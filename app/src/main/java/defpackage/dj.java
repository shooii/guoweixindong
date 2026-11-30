package defpackage;

import android.util.Size;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dj extends e80$c {
    public final Size f;
    public final int g;
    public final List h;
    public final boolean i;
    public final zv3 j;
    public final c61 k;
    public final c61 l;

    public dj(Size size, int i, List list, boolean z, o72 o72Var, zv3 zv3Var, c61 c61Var, c61 c61Var2) {
        if (size == null) {
            lj5.a("Null size");
            throw null;
        }
        this.f = size;
        this.g = i;
        if (list == null) {
            lj5.a("Null outputFormats");
            throw null;
        }
        this.h = list;
        this.i = z;
        this.j = zv3Var;
        if (c61Var == null) {
            lj5.a("Null requestEdge");
            throw null;
        }
        this.k = c61Var;
        if (c61Var2 != null) {
            this.l = c61Var2;
        } else {
            lj5.a("Null errorEdge");
            throw null;
        }
    }

    @Override // defpackage.e80$c
    public c61 b() {
        return this.l;
    }

    @Override // defpackage.e80$c
    public o72 c() {
        return null;
    }

    @Override // defpackage.e80$c
    public int d() {
        return this.g;
    }

    @Override // defpackage.e80$c
    public List e() {
        return this.h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e80$c) {
            e80$c e80_c = (e80$c) obj;
            if (this.f.equals(e80_c.k()) && this.g == e80_c.d() && this.h.equals(e80_c.e()) && this.i == e80_c.m()) {
                e80_c.c();
                e80_c.f();
                if (this.k.equals(e80_c.h()) && this.l.equals(e80_c.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.e80$c
    public zv3 f() {
        return this.j;
    }

    @Override // defpackage.e80$c
    public c61 h() {
        return this.k;
    }

    public int hashCode() {
        return this.l.hashCode() ^ ((((((((((((this.f.hashCode() ^ 1000003) * 1000003) ^ this.g) * 1000003) ^ this.h.hashCode()) * 1000003) ^ (this.i ? 1231 : 1237)) * (-721379959)) ^ 0) * 1000003) ^ this.k.hashCode()) * 1000003);
    }

    @Override // defpackage.e80$c
    public Size k() {
        return this.f;
    }

    @Override // defpackage.e80$c
    public boolean m() {
        return this.i;
    }

    public String toString() {
        return "In{size=" + this.f + ", inputFormat=" + this.g + ", outputFormats=" + this.h + ", virtualCamera=" + this.i + ", imageReaderProxyProvider=null, postviewSettings=" + this.j + ", requestEdge=" + this.k + ", errorEdge=" + this.l + "}";
    }
}
