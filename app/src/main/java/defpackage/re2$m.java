package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re2$m extends re2$g {
    public final String g;
    public final String h;
    public final String[] i;
    public final int j;
    public final boolean k;

    public re2$m(String str, long j, String str2, String str3, String[] strArr, boolean z) {
        super(str, j);
        this.g = str2;
        this.h = str3;
        this.i = strArr;
        this.k = z;
        int length = str2 != null ? str2.length() : 0;
        length = str3 != null ? length + str3.length() : length;
        if (strArr != null) {
            for (String str4 : strArr) {
                length += str4.length();
            }
        }
        this.j = length;
    }

    @Override // defpackage.re2$g
    public boolean i(Object obj) {
        int length;
        if (!(obj instanceof String)) {
            return false;
        }
        String str = (String) obj;
        if (str.length() < this.j) {
            return this.k;
        }
        String str2 = this.g;
        if (str2 == null) {
            length = 0;
        } else {
            if (!str.startsWith(str2)) {
                return this.k;
            }
            length = this.g.length();
        }
        String[] strArr = this.i;
        if (strArr != null) {
            for (String str3 : strArr) {
                int iIndexOf = str.indexOf(str3, length);
                if (iIndexOf == -1) {
                    return this.k;
                }
                length = iIndexOf + str3.length();
            }
        }
        String str4 = this.h;
        return (str4 == null || str.endsWith(str4)) ? !this.k : this.k;
    }
}
