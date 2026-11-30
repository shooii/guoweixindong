package io.netty.handler.codec.http.cookie;

import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ClientCookieEncoder$1 implements Comparator<Cookie> {
    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(Cookie cookie, Cookie cookie2) {
        String strPath = cookie.path();
        String strPath2 = cookie2.path();
        int length = Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE;
        int length2 = strPath == null ? Integer.MAX_VALUE : strPath.length();
        if (strPath2 != null) {
            length = strPath2.length();
        }
        return length - length2;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Cookie cookie, Cookie cookie2) {
        return compare2(cookie, cookie2);
    }
}
