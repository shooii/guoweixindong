package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class jn0 {
    private static final /* synthetic */ jn0[] $VALUES;
    public static final jn0 DATA_MASK_000;
    public static final jn0 DATA_MASK_001;
    public static final jn0 DATA_MASK_010;
    public static final jn0 DATA_MASK_011;
    public static final jn0 DATA_MASK_100;
    public static final jn0 DATA_MASK_101;
    public static final jn0 DATA_MASK_110;
    public static final jn0 DATA_MASK_111;

    static {
        jn0$a jn0_a = new jn0$a("DATA_MASK_000", 0);
        DATA_MASK_000 = jn0_a;
        jn0$b jn0_b = new jn0$b("DATA_MASK_001", 1);
        DATA_MASK_001 = jn0_b;
        jn0$c jn0_c = new jn0$c("DATA_MASK_010", 2);
        DATA_MASK_010 = jn0_c;
        jn0$d jn0_d = new jn0$d("DATA_MASK_011", 3);
        DATA_MASK_011 = jn0_d;
        jn0$e jn0_e = new jn0$e("DATA_MASK_100", 4);
        DATA_MASK_100 = jn0_e;
        jn0$f jn0_f = new jn0$f("DATA_MASK_101", 5);
        DATA_MASK_101 = jn0_f;
        jn0$g jn0_g = new jn0$g("DATA_MASK_110", 6);
        DATA_MASK_110 = jn0_g;
        jn0$h jn0_h = new jn0$h("DATA_MASK_111", 7);
        DATA_MASK_111 = jn0_h;
        $VALUES = new jn0[]{jn0_a, jn0_b, jn0_c, jn0_d, jn0_e, jn0_f, jn0_g, jn0_h};
    }

    private jn0(String str, int i) {
        super(str, i);
    }

    public static jn0 valueOf(String str) {
        return (jn0) Enum.valueOf(jn0.class, str);
    }

    public static jn0[] values() {
        return (jn0[]) $VALUES.clone();
    }

    public abstract boolean isMasked(int i, int i2);

    public final void unmaskBitMatrix(mq mqVar, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            for (int i3 = 0; i3 < i; i3++) {
                if (isMasked(i2, i3)) {
                    mqVar.c(i3, i2);
                }
            }
        }
    }

    public /* synthetic */ jn0(String str, int i, jn0$a jn0_a) {
        this(str, i);
    }
}
