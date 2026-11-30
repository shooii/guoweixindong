package okhttp3.internal.cache;

import defpackage.ap4;
import io.netty.handler.codec.http.HttpHeaders$Names;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import okhttp3.CacheControl;
import okhttp3.Headers;
import okhttp3.Headers$Builder;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Response$Builder;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CacheStrategy$Factory {
    private int ageSeconds;
    private final Response cacheResponse;
    private String etag;
    private Date expires;
    private Date lastModified;
    private String lastModifiedString;
    private final long nowMillis;
    private long receivedResponseMillis;
    private final Request request;
    private long sentRequestMillis;
    private Date servedDate;
    private String servedDateString;

    public CacheStrategy$Factory(long j, Request request, Response response) {
        request.getClass();
        this.nowMillis = j;
        this.request = request;
        this.cacheResponse = response;
        this.ageSeconds = -1;
        if (response != null) {
            this.sentRequestMillis = response.sentRequestAtMillis();
            this.receivedResponseMillis = response.receivedResponseAtMillis();
            Headers headers = response.headers();
            int size = headers.size();
            for (int i = 0; i < size; i++) {
                String strName = headers.name(i);
                String strValue = headers.value(i);
                if (ap4.p(strName, "Date", true)) {
                    this.servedDate = DatesKt.toHttpDateOrNull(strValue);
                    this.servedDateString = strValue;
                } else if (ap4.p(strName, "Expires", true)) {
                    this.expires = DatesKt.toHttpDateOrNull(strValue);
                } else if (ap4.p(strName, "Last-Modified", true)) {
                    this.lastModified = DatesKt.toHttpDateOrNull(strValue);
                    this.lastModifiedString = strValue;
                } else if (ap4.p(strName, HttpHeaders$Names.ETAG, true)) {
                    this.etag = strValue;
                } else if (ap4.p(strName, HttpHeaders$Names.AGE, true)) {
                    this.ageSeconds = Util.toNonNegativeInt(strValue, -1);
                }
            }
        }
    }

    private final long cacheResponseAge() {
        Date date = this.servedDate;
        long jMax = date != null ? Math.max(0L, this.receivedResponseMillis - date.getTime()) : 0L;
        int i = this.ageSeconds;
        if (i != -1) {
            jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i));
        }
        long j = this.receivedResponseMillis;
        return jMax + (j - this.sentRequestMillis) + (this.nowMillis - j);
    }

    private final CacheStrategy computeCandidate() {
        String str;
        if (this.cacheResponse == null) {
            return new CacheStrategy(this.request, null);
        }
        if (this.request.isHttps() && this.cacheResponse.handshake() == null) {
            return new CacheStrategy(this.request, null);
        }
        if (!CacheStrategy.Companion.isCacheable(this.cacheResponse, this.request)) {
            return new CacheStrategy(this.request, null);
        }
        CacheControl cacheControl = this.request.cacheControl();
        if (cacheControl.noCache() || hasConditions(this.request)) {
            return new CacheStrategy(this.request, null);
        }
        CacheControl cacheControl2 = this.cacheResponse.cacheControl();
        long jCacheResponseAge = cacheResponseAge();
        long jComputeFreshnessLifetime = computeFreshnessLifetime();
        int iMaxAgeSeconds = cacheControl.maxAgeSeconds();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (iMaxAgeSeconds != -1) {
            jComputeFreshnessLifetime = Math.min(jComputeFreshnessLifetime, timeUnit.toMillis(cacheControl.maxAgeSeconds()));
        }
        long millis = 0;
        long millis2 = cacheControl.minFreshSeconds() != -1 ? timeUnit.toMillis(cacheControl.minFreshSeconds()) : 0L;
        if (!cacheControl2.mustRevalidate() && cacheControl.maxStaleSeconds() != -1) {
            millis = timeUnit.toMillis(cacheControl.maxStaleSeconds());
        }
        if (!cacheControl2.noCache()) {
            long j = millis2 + jCacheResponseAge;
            if (j < millis + jComputeFreshnessLifetime) {
                Response$Builder response$BuilderNewBuilder = this.cacheResponse.newBuilder();
                if (j >= jComputeFreshnessLifetime) {
                    response$BuilderNewBuilder.addHeader(HttpHeaders$Names.WARNING, "110 HttpURLConnection \"Response is stale\"");
                }
                if (jCacheResponseAge > 86400000 && isFreshnessLifetimeHeuristic()) {
                    response$BuilderNewBuilder.addHeader(HttpHeaders$Names.WARNING, "113 HttpURLConnection \"Heuristic expiration\"");
                }
                return new CacheStrategy(null, response$BuilderNewBuilder.build());
            }
        }
        String str2 = this.etag;
        if (str2 != null) {
            str = HttpHeaders$Names.IF_NONE_MATCH;
        } else {
            if (this.lastModified != null) {
                str2 = this.lastModifiedString;
            } else {
                if (this.servedDate == null) {
                    return new CacheStrategy(this.request, null);
                }
                str2 = this.servedDateString;
            }
            str = "If-Modified-Since";
        }
        Headers$Builder headers$BuilderNewBuilder = this.request.headers().newBuilder();
        str2.getClass();
        headers$BuilderNewBuilder.addLenient$okhttp(str, str2);
        return new CacheStrategy(this.request.newBuilder().headers(headers$BuilderNewBuilder.build()).build(), this.cacheResponse);
    }

    private final long computeFreshnessLifetime() {
        Response response = this.cacheResponse;
        response.getClass();
        CacheControl cacheControl = response.cacheControl();
        if (cacheControl.maxAgeSeconds() != -1) {
            return TimeUnit.SECONDS.toMillis(cacheControl.maxAgeSeconds());
        }
        Date date = this.expires;
        if (date != null) {
            Date date2 = this.servedDate;
            long time = date.getTime() - (date2 != null ? date2.getTime() : this.receivedResponseMillis);
            if (time > 0) {
                return time;
            }
            return 0L;
        }
        if (this.lastModified != null && this.cacheResponse.request().url().query() == null) {
            Date date3 = this.servedDate;
            long time2 = date3 != null ? date3.getTime() : this.sentRequestMillis;
            Date date4 = this.lastModified;
            date4.getClass();
            long time3 = time2 - date4.getTime();
            if (time3 > 0) {
                return time3 / 10;
            }
        }
        return 0L;
    }

    private final boolean hasConditions(Request request) {
        return (request.header("If-Modified-Since") == null && request.header(HttpHeaders$Names.IF_NONE_MATCH) == null) ? false : true;
    }

    private final boolean isFreshnessLifetimeHeuristic() {
        Response response = this.cacheResponse;
        response.getClass();
        return response.cacheControl().maxAgeSeconds() == -1 && this.expires == null;
    }

    public final CacheStrategy compute() {
        CacheStrategy cacheStrategyComputeCandidate = computeCandidate();
        return (cacheStrategyComputeCandidate.getNetworkRequest() == null || !this.request.cacheControl().onlyIfCached()) ? cacheStrategyComputeCandidate : new CacheStrategy(null, null);
    }

    public final Request getRequest$okhttp() {
        return this.request;
    }
}
