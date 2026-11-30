package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class wl4$b$a extends wl4$c {
    public final /* synthetic */ wl4$b h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wl4$b$a(wl4$b wl4_b, wl4 wl4Var, CharSequence charSequence) {
        super(wl4Var, charSequence);
        this.h = wl4_b;
    }

    @Override // defpackage.wl4$c
    public int e(int i) {
        return i + this.h.a.length();
    }

    @Override // defpackage.wl4$c
    public int f(int i) {
        int length = this.h.a.length();
        int length2 = this.c.length() - length;
        while (i <= length2) {
            for (int i2 = 0; i2 < length; i2++) {
                if (this.c.charAt(i2 + i) != this.h.a.charAt(i2)) {
                    i++;
                }
            }
            return i;
        }
        return -1;
    }
}
