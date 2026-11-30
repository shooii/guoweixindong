package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class km2$b {
    public final Object a;
    public final Throwable b;

    public km2$b(Object obj, Throwable th) {
        this.a = obj;
        this.b = th;
    }

    public static km2$b b(Object obj) {
        return new km2$b(obj, null);
    }

    public boolean a() {
        return this.b == null;
    }

    public Throwable c() {
        return this.b;
    }

    public Object d() {
        if (a()) {
            return this.a;
        }
        uk5.a("Result contains an error. Does not contain a value.");
        return null;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[Result: <");
        if (a()) {
            str = "Value: " + this.a;
        } else {
            str = "Error: " + this.b;
        }
        sb.append(str);
        sb.append(">]");
        return sb.toString();
    }
}
