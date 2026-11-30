package io.netty.resolver.dns;

import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.security.AccessController;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DnsServerAddressStreamProviders {
    private static final InternalLogger LOGGER;
    private static final String MACOS_PROVIDER_CLASS_NAME = "io.netty.resolver.dns.macos.MacOSDnsServerAddressStreamProvider";
    private static final Constructor<? extends DnsServerAddressStreamProvider> STREAM_PROVIDER_CONSTRUCTOR;

    static {
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) DnsServerAddressStreamProviders.class);
        LOGGER = internalLoggerFactory;
        Constructor<? extends DnsServerAddressStreamProvider> constructor = null;
        if (PlatformDependent.isOsx()) {
            try {
                try {
                    Object objDoPrivileged = AccessController.doPrivileged(new DnsServerAddressStreamProviders$1());
                    if (!(objDoPrivileged instanceof Class)) {
                        throw ((Throwable) objDoPrivileged);
                    }
                    Constructor<? extends DnsServerAddressStreamProvider> constructor2 = ((Class) objDoPrivileged).getConstructor(null);
                    try {
                        constructor2.newInstance(null);
                        internalLoggerFactory.debug("{}: available", MACOS_PROVIDER_CLASS_NAME);
                        constructor = constructor2;
                    } catch (ClassNotFoundException unused) {
                        constructor = constructor2;
                        LOGGER.warn("Can not find {} in the classpath, fallback to system defaults. This may result in incorrect DNS resolutions on MacOS. Check whether you have a dependency on 'io.netty:netty-resolver-dns-native-macos'", MACOS_PROVIDER_CLASS_NAME);
                    }
                } catch (ClassNotFoundException unused2) {
                }
            } catch (Throwable th) {
                th = th;
                InternalLogger internalLogger = LOGGER;
                if (internalLogger.isDebugEnabled()) {
                    internalLogger.error("Unable to load {}, fallback to system defaults. This may result in incorrect DNS resolutions on MacOS. Check whether you have a dependency on 'io.netty:netty-resolver-dns-native-macos'", MACOS_PROVIDER_CLASS_NAME, th);
                } else {
                    if (th.getCause() != null) {
                        th = th.getCause();
                    }
                    internalLogger.error("Unable to load {}, fallback to system defaults. This may result in incorrect DNS resolutions on MacOS. Check whether you have a dependency on 'io.netty:netty-resolver-dns-native-macos'. Use DEBUG level to see the full stack: {}", MACOS_PROVIDER_CLASS_NAME, th.toString());
                }
            }
        }
        STREAM_PROVIDER_CONSTRUCTOR = constructor;
    }

    private DnsServerAddressStreamProviders() {
    }

    public static DnsServerAddressStreamProvider platformDefault() {
        Constructor<? extends DnsServerAddressStreamProvider> constructor = STREAM_PROVIDER_CONSTRUCTOR;
        if (constructor != null) {
            try {
                return constructor.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            }
        }
        return unixDefault();
    }

    public static DnsServerAddressStreamProvider unixDefault() {
        return DnsServerAddressStreamProviders$DefaultProviderHolder.DEFAULT_DNS_SERVER_ADDRESS_STREAM_PROVIDER;
    }
}
