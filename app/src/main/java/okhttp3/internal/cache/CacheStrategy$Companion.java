package okhttp3.internal.cache;

import defpackage.ts0;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CacheStrategy$Companion {
    public /* synthetic */ CacheStrategy$Companion(ts0 ts0Var) {
        this();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0037  */
    public final boolean isCacheable(Response response, Request request) {
        response.getClass();
        request.getClass();
        int iCode = response.code();
        if (iCode != 200 && iCode != 410 && iCode != 414 && iCode != 501 && iCode != 203 && iCode != 204) {
            if (iCode == 307) {
                if (Response.header$default(response, "Expires", null, 2, null) == null && response.cacheControl().maxAgeSeconds() == -1 && !response.cacheControl().isPublic() && !response.cacheControl().isPrivate()) {
                    return false;
                }
            } else if (iCode != 308 && iCode != 404 && iCode != 405) {
                switch (iCode) {
                    case 300:
                    case 301:
                        break;
                    case 302:
                        if (Response.header$default(response, "Expires", null, 2, null) == null) {
                            return false;
                        }
                        break;
                    default:
                        return false;
                }
            }
        }
        return (response.cacheControl().noStore() || request.cacheControl().noStore()) ? false : true;
    }

    private CacheStrategy$Companion() {
    }
}
