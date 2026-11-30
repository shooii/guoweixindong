package androidx.media3.ui;

import defpackage.kk4;
import defpackage.lk4;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d$c {
    public static final Comparator e = new kk4();
    public static final Comparator f = new lk4();
    public final int a;
    public final int b;
    public final String c;
    public final String d;

    public d$c(int i, int i2, String str, String str2) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
    }

    public static /* synthetic */ int a(d$c d_c, d$c d_c2) {
        int iCompare = Integer.compare(d_c2.a, d_c.a);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompareTo = d_c2.c.compareTo(d_c.c);
        return iCompareTo != 0 ? iCompareTo : d_c2.d.compareTo(d_c.d);
    }

    public static /* synthetic */ int b(d$c d_c, d$c d_c2) {
        int iCompare = Integer.compare(d_c2.b, d_c.b);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompareTo = d_c.c.compareTo(d_c2.c);
        return iCompareTo != 0 ? iCompareTo : d_c.d.compareTo(d_c2.d);
    }

    public static /* synthetic */ Comparator c() {
        return f;
    }

    public static /* synthetic */ Comparator d() {
        return e;
    }

    public /* synthetic */ d$c(int i, int i2, String str, String str2, d$a d_a) {
        this(i, i2, str, str2);
    }
}
