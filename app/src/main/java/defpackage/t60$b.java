package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class t60$b extends Exception {
    private final int mAvailableCameraCount;

    public t60$b(String str, int i, Throwable th) {
        super(str, th);
        this.mAvailableCameraCount = i;
    }

    public int getAvailableCameraCount() {
        return this.mAvailableCameraCount;
    }
}
