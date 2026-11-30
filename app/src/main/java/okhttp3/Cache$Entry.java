package okhttp3;

import defpackage.hf0;
import defpackage.mc0;
import defpackage.nc2;
import defpackage.y55;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.internal.cache.DiskLruCache$Editor;
import okhttp3.internal.cache.DiskLruCache$Snapshot;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.platform.Platform$Companion;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.ByteString$Companion;
import okio.Okio;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Cache$Entry {
    public static final Cache$Entry$Companion Companion = new Cache$Entry$Companion(null);
    private static final String RECEIVED_MILLIS;
    private static final String SENT_MILLIS;
    private final int code;
    private final Handshake handshake;
    private final String message;
    private final Protocol protocol;
    private final long receivedResponseMillis;
    private final String requestMethod;
    private final Headers responseHeaders;
    private final long sentRequestMillis;
    private final HttpUrl url;
    private final Headers varyHeaders;

    static {
        StringBuilder sb = new StringBuilder();
        Platform$Companion platform$Companion = Platform.Companion;
        sb.append(platform$Companion.get().getPrefix());
        sb.append("-Sent-Millis");
        SENT_MILLIS = sb.toString();
        RECEIVED_MILLIS = platform$Companion.get().getPrefix() + "-Received-Millis";
    }

    public Cache$Entry(Source source) throws IllegalAccessException, IOException, InvocationTargetException {
        source.getClass();
        try {
            BufferedSource bufferedSourceBuffer = Okio.buffer(source);
            String utf8LineStrict = bufferedSourceBuffer.readUtf8LineStrict();
            HttpUrl httpUrl = HttpUrl.Companion.parse(utf8LineStrict);
            if (httpUrl == null) {
                IOException iOException = new IOException("Cache corruption for " + utf8LineStrict);
                Platform.Companion.get().log("cache corruption", 5, iOException);
                throw iOException;
            }
            this.url = httpUrl;
            this.requestMethod = bufferedSourceBuffer.readUtf8LineStrict();
            Headers$Builder headers$Builder = new Headers$Builder();
            int int$okhttp = Cache.Companion.readInt$okhttp(bufferedSourceBuffer);
            for (int i = 0; i < int$okhttp; i++) {
                headers$Builder.addLenient$okhttp(bufferedSourceBuffer.readUtf8LineStrict());
            }
            this.varyHeaders = headers$Builder.build();
            StatusLine statusLine = StatusLine.Companion.parse(bufferedSourceBuffer.readUtf8LineStrict());
            this.protocol = statusLine.protocol;
            this.code = statusLine.code;
            this.message = statusLine.message;
            Headers$Builder headers$Builder2 = new Headers$Builder();
            int int$okhttp2 = Cache.Companion.readInt$okhttp(bufferedSourceBuffer);
            for (int i2 = 0; i2 < int$okhttp2; i2++) {
                headers$Builder2.addLenient$okhttp(bufferedSourceBuffer.readUtf8LineStrict());
            }
            String str = SENT_MILLIS;
            String str2 = headers$Builder2.get(str);
            String str3 = RECEIVED_MILLIS;
            String str4 = headers$Builder2.get(str3);
            headers$Builder2.removeAll(str);
            headers$Builder2.removeAll(str3);
            this.sentRequestMillis = str2 != null ? Long.parseLong(str2) : 0L;
            this.receivedResponseMillis = str4 != null ? Long.parseLong(str4) : 0L;
            this.responseHeaders = headers$Builder2.build();
            if (isHttps()) {
                String utf8LineStrict2 = bufferedSourceBuffer.readUtf8LineStrict();
                if (utf8LineStrict2.length() > 0) {
                    throw new IOException("expected \"\" but was \"" + utf8LineStrict2 + StringUtil.DOUBLE_QUOTE);
                }
                this.handshake = Handshake.Companion.get(!bufferedSourceBuffer.exhausted() ? TlsVersion.Companion.forJavaName(bufferedSourceBuffer.readUtf8LineStrict()) : TlsVersion.SSL_3_0, CipherSuite.Companion.forJavaName(bufferedSourceBuffer.readUtf8LineStrict()), readCertificateList(bufferedSourceBuffer), readCertificateList(bufferedSourceBuffer));
            } else {
                this.handshake = null;
            }
            y55 y55Var = y55.a;
            mc0.a(source, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                mc0.a(source, th);
                throw th2;
            }
        }
    }

    private final boolean isHttps() {
        return nc2.a(this.url.scheme(), "https");
    }

    private final List<Certificate> readCertificateList(BufferedSource bufferedSource) throws IOException {
        int int$okhttp = Cache.Companion.readInt$okhttp(bufferedSource);
        if (int$okhttp == -1) {
            return hf0.k();
        }
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            ArrayList arrayList = new ArrayList(int$okhttp);
            for (int i = 0; i < int$okhttp; i++) {
                String utf8LineStrict = bufferedSource.readUtf8LineStrict();
                Buffer buffer = new Buffer();
                ByteString byteStringDecodeBase64 = ByteString.Companion.decodeBase64(utf8LineStrict);
                if (byteStringDecodeBase64 == null) {
                    throw new IOException("Corrupt certificate in cache entry");
                }
                buffer.write(byteStringDecodeBase64);
                arrayList.add(certificateFactory.generateCertificate(buffer.inputStream()));
            }
            return arrayList;
        } catch (CertificateException e) {
            sk5.a(e.getMessage());
            return null;
        }
    }

    private final void writeCertList(BufferedSink bufferedSink, List<? extends Certificate> list) throws IOException {
        try {
            bufferedSink.writeDecimalLong(list.size()).writeByte(10);
            Iterator<? extends Certificate> it = list.iterator();
            while (it.hasNext()) {
                byte[] encoded = it.next().getEncoded();
                ByteString$Companion byteString$Companion = ByteString.Companion;
                encoded.getClass();
                bufferedSink.writeUtf8(ByteString$Companion.of$default(byteString$Companion, encoded, 0, 0, 3, null).base64()).writeByte(10);
            }
        } catch (CertificateEncodingException e) {
            sk5.a(e.getMessage());
        }
    }

    public final boolean matches(Request request, Response response) {
        request.getClass();
        response.getClass();
        return nc2.a(this.url, request.url()) && nc2.a(this.requestMethod, request.method()) && Cache.Companion.varyMatches(response, this.varyHeaders, request);
    }

    public final Response response(DiskLruCache$Snapshot diskLruCache$Snapshot) {
        diskLruCache$Snapshot.getClass();
        String str = this.responseHeaders.get("Content-Type");
        String str2 = this.responseHeaders.get("Content-Length");
        return new Response$Builder().request(new Request$Builder().url(this.url).method(this.requestMethod, null).headers(this.varyHeaders).build()).protocol(this.protocol).code(this.code).message(this.message).headers(this.responseHeaders).body(new Cache$CacheResponseBody(diskLruCache$Snapshot, str, str2)).handshake(this.handshake).sentRequestAtMillis(this.sentRequestMillis).receivedResponseAtMillis(this.receivedResponseMillis).build();
    }

    public final void writeTo(DiskLruCache$Editor diskLruCache$Editor) throws IOException {
        diskLruCache$Editor.getClass();
        BufferedSink bufferedSinkBuffer = Okio.buffer(diskLruCache$Editor.newSink(0));
        try {
            bufferedSinkBuffer.writeUtf8(this.url.toString()).writeByte(10);
            bufferedSinkBuffer.writeUtf8(this.requestMethod).writeByte(10);
            bufferedSinkBuffer.writeDecimalLong(this.varyHeaders.size()).writeByte(10);
            int size = this.varyHeaders.size();
            for (int i = 0; i < size; i++) {
                bufferedSinkBuffer.writeUtf8(this.varyHeaders.name(i)).writeUtf8(": ").writeUtf8(this.varyHeaders.value(i)).writeByte(10);
            }
            bufferedSinkBuffer.writeUtf8(new StatusLine(this.protocol, this.code, this.message).toString()).writeByte(10);
            bufferedSinkBuffer.writeDecimalLong(this.responseHeaders.size() + 2).writeByte(10);
            int size2 = this.responseHeaders.size();
            for (int i2 = 0; i2 < size2; i2++) {
                bufferedSinkBuffer.writeUtf8(this.responseHeaders.name(i2)).writeUtf8(": ").writeUtf8(this.responseHeaders.value(i2)).writeByte(10);
            }
            bufferedSinkBuffer.writeUtf8(SENT_MILLIS).writeUtf8(": ").writeDecimalLong(this.sentRequestMillis).writeByte(10);
            bufferedSinkBuffer.writeUtf8(RECEIVED_MILLIS).writeUtf8(": ").writeDecimalLong(this.receivedResponseMillis).writeByte(10);
            if (isHttps()) {
                bufferedSinkBuffer.writeByte(10);
                Handshake handshake = this.handshake;
                handshake.getClass();
                bufferedSinkBuffer.writeUtf8(handshake.cipherSuite().javaName()).writeByte(10);
                writeCertList(bufferedSinkBuffer, this.handshake.peerCertificates());
                writeCertList(bufferedSinkBuffer, this.handshake.localCertificates());
                bufferedSinkBuffer.writeUtf8(this.handshake.tlsVersion().javaName()).writeByte(10);
            }
            y55 y55Var = y55.a;
            mc0.a(bufferedSinkBuffer, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                mc0.a(bufferedSinkBuffer, th);
                throw th2;
            }
        }
    }

    public Cache$Entry(Response response) {
        response.getClass();
        this.url = response.request().url();
        this.varyHeaders = Cache.Companion.varyHeaders(response);
        this.requestMethod = response.request().method();
        this.protocol = response.protocol();
        this.code = response.code();
        this.message = response.message();
        this.responseHeaders = response.headers();
        this.handshake = response.handshake();
        this.sentRequestMillis = response.sentRequestAtMillis();
        this.receivedResponseMillis = response.receivedResponseAtMillis();
    }
}
