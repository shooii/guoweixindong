package defpackage;

import android.content.Context;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ju5 {
    public final SparseIntArray a = new SparseIntArray();
    public ly1 b;

    public ju5(ly1 ly1Var) {
        ew3.k(ly1Var);
        this.b = ly1Var;
    }

    public final int a(Context context, int i) {
        return this.a.get(i, -1);
    }

    public final int b(Context context, pa$f pa_f) {
        ew3.k(context);
        ew3.k(pa_f);
        int iH = 0;
        if (!pa_f.d()) {
            return 0;
        }
        int iK = pa_f.k();
        int iA = a(context, iK);
        if (iA != -1) {
            return iA;
        }
        int i = 0;
        while (true) {
            if (i >= this.a.size()) {
                iH = -1;
                break;
            }
            int iKeyAt = this.a.keyAt(i);
            if (iKeyAt > iK && this.a.get(iKeyAt) == 0) {
                break;
            }
            i++;
        }
        if (iH == -1) {
            iH = this.b.h(context, iK);
        }
        this.a.put(iK, iH);
        return iH;
    }

    public final void c() {
        this.a.clear();
    }
}
