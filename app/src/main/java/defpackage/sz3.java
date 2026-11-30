package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum sz3 {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);

    private static final SparseArray<sz3> valueMap;
    private final int value;

    static {
        sz3 sz3Var = DEFAULT;
        sz3 sz3Var2 = UNMETERED_ONLY;
        sz3 sz3Var3 = UNMETERED_OR_DAILY;
        sz3 sz3Var4 = FAST_IF_RADIO_AWAKE;
        sz3 sz3Var5 = NEVER;
        sz3 sz3Var6 = UNRECOGNIZED;
        SparseArray<sz3> sparseArray = new SparseArray<>();
        valueMap = sparseArray;
        sparseArray.put(0, sz3Var);
        sparseArray.put(1, sz3Var2);
        sparseArray.put(2, sz3Var3);
        sparseArray.put(3, sz3Var4);
        sparseArray.put(4, sz3Var5);
        sparseArray.put(-1, sz3Var6);
    }

    sz3(int i) {
        this.value = i;
    }

    public static sz3 forNumber(int i) {
        if (i == 0) {
            return DEFAULT;
        }
        if (i == 1) {
            return UNMETERED_ONLY;
        }
        if (i == 2) {
            return UNMETERED_OR_DAILY;
        }
        if (i == 3) {
            return FAST_IF_RADIO_AWAKE;
        }
        if (i != 4) {
            return null;
        }
        return NEVER;
    }

    public final int getNumber() {
        return this.value;
    }
}
