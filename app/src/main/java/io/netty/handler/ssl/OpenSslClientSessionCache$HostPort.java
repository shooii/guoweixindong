package io.netty.handler.ssl;

import io.netty.util.AsciiString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OpenSslClientSessionCache$HostPort {
    private final int hash;
    private final String host;
    private final int port;

    public OpenSslClientSessionCache$HostPort(String str, int i) {
        this.host = str;
        this.port = i;
        this.hash = (AsciiString.hashCode(str) * 31) + i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof OpenSslClientSessionCache$HostPort)) {
            return false;
        }
        OpenSslClientSessionCache$HostPort openSslClientSessionCache$HostPort = (OpenSslClientSessionCache$HostPort) obj;
        return this.port == openSslClientSessionCache$HostPort.port && this.host.equalsIgnoreCase(openSslClientSessionCache$HostPort.host);
    }

    public int hashCode() {
        return this.hash;
    }

    public String toString() {
        return "HostPort{host='" + this.host + "', port=" + this.port + '}';
    }
}
