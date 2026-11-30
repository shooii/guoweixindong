package io.netty.handler.ssl;

import java.security.Provider;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum SslProvider {
    JDK,
    OPENSSL,
    OPENSSL_REFCNT;

    public static boolean isAlpnSupported(SslProvider sslProvider) {
        int i = SslProvider$1.$SwitchMap$io$netty$handler$ssl$SslProvider[sslProvider.ordinal()];
        if (i == 1) {
            return JdkAlpnApplicationProtocolNegotiator.isAlpnSupported();
        }
        if (i == 2 || i == 3) {
            return OpenSsl.isAlpnSupported();
        }
        tj4.a("Unknown SslProvider: ", sslProvider);
        return false;
    }

    public static boolean isOptionSupported(SslProvider sslProvider, SslContextOption<?> sslContextOption) {
        int i = SslProvider$1.$SwitchMap$io$netty$handler$ssl$SslProvider[sslProvider.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i == 2 || i == 3) {
            return OpenSsl.isOptionSupported(sslContextOption);
        }
        tj4.a("Unknown SslProvider: ", sslProvider);
        return false;
    }

    public static boolean isTlsv13EnabledByDefault(SslProvider sslProvider, Provider provider) {
        int i = SslProvider$1.$SwitchMap$io$netty$handler$ssl$SslProvider[sslProvider.ordinal()];
        if (i == 1) {
            return SslUtils.isTLSv13EnabledByJDK(provider);
        }
        if (i == 2 || i == 3) {
            return OpenSsl.isTlsv13Supported();
        }
        tj4.a("Unknown SslProvider: ", sslProvider);
        return false;
    }

    public static boolean isTlsv13Supported(SslProvider sslProvider, Provider provider) {
        int i = SslProvider$1.$SwitchMap$io$netty$handler$ssl$SslProvider[sslProvider.ordinal()];
        if (i == 1) {
            return SslUtils.isTLSv13SupportedByJDK(provider);
        }
        if (i == 2 || i == 3) {
            return OpenSsl.isTlsv13Supported();
        }
        tj4.a("Unknown SslProvider: ", sslProvider);
        return false;
    }

    public static boolean isTlsv13Supported(SslProvider sslProvider) {
        return isTlsv13Supported(sslProvider, null);
    }
}
