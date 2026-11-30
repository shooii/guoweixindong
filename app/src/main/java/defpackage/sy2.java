package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class sy2 {
    public final int a;
    public final int b;
    public boolean e;
    public final StringBuilder d = new StringBuilder();
    public int c = 0;

    public sy2(int i, int i2) {
        this.b = i;
        this.a = i2;
        this.e = i2 == 0;
    }

    public String a() {
        return this.d.length() != 0 ? this.d.substring(1) : "";
    }

    public void b(String str, int i) {
        int i2 = this.b;
        if (i < i2 || i >= i2 + this.a) {
            return;
        }
        if (!str.equals("arg" + this.c)) {
            this.e = true;
        }
        this.d.append(',');
        this.d.append(str);
        this.c++;
    }
}
