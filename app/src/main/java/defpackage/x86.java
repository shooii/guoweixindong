package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class x86 extends d96 {
    public int b;
    public int c;
    public int d;

    public /* synthetic */ x86(byte[] bArr, int i, int i2, boolean z, u86 u86Var) {
        super(null);
        this.d = Integer.MAX_VALUE;
        this.b = 0;
    }

    public final int c(int i) {
        int i2 = this.d;
        this.d = 0;
        int i3 = this.b + this.c;
        this.b = i3;
        if (i3 <= 0) {
            this.c = 0;
            return i2;
        }
        this.c = i3;
        this.b = 0;
        return i2;
    }
}
