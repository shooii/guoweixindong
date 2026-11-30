package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ds1 {
    public static ds1 d = new ds1(null);
    public String a;
    public Throwable b;
    public Object[] c;

    public ds1(String str, Object[] objArr, Throwable th) {
        this.a = str;
        this.b = th;
        this.c = objArr;
    }

    public Object[] a() {
        return this.c;
    }

    public String b() {
        return this.a;
    }

    public Throwable c() {
        return this.b;
    }

    public ds1(String str) {
        this(str, null, null);
    }
}
