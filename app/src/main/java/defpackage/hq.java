package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class hq {
    public final gq a;
    public mq b;

    public hq(gq gqVar) {
        if (gqVar != null) {
            this.a = gqVar;
        } else {
            xm5.a("Binarizer must be non-null.");
            throw null;
        }
    }

    public mq a() {
        mq mqVar = this.b;
        if (mqVar != null) {
            return mqVar;
        }
        mq mqVarB = this.a.b();
        this.b = mqVarB;
        return mqVarB;
    }

    public kq b(int i, kq kqVar) {
        return this.a.c(i, kqVar);
    }

    public int c() {
        return this.a.d();
    }

    public int d() {
        return this.a.f();
    }

    public boolean e() {
        return this.a.e().f();
    }

    public hq f() {
        return new hq(this.a.a(this.a.e().g()));
    }

    public String toString() {
        try {
            return a().toString();
        } catch (f53 unused) {
            return "";
        }
    }
}
