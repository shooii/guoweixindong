package defpackage;

import android.util.Rational;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q64$a implements Comparator {
    public final Rational a;
    public final boolean b;

    public q64$a(Rational rational, boolean z) {
        this.a = rational;
        this.b = z;
    }

    public int a(Rational rational, Rational rational2) {
        float fA = q64.a(rational, this.a);
        float fA2 = q64.a(rational2, this.a);
        return this.b ? Float.compare(fA2, fA) : Float.compare(fA, fA2);
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return a((Rational) obj, (Rational) obj2);
    }
}
