package okhttp3;

import defpackage.s75;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CacheControl$Builder {
    private boolean immutable;
    private int maxAgeSeconds = -1;
    private int maxStaleSeconds = -1;
    private int minFreshSeconds = -1;
    private boolean noCache;
    private boolean noStore;
    private boolean noTransform;
    private boolean onlyIfCached;

    private final int clampToInt(long j) {
        return j > 2147483647L ? Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE : (int) j;
    }

    public final CacheControl build() {
        return new CacheControl(this.noCache, this.noStore, this.maxAgeSeconds, -1, false, false, false, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, null, null);
    }

    public final CacheControl$Builder immutable() {
        this.immutable = true;
        return this;
    }

    public final CacheControl$Builder maxAge(int i, TimeUnit timeUnit) {
        timeUnit.getClass();
        if (i >= 0) {
            this.maxAgeSeconds = clampToInt(timeUnit.toSeconds(i));
            return this;
        }
        s75.a("maxAge < 0: ", i);
        return null;
    }

    public final CacheControl$Builder maxStale(int i, TimeUnit timeUnit) {
        timeUnit.getClass();
        if (i >= 0) {
            this.maxStaleSeconds = clampToInt(timeUnit.toSeconds(i));
            return this;
        }
        s75.a("maxStale < 0: ", i);
        return null;
    }

    public final CacheControl$Builder minFresh(int i, TimeUnit timeUnit) {
        timeUnit.getClass();
        if (i >= 0) {
            this.minFreshSeconds = clampToInt(timeUnit.toSeconds(i));
            return this;
        }
        s75.a("minFresh < 0: ", i);
        return null;
    }

    public final CacheControl$Builder noCache() {
        this.noCache = true;
        return this;
    }

    public final CacheControl$Builder noStore() {
        this.noStore = true;
        return this;
    }

    public final CacheControl$Builder noTransform() {
        this.noTransform = true;
        return this;
    }

    public final CacheControl$Builder onlyIfCached() {
        this.onlyIfCached = true;
        return this;
    }
}
