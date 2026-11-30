package androidx.media3.exoplayer;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import defpackage.cv2$b;
import defpackage.f85;
import defpackage.wt3;
import defpackage.zr1;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class g extends wt3 {
    public static final int TYPE_REMOTE = 3;
    public static final int TYPE_RENDERER = 1;
    public static final int TYPE_SOURCE = 0;
    public static final int TYPE_UNEXPECTED = 2;
    final boolean isRecoverable;
    public final cv2$b mediaPeriodId;
    public final zr1 rendererFormat;
    public final int rendererFormatSupport;
    public final int rendererIndex;
    public final String rendererName;
    public final int type;

    private g(String str, Throwable th, int i, int i2, String str2, int i3, zr1 zr1Var, int i4, cv2$b cv2_b, long j, boolean z) {
        super(str, th, i, Bundle.EMPTY, j);
        fw3.d(!z || i2 == 1);
        fw3.d(th != null || i2 == 3);
        this.type = i2;
        this.rendererName = str2;
        this.rendererIndex = i3;
        this.rendererFormat = zr1Var;
        this.rendererFormatSupport = i4;
        this.mediaPeriodId = cv2_b;
        this.isRecoverable = z;
    }

    public static g createForRemote(String str) {
        return new g(3, null, str, 1001, null, -1, null, 4, null, false);
    }

    public static g createForRenderer(Throwable th, String str, int i, zr1 zr1Var, int i2, cv2$b cv2_b, boolean z, int i3) {
        if (zr1Var == null) {
            i2 = 4;
        }
        return new g(1, th, null, i3, str, i, zr1Var, i2, cv2_b, z);
    }

    public static g createForSource(IOException iOException, int i) {
        return new g(0, iOException, i);
    }

    @Deprecated
    public static g createForUnexpected(RuntimeException runtimeException) {
        return createForUnexpected(runtimeException, 1000);
    }

    private static String deriveMessage(int i, String str, String str2, int i2, zr1 zr1Var, int i3) {
        String str3;
        if (i == 0) {
            str3 = "Source error";
        } else if (i != 1) {
            str3 = i != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i2 + ", format=" + zr1Var + ", format_supported=" + f85.Z(i3);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    public g copyWithMediaPeriodId(cv2$b cv2_b) {
        return new g((String) f85.h(getMessage()), getCause(), this.errorCode, this.type, this.rendererName, this.rendererIndex, this.rendererFormat, this.rendererFormatSupport, cv2_b, this.timestampMs, this.isRecoverable);
    }

    @Override // defpackage.wt3
    public boolean errorInfoEquals(wt3 wt3Var) {
        if (!super.errorInfoEquals(wt3Var)) {
            return false;
        }
        g gVar = (g) f85.h(wt3Var);
        return this.type == gVar.type && Objects.equals(this.rendererName, gVar.rendererName) && this.rendererIndex == gVar.rendererIndex && Objects.equals(this.rendererFormat, gVar.rendererFormat) && this.rendererFormatSupport == gVar.rendererFormatSupport && Objects.equals(this.mediaPeriodId, gVar.mediaPeriodId) && this.isRecoverable == gVar.isRecoverable;
    }

    public Exception getRendererException() {
        fw3.s(this.type == 1);
        return (Exception) fw3.n(getCause());
    }

    public IOException getSourceException() {
        fw3.s(this.type == 0);
        return (IOException) fw3.n(getCause());
    }

    public RuntimeException getUnexpectedException() {
        fw3.s(this.type == 2);
        return (RuntimeException) fw3.n(getCause());
    }

    public static g createForUnexpected(RuntimeException runtimeException, int i) {
        return new g(2, runtimeException, i);
    }

    @Deprecated
    public static g createForRenderer(Throwable th, String str, int i, zr1 zr1Var, int i2, boolean z, int i3) {
        return createForRenderer(th, str, i, zr1Var, i2, null, z, i3);
    }

    private g(int i, Throwable th, String str, int i2, String str2, int i3, zr1 zr1Var, int i4, cv2$b cv2_b, boolean z) {
        this(deriveMessage(i, str, str2, i3, zr1Var, i4), th, i2, i, str2, i3, zr1Var, i4, cv2_b, SystemClock.elapsedRealtime(), z);
    }

    private g(int i, Throwable th, int i2) {
        this(i, th, null, i2, null, -1, null, 4, null, false);
    }
}
