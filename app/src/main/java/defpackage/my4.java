package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class my4 extends h0 {
    public final ly4 a = new ly4();

    public static /* synthetic */ boolean i(CharSequence charSequence, int i) {
        return j(charSequence, i);
    }

    public static boolean j(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt != '\t' && cCharAt != ' ') {
                if (cCharAt == '*') {
                    i4++;
                } else if (cCharAt == '-') {
                    i2++;
                } else {
                    if (cCharAt != '_') {
                        return false;
                    }
                    i3++;
                }
            }
            i++;
        }
        if (i2 >= 3 && i3 == 0 && i4 == 0) {
            return true;
        }
        if (i3 >= 3 && i2 == 0 && i4 == 0) {
            return true;
        }
        return i4 >= 3 && i2 == 0 && i3 == 0;
    }

    @Override // defpackage.is
    public cs e() {
        return this.a;
    }

    @Override // defpackage.is
    public es g(sp3 sp3Var) {
        return es.d();
    }
}
