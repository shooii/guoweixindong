package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class w81 implements Serializable {
    private static final w81$a Companion = new w81$a(null);
    private static final long serialVersionUID = 0;
    private final Class<Enum<Object>> c;

    public w81(Enum<Object>[] enumArr) {
        enumArr.getClass();
        Class componentType = enumArr.getClass().getComponentType();
        componentType.getClass();
        this.c = componentType;
    }

    private final Object readResolve() {
        Enum<Object>[] enumConstants = this.c.getEnumConstants();
        enumConstants.getClass();
        return u81.a(enumConstants);
    }
}
