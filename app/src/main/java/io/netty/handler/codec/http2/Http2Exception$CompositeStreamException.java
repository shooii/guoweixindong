package io.netty.handler.codec.http2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Exception$CompositeStreamException extends Http2Exception implements Iterable<Http2Exception$StreamException> {
    private static final long serialVersionUID = 7091134858213711015L;
    private final List<Http2Exception$StreamException> exceptions;

    public Http2Exception$CompositeStreamException(Http2Error http2Error, int i) {
        super(http2Error, Http2Exception$ShutdownHint.NO_SHUTDOWN);
        this.exceptions = new ArrayList(i);
    }

    public void add(Http2Exception$StreamException http2Exception$StreamException) {
        this.exceptions.add(http2Exception$StreamException);
    }

    @Override // java.lang.Iterable
    public Iterator<Http2Exception$StreamException> iterator() {
        return this.exceptions.iterator();
    }
}
