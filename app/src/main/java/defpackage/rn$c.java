package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DEFAULT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class rn$c {
    private static final /* synthetic */ rn$c[] $VALUES;
    public static final rn$c DEFAULT;
    public static final rn$c SPRING;
    public static final rn$c WORM;
    private final float defaultSize;
    private final float defaultSpacing;
    private final int dotsClickableId;
    private final int dotsColorId;
    private final int dotsCornerRadiusId;
    private final int dotsSizeId;
    private final int dotsSpacingId;
    private final int[] styleableId;

    private static final /* synthetic */ rn$c[] $values() {
        return new rn$c[]{DEFAULT, SPRING, WORM};
    }

    static {
        int[] iArr = q24.f;
        iArr.getClass();
        DEFAULT = new rn$c("DEFAULT", 0, 16.0f, 8.0f, iArr, q24.h, q24.j, q24.k, q24.i, q24.g);
        int[] iArr2 = q24.a;
        iArr2.getClass();
        SPRING = new rn$c("SPRING", 1, 16.0f, 4.0f, iArr2, q24.b, q24.d, q24.e, q24.c, q24.g);
        int[] iArr3 = q24.l;
        iArr3.getClass();
        WORM = new rn$c("WORM", 2, 16.0f, 4.0f, iArr3, q24.m, q24.o, q24.p, q24.n, q24.g);
        $VALUES = $values();
    }

    private rn$c(String str, int i, float f, float f2, int[] iArr, int i2, int i3, int i4, int i5, int i6) {
        super(str, i);
        this.defaultSize = f;
        this.defaultSpacing = f2;
        this.styleableId = iArr;
        this.dotsColorId = i2;
        this.dotsSizeId = i3;
        this.dotsSpacingId = i4;
        this.dotsCornerRadiusId = i5;
        this.dotsClickableId = i6;
    }

    public static rn$c valueOf(String str) {
        return (rn$c) Enum.valueOf(rn$c.class, str);
    }

    public static rn$c[] values() {
        return (rn$c[]) $VALUES.clone();
    }

    public final float getDefaultSize() {
        return this.defaultSize;
    }

    public final float getDefaultSpacing() {
        return this.defaultSpacing;
    }

    public final int getDotsClickableId() {
        return this.dotsClickableId;
    }

    public final int getDotsColorId() {
        return this.dotsColorId;
    }

    public final int getDotsCornerRadiusId() {
        return this.dotsCornerRadiusId;
    }

    public final int getDotsSizeId() {
        return this.dotsSizeId;
    }

    public final int getDotsSpacingId() {
        return this.dotsSpacingId;
    }

    public final int[] getStyleableId() {
        return this.styleableId;
    }
}
