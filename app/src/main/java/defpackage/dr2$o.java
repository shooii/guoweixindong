package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class dr2$o {
    public static final dr2$o STRONG = new dr2$o$a("STRONG", 0);
    public static final dr2$o WEAK = new dr2$o$b("WEAK", 1);
    private static final /* synthetic */ dr2$o[] $VALUES = $values();

    private static /* synthetic */ dr2$o[] $values() {
        return new dr2$o[]{STRONG, WEAK};
    }

    private dr2$o(String str, int i) {
        super(str, i);
    }

    public static dr2$o valueOf(String str) {
        return (dr2$o) Enum.valueOf(dr2$o.class, str);
    }

    public static dr2$o[] values() {
        return (dr2$o[]) $VALUES.clone();
    }

    public abstract y81 defaultEquivalence();

    public /* synthetic */ dr2$o(String str, int i, dr2$a dr2_a) {
        this(str, i);
    }
}
