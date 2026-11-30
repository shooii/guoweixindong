package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l60 extends Exception {
    public static final int CAMERA_DISABLED = 1;
    public static final int CAMERA_DISCONNECTED = 2;
    public static final int CAMERA_ERROR = 3;
    public static final int CAMERA_IN_USE = 4;
    public static final int CAMERA_MAX_IN_USE = 5;
    public static final int CAMERA_UNAVAILABLE_DO_NOT_DISTURB = 6;
    public static final int CAMERA_UNKNOWN_ERROR = 0;
    private final int mReason;

    public l60(int i) {
        this.mReason = i;
    }

    public int getReason() {
        return this.mReason;
    }

    public l60(int i, String str) {
        super(str);
        this.mReason = i;
    }

    public l60(int i, String str, Throwable th) {
        super(str, th);
        this.mReason = i;
    }

    public l60(int i, Throwable th) {
        super(th);
        this.mReason = i;
    }
}
