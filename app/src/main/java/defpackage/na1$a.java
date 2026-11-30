package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public /* synthetic */ class na1$a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[d30.values().length];
        a = iArr;
        try {
            iArr[d30.READY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[d30.NONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[d30.FIRED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
