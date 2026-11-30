package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class LongSerializationPolicy {
    public static final LongSerializationPolicy DEFAULT = new LongSerializationPolicy$1("DEFAULT", 0);
    public static final LongSerializationPolicy STRING = new LongSerializationPolicy$2("STRING", 1);
    private static final /* synthetic */ LongSerializationPolicy[] $VALUES = $values();

    private static /* synthetic */ LongSerializationPolicy[] $values() {
        return new LongSerializationPolicy[]{DEFAULT, STRING};
    }

    private LongSerializationPolicy(String str, int i) {
        super(str, i);
    }

    public static LongSerializationPolicy valueOf(String str) {
        return (LongSerializationPolicy) Enum.valueOf(LongSerializationPolicy.class, str);
    }

    public static LongSerializationPolicy[] values() {
        return (LongSerializationPolicy[]) $VALUES.clone();
    }

    public abstract JsonElement serialize(Long l);

    public /* synthetic */ LongSerializationPolicy(String str, int i, LongSerializationPolicy$1 longSerializationPolicy$1) {
        this(str, i);
    }
}
