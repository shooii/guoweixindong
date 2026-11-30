package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class nf0 extends mf0 {
    public static final /* synthetic */ int G(List list, int i) {
        return K(list, i);
    }

    public static final /* synthetic */ int H(List list, int i) {
        return L(list, i);
    }

    public static final /* synthetic */ int I(List list, int i) {
        return M(list, i);
    }

    public static List J(List list) {
        list.getClass();
        return new k84(list);
    }

    public static final int K(List list, int i) {
        if (i >= 0 && i <= hf0.m(list)) {
            return hf0.m(list) - i;
        }
        throw new IndexOutOfBoundsException("Element index " + i + " must be in range [" + new ba2(0, hf0.m(list)) + "].");
    }

    public static final int L(List list, int i) {
        return hf0.m(list) - i;
    }

    public static final int M(List list, int i) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        throw new IndexOutOfBoundsException("Position index " + i + " must be in range [" + new ba2(0, list.size()) + "].");
    }
}
