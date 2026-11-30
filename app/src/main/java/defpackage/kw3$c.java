package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class kw3$c implements jw3 {
    public static final kw3$c ALWAYS_TRUE = new kw3$c$a("ALWAYS_TRUE", 0);
    public static final kw3$c ALWAYS_FALSE = new kw3$c$b("ALWAYS_FALSE", 1);
    public static final kw3$c IS_NULL = new kw3$c$c("IS_NULL", 2);
    public static final kw3$c NOT_NULL = new kw3$c$d("NOT_NULL", 3);
    private static final /* synthetic */ kw3$c[] $VALUES = $values();

    private static /* synthetic */ kw3$c[] $values() {
        return new kw3$c[]{ALWAYS_TRUE, ALWAYS_FALSE, IS_NULL, NOT_NULL};
    }

    private kw3$c(String str, int i) {
        super(str, i);
    }

    public static kw3$c valueOf(String str) {
        return (kw3$c) Enum.valueOf(kw3$c.class, str);
    }

    public static kw3$c[] values() {
        return (kw3$c[]) $VALUES.clone();
    }

    @Override // defpackage.jw3
    public abstract /* synthetic */ boolean apply(Object obj);

    public /* synthetic */ kw3$c(String str, int i, kw3$a kw3_a) {
        this(str, i);
    }

    public <T> jw3 withNarrowedType() {
        return this;
    }
}
