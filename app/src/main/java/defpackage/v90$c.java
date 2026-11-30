package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v90$c extends v90 {
    public final char[] a;

    public v90$c(CharSequence charSequence) {
        char[] charArray = charSequence.toString().toCharArray();
        this.a = charArray;
        Arrays.sort(charArray);
    }

    @Override // defpackage.jw3
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        return super.e((Character) obj);
    }

    @Override // defpackage.v90
    public boolean m(char c) {
        return Arrays.binarySearch(this.a, c) >= 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CharMatcher.anyOf(\"");
        for (char c : this.a) {
            sb.append(v90.a(c));
        }
        sb.append("\")");
        return sb.toString();
    }
}
