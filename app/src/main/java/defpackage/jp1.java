package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum jp1 {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    private final long mValue;

    jp1(long j) {
        this.mValue = j;
    }

    public static jp1 fromValue(long j) {
        jp1[] jp1VarArrValues = values();
        for (int i = 0; i < jp1VarArrValues.length; i++) {
            if (jp1VarArrValues[i].getValue() == j) {
                return jp1VarArrValues[i];
            }
        }
        fi3.a("Unsupported FileSection Type ", j);
        return null;
    }

    public long getValue() {
        return this.mValue;
    }
}
