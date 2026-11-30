package com.google.common.collect;

import defpackage.uv1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class z$i implements uv1 {
    public static final z$i KEY = new z$i$a("KEY", 0);
    public static final z$i VALUE = new z$i$b("VALUE", 1);
    private static final /* synthetic */ z$i[] $VALUES = $values();

    private static /* synthetic */ z$i[] $values() {
        return new z$i[]{KEY, VALUE};
    }

    private z$i(String str, int i) {
        super(str, i);
    }

    public static z$i valueOf(String str) {
        return (z$i) Enum.valueOf(z$i.class, str);
    }

    public static z$i[] values() {
        return (z$i[]) $VALUES.clone();
    }

    @Override // defpackage.uv1
    public abstract /* synthetic */ Object apply(Object obj);

    public /* synthetic */ z$i(String str, int i, z$e z_e) {
        this(str, i);
    }
}
