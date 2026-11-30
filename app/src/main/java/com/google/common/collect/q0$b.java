package com.google.common.collect;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class q0$b {
    public static final q0$b NEXT_LOWER = new q0$b$a("NEXT_LOWER", 0);
    public static final q0$b NEXT_HIGHER = new q0$b$b("NEXT_HIGHER", 1);
    public static final q0$b INVERTED_INSERTION_INDEX = new q0$b$c("INVERTED_INSERTION_INDEX", 2);
    private static final /* synthetic */ q0$b[] $VALUES = $values();

    private static /* synthetic */ q0$b[] $values() {
        return new q0$b[]{NEXT_LOWER, NEXT_HIGHER, INVERTED_INSERTION_INDEX};
    }

    private q0$b(String str, int i) {
        super(str, i);
    }

    public static q0$b valueOf(String str) {
        return (q0$b) Enum.valueOf(q0$b.class, str);
    }

    public static q0$b[] values() {
        return (q0$b[]) $VALUES.clone();
    }

    public abstract int resultIndex(int i);

    public /* synthetic */ q0$b(String str, int i, q0$a q0_a) {
        this(str, i);
    }
}
