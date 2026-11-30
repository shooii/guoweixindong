package io.netty.handler.codec.spdy;

import io.netty.util.AsciiString;
import okhttp3.internal.http2.Header;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SpdyHeaders$HttpNames {
    public static final AsciiString HOST = AsciiString.cached(":host");
    public static final AsciiString METHOD = AsciiString.cached(Header.TARGET_METHOD_UTF8);
    public static final AsciiString PATH = AsciiString.cached(Header.TARGET_PATH_UTF8);
    public static final AsciiString SCHEME = AsciiString.cached(Header.TARGET_SCHEME_UTF8);
    public static final AsciiString STATUS = AsciiString.cached(Header.RESPONSE_STATUS_UTF8);
    public static final AsciiString VERSION = AsciiString.cached(":version");

    private SpdyHeaders$HttpNames() {
    }
}
