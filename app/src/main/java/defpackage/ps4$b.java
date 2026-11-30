package defpackage;

import android.util.Size;
import com.iflytek.sparkchain.utils.DataUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum ps4$b {
    VGA(0, new Size(640, 480)),
    X_VGA(1, new Size(DataUtil.SIZE_1K, 768)),
    S720P_16_9(2, new Size(1280, 720)),
    PREVIEW(3, null, 2, null),
    S1080P_4_3(4, new Size(1440, 1080)),
    S1080P_16_9(5, new Size(1920, 1080)),
    S1440P_4_3(6, new Size(1920, 1440)),
    S1440P_16_9(7, new Size(2560, 1440)),
    UHD(8, new Size(3840, 2160)),
    RECORD(9, null, 2, null),
    MAXIMUM(10, null, 2, null),
    MAXIMUM_4_3(11, null, 2, null),
    MAXIMUM_16_9(12, null, 2, null),
    ULTRA_MAXIMUM(13, null, 2, null),
    NOT_SUPPORT(14, null, 2, null);

    private static final /* synthetic */ t81 $ENTRIES = u81.a(values());
    private final int id;
    private final Size relatedFixedSize;

    /* synthetic */ ps4$b(int i, Size size, int i2, ts0 ts0Var) {
        this(i, (i2 & 2) != 0 ? null : size);
    }

    public static t81 getEntries() {
        return $ENTRIES;
    }

    public final int getId() {
        return this.id;
    }

    public final Size getRelatedFixedSize() {
        return this.relatedFixedSize;
    }

    ps4$b(int i, Size size) {
        this.id = i;
        this.relatedFixedSize = size;
    }
}
