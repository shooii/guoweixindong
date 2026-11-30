package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f42 extends rn0 {
    public static final int TYPE_CLOSE = 3;
    public static final int TYPE_OPEN = 1;
    public static final int TYPE_READ = 2;
    public final un0 dataSpec;
    public final int type;

    public f42(un0 un0Var, int i, int i2) {
        super(assignErrorCode(i, i2));
        this.dataSpec = un0Var;
        this.type = i2;
    }

    private static int assignErrorCode(int i, int i2) {
        if (i == 2000 && i2 == 1) {
            return 2001;
        }
        return i;
    }

    public static f42 createForIOException(IOException iOException, un0 un0Var, int i) {
        int i2;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i2 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i2 = 1004;
        } else {
            i2 = (message == null || !de.f(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i2 == 2007 ? new e42(iOException, un0Var) : new f42(iOException, un0Var, i2, i);
    }

    @Deprecated
    public f42(un0 un0Var, int i) {
        this(un0Var, 2000, i);
    }

    @Deprecated
    public f42(String str, un0 un0Var, int i) {
        this(str, un0Var, 2000, i);
    }

    public f42(String str, un0 un0Var, int i, int i2) {
        super(str, assignErrorCode(i, i2));
        this.dataSpec = un0Var;
        this.type = i2;
    }

    @Deprecated
    public f42(IOException iOException, un0 un0Var, int i) {
        this(iOException, un0Var, 2000, i);
    }

    public f42(IOException iOException, un0 un0Var, int i, int i2) {
        super(iOException, assignErrorCode(i, i2));
        this.dataSpec = un0Var;
        this.type = i2;
    }

    @Deprecated
    public f42(String str, IOException iOException, un0 un0Var, int i) {
        this(str, iOException, un0Var, 2000, i);
    }

    public f42(String str, IOException iOException, un0 un0Var, int i, int i2) {
        super(str, iOException, assignErrorCode(i, i2));
        this.dataSpec = un0Var;
        this.type = i2;
    }
}
