package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ov4$c implements Comparable {
    public final int a;
    public final int b;
    public final String c;
    public final String d;

    public ov4$c(int i, int i2, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
    }

    public int a(ov4$c ov4_c) {
        int i = this.a - ov4_c.a;
        return i == 0 ? this.b - ov4_c.b : i;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return a((ov4$c) obj);
    }
}
