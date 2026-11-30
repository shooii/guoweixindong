package okhttp3.internal.http1;

import defpackage.ap4;
import defpackage.cp4;
import defpackage.lt3;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpHeaders;
import okio.Buffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http1ExchangeCodec$ChunkedSource extends Http1ExchangeCodec$AbstractSource {
    private long bytesRemainingInChunk;
    private boolean hasMoreChunks;
    final /* synthetic */ Http1ExchangeCodec this$0;
    private final HttpUrl url;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Http1ExchangeCodec$ChunkedSource(Http1ExchangeCodec http1ExchangeCodec, HttpUrl httpUrl) {
        super(http1ExchangeCodec);
        httpUrl.getClass();
        this.this$0 = http1ExchangeCodec;
        this.url = httpUrl;
        this.bytesRemainingInChunk = -1L;
        this.hasMoreChunks = true;
    }

    private final void readChunkSize() throws IOException {
        if (this.bytesRemainingInChunk != -1) {
            Http1ExchangeCodec.access$getSource$p(this.this$0).readUtf8LineStrict();
        }
        try {
            this.bytesRemainingInChunk = Http1ExchangeCodec.access$getSource$p(this.this$0).readHexadecimalUnsignedLong();
            String string = cp4.s0(Http1ExchangeCodec.access$getSource$p(this.this$0).readUtf8LineStrict()).toString();
            if (this.bytesRemainingInChunk < 0 || (string.length() > 0 && !ap4.B(string, ";", false, 2, null))) {
                throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.bytesRemainingInChunk + string + StringUtil.DOUBLE_QUOTE);
            }
            if (this.bytesRemainingInChunk == 0) {
                this.hasMoreChunks = false;
                Http1ExchangeCodec http1ExchangeCodec = this.this$0;
                Http1ExchangeCodec.access$setTrailers$p(http1ExchangeCodec, Http1ExchangeCodec.access$getHeadersReader$p(http1ExchangeCodec).readHeaders());
                OkHttpClient okHttpClientAccess$getClient$p = Http1ExchangeCodec.access$getClient$p(this.this$0);
                okHttpClientAccess$getClient$p.getClass();
                CookieJar cookieJar = okHttpClientAccess$getClient$p.cookieJar();
                HttpUrl httpUrl = this.url;
                Headers headersAccess$getTrailers$p = Http1ExchangeCodec.access$getTrailers$p(this.this$0);
                headersAccess$getTrailers$p.getClass();
                HttpHeaders.receiveHeaders(cookieJar, httpUrl, headersAccess$getTrailers$p);
                responseBodyComplete();
            }
        } catch (NumberFormatException e) {
            throw new ProtocolException(e.getMessage());
        }
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (getClosed()) {
            return;
        }
        if (this.hasMoreChunks && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
            this.this$0.getConnection().noNewExchanges$okhttp();
            responseBodyComplete();
        }
        setClosed(true);
    }

    @Override // okhttp3.internal.http1.Http1ExchangeCodec$AbstractSource, okio.Source
    public long read(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        if (j < 0) {
            lt3.a("byteCount < 0: ", j);
            return 0L;
        }
        if (getClosed()) {
            uk5.a("closed");
            return 0L;
        }
        if (!this.hasMoreChunks) {
            return -1L;
        }
        long j2 = this.bytesRemainingInChunk;
        if (j2 == 0 || j2 == -1) {
            readChunkSize();
            if (!this.hasMoreChunks) {
                return -1L;
            }
        }
        long j3 = super.read(buffer, Math.min(j, this.bytesRemainingInChunk));
        if (j3 != -1) {
            this.bytesRemainingInChunk -= j3;
            return j3;
        }
        this.this$0.getConnection().noNewExchanges$okhttp();
        ProtocolException protocolException = new ProtocolException("unexpected end of stream");
        responseBodyComplete();
        throw protocolException;
    }
}
