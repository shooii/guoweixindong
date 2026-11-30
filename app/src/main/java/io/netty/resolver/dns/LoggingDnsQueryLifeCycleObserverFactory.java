package io.netty.resolver.dns;

import io.netty.handler.codec.dns.DnsQuestion;
import io.netty.handler.logging.LogLevel;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogLevel;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class LoggingDnsQueryLifeCycleObserverFactory implements DnsQueryLifecycleObserverFactory {
    private static final InternalLogger DEFAULT_LOGGER = InternalLoggerFactory.getInstance((Class<?>) LoggingDnsQueryLifeCycleObserverFactory.class);
    private final InternalLogLevel level;
    private final InternalLogger logger;

    public LoggingDnsQueryLifeCycleObserverFactory(Class<?> cls, LogLevel logLevel) {
        this.level = checkAndConvertLevel(logLevel);
        this.logger = InternalLoggerFactory.getInstance((Class<?>) ObjectUtil.checkNotNull(cls, "classContext"));
    }

    private static InternalLogLevel checkAndConvertLevel(LogLevel logLevel) {
        return ((LogLevel) ObjectUtil.checkNotNull(logLevel, "level")).toInternalLevel();
    }

    @Override // io.netty.resolver.dns.DnsQueryLifecycleObserverFactory
    public DnsQueryLifecycleObserver newDnsQueryLifecycleObserver(DnsQuestion dnsQuestion) {
        return new LoggingDnsQueryLifecycleObserver(dnsQuestion, this.logger, this.level);
    }

    public LoggingDnsQueryLifeCycleObserverFactory(LogLevel logLevel) {
        this.level = checkAndConvertLevel(logLevel);
        this.logger = DEFAULT_LOGGER;
    }

    public LoggingDnsQueryLifeCycleObserverFactory() {
        this(LogLevel.DEBUG);
    }

    public LoggingDnsQueryLifeCycleObserverFactory(String str, LogLevel logLevel) {
        this.level = checkAndConvertLevel(logLevel);
        this.logger = InternalLoggerFactory.getInstance((String) ObjectUtil.checkNotNull(str, "name"));
    }
}
