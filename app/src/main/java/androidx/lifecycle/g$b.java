package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum g$b {
    DESTROYED,
    INITIALIZED,
    CREATED,
    STARTED,
    RESUMED;

    private static final /* synthetic */ t81 $ENTRIES = u81.a(values());

    public static t81 getEntries() {
        return $ENTRIES;
    }

    public final boolean isAtLeast(g$b g_b) {
        g_b.getClass();
        return compareTo(g_b) >= 0;
    }
}
