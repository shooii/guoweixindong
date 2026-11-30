package okhttp3;

import defpackage.o74;
import defpackage.v75;
import okhttp3.internal.connection.Exchange;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Response$Builder {
    private ResponseBody body;
    private Response cacheResponse;
    private int code;
    private Exchange exchange;
    private Handshake handshake;
    private Headers$Builder headers;
    private String message;
    private Response networkResponse;
    private Response priorResponse;
    private Protocol protocol;
    private long receivedResponseAtMillis;
    private Request request;
    private long sentRequestAtMillis;

    public Response$Builder(Response response) {
        response.getClass();
        this.code = -1;
        this.request = response.request();
        this.protocol = response.protocol();
        this.code = response.code();
        this.message = response.message();
        this.handshake = response.handshake();
        this.headers = response.headers().newBuilder();
        this.body = response.body();
        this.networkResponse = response.networkResponse();
        this.cacheResponse = response.cacheResponse();
        this.priorResponse = response.priorResponse();
        this.sentRequestAtMillis = response.sentRequestAtMillis();
        this.receivedResponseAtMillis = response.receivedResponseAtMillis();
        this.exchange = response.exchange();
    }

    private final void checkPriorResponse(Response response) {
        if (response == null || response.body() == null) {
            return;
        }
        xm5.a("priorResponse.body != null");
    }

    private final void checkSupportResponse(String str, Response response) {
        if (response != null) {
            if (response.body() != null) {
                v75.a(str, ".body != null");
                return;
            }
            if (response.networkResponse() != null) {
                v75.a(str, ".networkResponse != null");
            } else if (response.cacheResponse() != null) {
                v75.a(str, ".cacheResponse != null");
            } else {
                if (response.priorResponse() == null) {
                    return;
                }
                v75.a(str, ".priorResponse != null");
            }
        }
    }

    public Response$Builder addHeader(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.headers.add(str, str2);
        return this;
    }

    public Response$Builder body(ResponseBody responseBody) {
        this.body = responseBody;
        return this;
    }

    public Response build() {
        int i = this.code;
        if (i < 0) {
            o74.a("code < 0: ", this.code);
            return null;
        }
        Request request = this.request;
        if (request == null) {
            uk5.a("request == null");
            return null;
        }
        Protocol protocol = this.protocol;
        if (protocol == null) {
            uk5.a("protocol == null");
            return null;
        }
        String str = this.message;
        if (str != null) {
            return new Response(request, protocol, str, i, this.handshake, this.headers.build(), this.body, this.networkResponse, this.cacheResponse, this.priorResponse, this.sentRequestAtMillis, this.receivedResponseAtMillis, this.exchange);
        }
        uk5.a("message == null");
        return null;
    }

    public Response$Builder cacheResponse(Response response) {
        checkSupportResponse("cacheResponse", response);
        this.cacheResponse = response;
        return this;
    }

    public Response$Builder code(int i) {
        this.code = i;
        return this;
    }

    public final ResponseBody getBody$okhttp() {
        return this.body;
    }

    public final Response getCacheResponse$okhttp() {
        return this.cacheResponse;
    }

    public final int getCode$okhttp() {
        return this.code;
    }

    public final Exchange getExchange$okhttp() {
        return this.exchange;
    }

    public final Handshake getHandshake$okhttp() {
        return this.handshake;
    }

    public final Headers$Builder getHeaders$okhttp() {
        return this.headers;
    }

    public final String getMessage$okhttp() {
        return this.message;
    }

    public final Response getNetworkResponse$okhttp() {
        return this.networkResponse;
    }

    public final Response getPriorResponse$okhttp() {
        return this.priorResponse;
    }

    public final Protocol getProtocol$okhttp() {
        return this.protocol;
    }

    public final long getReceivedResponseAtMillis$okhttp() {
        return this.receivedResponseAtMillis;
    }

    public final Request getRequest$okhttp() {
        return this.request;
    }

    public final long getSentRequestAtMillis$okhttp() {
        return this.sentRequestAtMillis;
    }

    public Response$Builder handshake(Handshake handshake) {
        this.handshake = handshake;
        return this;
    }

    public Response$Builder header(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.headers.set(str, str2);
        return this;
    }

    public Response$Builder headers(Headers headers) {
        headers.getClass();
        this.headers = headers.newBuilder();
        return this;
    }

    public final void initExchange$okhttp(Exchange exchange) {
        exchange.getClass();
        this.exchange = exchange;
    }

    public Response$Builder message(String str) {
        str.getClass();
        this.message = str;
        return this;
    }

    public Response$Builder networkResponse(Response response) {
        checkSupportResponse("networkResponse", response);
        this.networkResponse = response;
        return this;
    }

    public Response$Builder priorResponse(Response response) {
        checkPriorResponse(response);
        this.priorResponse = response;
        return this;
    }

    public Response$Builder protocol(Protocol protocol) {
        protocol.getClass();
        this.protocol = protocol;
        return this;
    }

    public Response$Builder receivedResponseAtMillis(long j) {
        this.receivedResponseAtMillis = j;
        return this;
    }

    public Response$Builder removeHeader(String str) {
        str.getClass();
        this.headers.removeAll(str);
        return this;
    }

    public Response$Builder request(Request request) {
        request.getClass();
        this.request = request;
        return this;
    }

    public Response$Builder sentRequestAtMillis(long j) {
        this.sentRequestAtMillis = j;
        return this;
    }

    public final void setBody$okhttp(ResponseBody responseBody) {
        this.body = responseBody;
    }

    public final void setCacheResponse$okhttp(Response response) {
        this.cacheResponse = response;
    }

    public final void setCode$okhttp(int i) {
        this.code = i;
    }

    public final void setExchange$okhttp(Exchange exchange) {
        this.exchange = exchange;
    }

    public final void setHandshake$okhttp(Handshake handshake) {
        this.handshake = handshake;
    }

    public final void setHeaders$okhttp(Headers$Builder headers$Builder) {
        headers$Builder.getClass();
        this.headers = headers$Builder;
    }

    public final void setMessage$okhttp(String str) {
        this.message = str;
    }

    public final void setNetworkResponse$okhttp(Response response) {
        this.networkResponse = response;
    }

    public final void setPriorResponse$okhttp(Response response) {
        this.priorResponse = response;
    }

    public final void setProtocol$okhttp(Protocol protocol) {
        this.protocol = protocol;
    }

    public final void setReceivedResponseAtMillis$okhttp(long j) {
        this.receivedResponseAtMillis = j;
    }

    public final void setRequest$okhttp(Request request) {
        this.request = request;
    }

    public final void setSentRequestAtMillis$okhttp(long j) {
        this.sentRequestAtMillis = j;
    }

    public Response$Builder() {
        this.code = -1;
        this.headers = new Headers$Builder();
    }
}
