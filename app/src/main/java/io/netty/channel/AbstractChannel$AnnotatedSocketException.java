package io.netty.channel;

import java.net.SocketAddress;
import java.net.SocketException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractChannel$AnnotatedSocketException extends SocketException {
    private static final long serialVersionUID = 3896743275010454039L;

    public AbstractChannel$AnnotatedSocketException(SocketException socketException, SocketAddress socketAddress) {
        super(socketException.getMessage() + ": " + socketAddress);
        initCause(socketException);
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
