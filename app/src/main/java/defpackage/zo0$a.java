package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class zo0$a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[zo0$b.values().length];
        a = iArr;
        try {
            iArr[zo0$b.UPPER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[zo0$b.LOWER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[zo0$b.MIXED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[zo0$b.PUNCT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[zo0$b.DIGIT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
