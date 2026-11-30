package io.netty.handler.codec.http2;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ThrowableUtil;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2Exception extends Exception {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long serialVersionUID = -6941186345430164209L;
    private final Http2Error error;
    private final Http2Exception$ShutdownHint shutdownHint;

    private Http2Exception(Http2Error http2Error, String str, Http2Exception$ShutdownHint http2Exception$ShutdownHint, boolean z) {
        super(str, null, false, true);
        this.error = (Http2Error) ObjectUtil.checkNotNull(http2Error, "error");
        this.shutdownHint = (Http2Exception$ShutdownHint) ObjectUtil.checkNotNull(http2Exception$ShutdownHint, "shutdownHint");
    }

    public static Http2Exception closedStreamError(Http2Error http2Error, String str, Object... objArr) {
        return new Http2Exception$ClosedStreamCreationException(http2Error, formatErrorMessage(str, objArr));
    }

    public static Http2Exception connectionError(Http2Error http2Error, String str, Object... objArr) {
        return new Http2Exception(http2Error, formatErrorMessage(str, objArr));
    }

    private static String formatErrorMessage(String str, Object[] objArr) {
        if (str != null) {
            return String.format(str, objArr);
        }
        if (objArr == null || objArr.length == 0) {
            return "Unexpected error";
        }
        return "Unexpected error: " + Arrays.toString(objArr);
    }

    public static Http2Exception headerListSizeError(int i, Http2Error http2Error, boolean z, String str, Object... objArr) {
        return i == 0 ? connectionError(http2Error, str, objArr) : new Http2Exception$HeaderListSizeException(i, http2Error, formatErrorMessage(str, objArr), z);
    }

    public static boolean isStreamError(Http2Exception http2Exception) {
        return http2Exception instanceof Http2Exception$StreamException;
    }

    public static Http2Exception newStatic(Http2Error http2Error, String str, Http2Exception$ShutdownHint http2Exception$ShutdownHint, Class<?> cls, String str2) {
        return (Http2Exception) ThrowableUtil.unknownStackTrace(PlatformDependent.javaVersion() >= 7 ? new Http2Exception$StacklessHttp2Exception(http2Error, str, http2Exception$ShutdownHint, true) : new Http2Exception$StacklessHttp2Exception(http2Error, str, http2Exception$ShutdownHint), cls, str2);
    }

    public static Http2Exception streamError(int i, Http2Error http2Error, String str, Object... objArr) {
        return i == 0 ? connectionError(http2Error, str, objArr) : new Http2Exception$StreamException(i, http2Error, formatErrorMessage(str, objArr));
    }

    public static int streamId(Http2Exception http2Exception) {
        if (isStreamError(http2Exception)) {
            return ((Http2Exception$StreamException) http2Exception).streamId();
        }
        return 0;
    }

    public Http2Error error() {
        return this.error;
    }

    public Http2Exception$ShutdownHint shutdownHint() {
        return this.shutdownHint;
    }

    public static Http2Exception connectionError(Http2Error http2Error, Throwable th, String str, Object... objArr) {
        return new Http2Exception(http2Error, formatErrorMessage(str, objArr), th);
    }

    public static Http2Exception streamError(int i, Http2Error http2Error, Throwable th, String str, Object... objArr) {
        if (i == 0) {
            return connectionError(http2Error, th, str, objArr);
        }
        return new Http2Exception$StreamException(i, http2Error, formatErrorMessage(str, objArr), th);
    }

    public Http2Exception(Http2Error http2Error) {
        this(http2Error, Http2Exception$ShutdownHint.HARD_SHUTDOWN);
    }

    public Http2Exception(Http2Error http2Error, Http2Exception$ShutdownHint http2Exception$ShutdownHint) {
        this.error = (Http2Error) ObjectUtil.checkNotNull(http2Error, "error");
        this.shutdownHint = (Http2Exception$ShutdownHint) ObjectUtil.checkNotNull(http2Exception$ShutdownHint, "shutdownHint");
    }

    public Http2Exception(Http2Error http2Error, String str) {
        this(http2Error, str, Http2Exception$ShutdownHint.HARD_SHUTDOWN);
    }

    public Http2Exception(Http2Error http2Error, String str, Http2Exception$ShutdownHint http2Exception$ShutdownHint) {
        super(str);
        this.error = (Http2Error) ObjectUtil.checkNotNull(http2Error, "error");
        this.shutdownHint = (Http2Exception$ShutdownHint) ObjectUtil.checkNotNull(http2Exception$ShutdownHint, "shutdownHint");
    }

    public Http2Exception(Http2Error http2Error, String str, Throwable th) {
        this(http2Error, str, th, Http2Exception$ShutdownHint.HARD_SHUTDOWN);
    }

    public Http2Exception(Http2Error http2Error, String str, Throwable th, Http2Exception$ShutdownHint http2Exception$ShutdownHint) {
        super(str, th);
        this.error = (Http2Error) ObjectUtil.checkNotNull(http2Error, "error");
        this.shutdownHint = (Http2Exception$ShutdownHint) ObjectUtil.checkNotNull(http2Exception$ShutdownHint, "shutdownHint");
    }

    public /* synthetic */ Http2Exception(Http2Error http2Error, String str, Http2Exception$ShutdownHint http2Exception$ShutdownHint, boolean z, Http2Exception$1 http2Exception$1) {
        this(http2Error, str, http2Exception$ShutdownHint, z);
    }
}
