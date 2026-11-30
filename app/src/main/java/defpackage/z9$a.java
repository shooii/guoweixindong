package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class z9$a implements Comparator {
    public final /* synthetic */ z9 a;

    public z9$a(z9 z9Var) {
        this.a = z9Var;
    }

    public int a(int[] iArr, int[] iArr2) {
        return iArr[0] - iArr2[0];
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return a((int[]) obj, (int[]) obj2);
    }
}
