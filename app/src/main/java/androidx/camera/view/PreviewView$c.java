package androidx.camera.view;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum PreviewView$c {
    PERFORMANCE(0),
    COMPATIBLE(1);

    private final int mId;

    PreviewView$c(int i) {
        this.mId = i;
    }

    public static PreviewView$c fromId(int i) {
        for (PreviewView$c previewView$c : values()) {
            if (previewView$c.mId == i) {
                return previewView$c;
            }
        }
        a.a("Unknown implementation mode id ", i);
        return null;
    }

    public int getId() {
        return this.mId;
    }
}
