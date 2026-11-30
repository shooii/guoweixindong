package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rn0 extends IOException {

    @Deprecated
    public static final int POSITION_OUT_OF_RANGE = 2008;
    public final int reason;

    public rn0(int i) {
        this.reason = i;
    }

    public static boolean isCausedByPositionOutOfRange(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof rn0) && ((rn0) cause).reason == 2008) {
                return true;
            }
        }
        return false;
    }

    public rn0(Throwable th, int i) {
        super(th);
        this.reason = i;
    }

    public rn0(String str, int i) {
        super(str);
        this.reason = i;
    }

    public rn0(String str, Throwable th, int i) {
        super(str, th);
        this.reason = i;
    }
}
