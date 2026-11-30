package io.netty.handler.codec.http2;

import io.netty.util.AsciiString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HpackDecoder$Http2HeadersSink {
    private boolean exceededMaxLength;
    private final Http2Headers headers;
    private long headersLength;
    private final long maxHeaderListSize;
    private HpackDecoder$HeaderType previousType;
    private final int streamId;
    private final boolean validateHeaders;
    private Http2Exception validationException;

    public HpackDecoder$Http2HeadersSink(int i, Http2Headers http2Headers, long j, boolean z) {
        this.headers = http2Headers;
        this.maxHeaderListSize = j;
        this.streamId = i;
        this.validateHeaders = z;
    }

    public void appendToHeaderList(AsciiString asciiString, AsciiString asciiString2) {
        long jSizeOf = this.headersLength + HpackHeaderField.sizeOf(asciiString, asciiString2);
        this.headersLength = jSizeOf;
        boolean z = (jSizeOf > this.maxHeaderListSize) | this.exceededMaxLength;
        this.exceededMaxLength = z;
        if (z || this.validationException != null) {
            return;
        }
        try {
            this.headers.add(asciiString, asciiString2);
            if (this.validateHeaders) {
                this.previousType = HpackDecoder.access$000(this.streamId, asciiString, asciiString2, this.previousType);
            }
        } catch (Http2Exception e) {
            this.validationException = Http2Exception.streamError(this.streamId, Http2Error.PROTOCOL_ERROR, e, e.getMessage(), new Object[0]);
        } catch (IllegalArgumentException e2) {
            this.validationException = Http2Exception.streamError(this.streamId, Http2Error.PROTOCOL_ERROR, e2, "Validation failed for header '%s': %s", asciiString, e2.getMessage());
        }
    }

    public void finish() throws Http2Exception {
        if (this.exceededMaxLength) {
            Http2CodecUtil.headerListSizeExceeded(this.streamId, this.maxHeaderListSize, true);
            return;
        }
        Http2Exception http2Exception = this.validationException;
        if (http2Exception != null) {
            throw http2Exception;
        }
    }
}
