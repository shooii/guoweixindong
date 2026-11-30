package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ToNumberPolicy implements ToNumberStrategy {
    public static final ToNumberPolicy DOUBLE = new ToNumberPolicy$1("DOUBLE", 0);
    public static final ToNumberPolicy LAZILY_PARSED_NUMBER = new ToNumberPolicy$2("LAZILY_PARSED_NUMBER", 1);
    public static final ToNumberPolicy LONG_OR_DOUBLE = new ToNumberPolicy$3("LONG_OR_DOUBLE", 2);
    public static final ToNumberPolicy BIG_DECIMAL = new ToNumberPolicy$4("BIG_DECIMAL", 3);
    private static final /* synthetic */ ToNumberPolicy[] $VALUES = $values();

    private static /* synthetic */ ToNumberPolicy[] $values() {
        return new ToNumberPolicy[]{DOUBLE, LAZILY_PARSED_NUMBER, LONG_OR_DOUBLE, BIG_DECIMAL};
    }

    private ToNumberPolicy(String str, int i) {
        super(str, i);
    }

    public static ToNumberPolicy valueOf(String str) {
        return (ToNumberPolicy) Enum.valueOf(ToNumberPolicy.class, str);
    }

    public static ToNumberPolicy[] values() {
        return (ToNumberPolicy[]) $VALUES.clone();
    }

    public /* synthetic */ ToNumberPolicy(String str, int i, ToNumberPolicy$1 toNumberPolicy$1) {
        this(str, i);
    }
}
