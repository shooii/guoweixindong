package defpackage;

import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class o81 implements fi2 {
    public final Object b;
    public final int c;
    public final int d;
    public final Class e;
    public final Class f;
    public final fi2 g;
    public final Map h;
    public final jn3 i;
    public int j;

    public o81(Object obj, fi2 fi2Var, int i, int i2, Map map, Class cls, Class cls2, jn3 jn3Var) {
        this.b = cw3.d(obj);
        this.g = (fi2) cw3.e(fi2Var, "Signature must not be null");
        this.c = i;
        this.d = i2;
        this.h = (Map) cw3.d(map);
        this.e = (Class) cw3.e(cls, "Resource class must not be null");
        this.f = (Class) cw3.e(cls2, "Transcode class must not be null");
        this.i = (jn3) cw3.d(jn3Var);
    }

    @Override // defpackage.fi2
    public void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.fi2
    public boolean equals(Object obj) {
        if (obj instanceof o81) {
            o81 o81Var = (o81) obj;
            if (this.b.equals(o81Var.b) && this.g.equals(o81Var.g) && this.d == o81Var.d && this.c == o81Var.c && this.h.equals(o81Var.h) && this.e.equals(o81Var.e) && this.f.equals(o81Var.f) && this.i.equals(o81Var.i)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.fi2
    public int hashCode() {
        int i = this.j;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.b.hashCode();
        this.j = iHashCode;
        int iHashCode2 = (((((iHashCode * 31) + this.g.hashCode()) * 31) + this.c) * 31) + this.d;
        this.j = iHashCode2;
        int iHashCode3 = (iHashCode2 * 31) + this.h.hashCode();
        this.j = iHashCode3;
        int iHashCode4 = (iHashCode3 * 31) + this.e.hashCode();
        this.j = iHashCode4;
        int iHashCode5 = (iHashCode4 * 31) + this.f.hashCode();
        this.j = iHashCode5;
        int iHashCode6 = (iHashCode5 * 31) + this.i.hashCode();
        this.j = iHashCode6;
        return iHashCode6;
    }

    public String toString() {
        return "EngineKey{model=" + this.b + ", width=" + this.c + ", height=" + this.d + ", resourceClass=" + this.e + ", transcodeClass=" + this.f + ", signature=" + this.g + ", hashCode=" + this.j + ", transformations=" + this.h + ", options=" + this.i + '}';
    }
}
