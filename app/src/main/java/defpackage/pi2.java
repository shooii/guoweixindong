package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class pi2 implements oi2 {
    final String[] excludes;
    final String[] includes;

    public pi2(String[] strArr, String[] strArr2) {
        if (strArr != null) {
            String[] strArr3 = new String[strArr.length];
            this.includes = strArr3;
            System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
            Arrays.sort(strArr3);
        } else {
            this.includes = null;
        }
        if (strArr2 == null) {
            this.excludes = null;
            return;
        }
        String[] strArr4 = new String[strArr2.length];
        this.excludes = strArr4;
        System.arraycopy(strArr2, 0, strArr4, 0, strArr2.length);
        Arrays.sort(strArr4);
    }

    @Override // defpackage.oi2
    public boolean apply(String str) {
        String[] strArr = this.excludes;
        if (strArr != null) {
            return Arrays.binarySearch(strArr, str) < 0;
        }
        String[] strArr2 = this.includes;
        return strArr2 != null && Arrays.binarySearch(strArr2, str) >= 0;
    }
}
