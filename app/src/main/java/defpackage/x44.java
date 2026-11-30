package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum x44 implements mq1 {
    IGNORE_CASE(2, 0, 2, null),
    MULTILINE(8, 0, 2, null),
    LITERAL(16, 0, 2, null),
    UNIX_LINES(1, 0, 2, null),
    COMMENTS(4, 0, 2, null),
    DOT_MATCHES_ALL(32, 0, 2, null),
    CANON_EQ(128, 0, 2, null);

    private static final /* synthetic */ t81 $ENTRIES = u81.a(values());
    private final int mask;
    private final int value;

    /* synthetic */ x44(int i, int i2, int i3, ts0 ts0Var) {
        this(i, (i3 & 2) != 0 ? i : i2);
    }

    public static t81 getEntries() {
        return $ENTRIES;
    }

    @Override // defpackage.mq1
    public int getMask() {
        return this.mask;
    }

    @Override // defpackage.mq1
    public int getValue() {
        return this.value;
    }

    x44(int i, int i2) {
        this.value = i;
        this.mask = i2;
    }
}
