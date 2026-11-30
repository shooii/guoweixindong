package androidx.camera.view;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum PreviewView$d {
    FILL_START(0),
    FILL_CENTER(1),
    FILL_END(2),
    FIT_START(3),
    FIT_CENTER(4),
    FIT_END(5);

    private final int mId;

    PreviewView$d(int i) {
        this.mId = i;
    }

    public static PreviewView$d fromId(int i) {
        for (PreviewView$d previewView$d : values()) {
            if (previewView$d.mId == i) {
                return previewView$d;
            }
        }
        a.a("Unknown scale type id ", i);
        return null;
    }

    public int getId() {
        return this.mId;
    }
}
