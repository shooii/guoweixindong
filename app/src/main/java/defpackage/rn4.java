package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum rn4 {
    DEFAULT(0),
    PREVIEW(1),
    VIDEO_RECORD(3),
    STILL_CAPTURE(2),
    VIDEO_CALL(5),
    PREVIEW_VIDEO_STILL(4),
    CROPPED_RAW(6);

    private static final /* synthetic */ t81 $ENTRIES = u81.a(values());
    private final long value;

    rn4(int i) {
        this.value = i;
    }

    public static t81 getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }
}
