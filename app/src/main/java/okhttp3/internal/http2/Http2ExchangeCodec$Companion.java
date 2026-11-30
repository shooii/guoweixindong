package okhttp3.internal.http2;

import defpackage.nc2;
import defpackage.ts0;
import io.netty.handler.codec.http.HttpHeaders$Values;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import okhttp3.Headers;
import okhttp3.Headers$Builder;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response$Builder;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2ExchangeCodec$Companion {
    public /* synthetic */ Http2ExchangeCodec$Companion(ts0 ts0Var) {
        this();
    }

    public final List<Header> http2HeadersList(Request request) {
        request.getClass();
        Headers headers = request.headers();
        ArrayList arrayList = new ArrayList(headers.size() + 4);
        arrayList.add(new Header(Header.TARGET_METHOD, request.method()));
        arrayList.add(new Header(Header.TARGET_PATH, RequestLine.INSTANCE.requestPath(request.url())));
        String strHeader = request.header("Host");
        if (strHeader != null) {
            arrayList.add(new Header(Header.TARGET_AUTHORITY, strHeader));
        }
        arrayList.add(new Header(Header.TARGET_SCHEME, request.url().scheme()));
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            String strName = headers.name(i);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strName.toLowerCase(locale);
            lowerCase.getClass();
            if (!Http2ExchangeCodec.access$getHTTP_2_SKIPPED_REQUEST_HEADERS$cp().contains(lowerCase) || (nc2.a(lowerCase, "te") && nc2.a(headers.value(i), HttpHeaders$Values.TRAILERS))) {
                arrayList.add(new Header(lowerCase, headers.value(i)));
            }
        }
        return arrayList;
    }

    public final Response$Builder readHttp2HeadersList(Headers headers, Protocol protocol) {
        headers.getClass();
        protocol.getClass();
        Headers$Builder headers$Builder = new Headers$Builder();
        int size = headers.size();
        StatusLine statusLine = null;
        for (int i = 0; i < size; i++) {
            String strName = headers.name(i);
            String strValue = headers.value(i);
            if (nc2.a(strName, Header.RESPONSE_STATUS_UTF8)) {
                statusLine = StatusLine.Companion.parse("HTTP/1.1 " + strValue);
            } else if (!Http2ExchangeCodec.access$getHTTP_2_SKIPPED_RESPONSE_HEADERS$cp().contains(strName)) {
                headers$Builder.addLenient$okhttp(strName, strValue);
            }
        }
        if (statusLine != null) {
            return new Response$Builder().protocol(protocol).code(statusLine.code).message(statusLine.message).headers(headers$Builder.build());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    private Http2ExchangeCodec$Companion() {
    }
}
