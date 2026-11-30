package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public /* synthetic */ class hf2$a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[re2$s.values().length];
        a = iArr;
        try {
            iArr[re2$s.STARTS_WITH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[re2$s.ENDS_WITH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[re2$s.REG_MATCH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[re2$s.RLIKE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[re2$s.NOT_RLIKE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[re2$s.IN.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[re2$s.NOT_IN.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            a[re2$s.CONTAINS.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            a[re2$s.BETWEEN.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            a[re2$s.NOT_BETWEEN.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
