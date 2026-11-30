package okhttp3;

import defpackage.lt3;
import defpackage.mf0;
import defpackage.nc2;
import defpackage.pf0;
import defpackage.ra0;
import io.netty.handler.codec.http2.Http2CodecUtil;
import io.netty.handler.codec.rtsp.RtspHeaders$Values;
import java.net.Proxy;
import java.net.ProxySelector;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.platform.Platform$Companion;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OkHttpClient$Builder {
    private Authenticator authenticator;
    private Cache cache;
    private int callTimeout;
    private CertificateChainCleaner certificateChainCleaner;
    private CertificatePinner certificatePinner;
    private int connectTimeout;
    private ConnectionPool connectionPool;
    private List<ConnectionSpec> connectionSpecs;
    private CookieJar cookieJar;
    private Dispatcher dispatcher;
    private Dns dns;
    private EventListener$Factory eventListenerFactory;
    private boolean followRedirects;
    private boolean followSslRedirects;
    private HostnameVerifier hostnameVerifier;
    private final List<Interceptor> interceptors;
    private long minWebSocketMessageToCompress;
    private final List<Interceptor> networkInterceptors;
    private int pingInterval;
    private List<? extends Protocol> protocols;
    private Proxy proxy;
    private Authenticator proxyAuthenticator;
    private ProxySelector proxySelector;
    private int readTimeout;
    private boolean retryOnConnectionFailure;
    private RouteDatabase routeDatabase;
    private SocketFactory socketFactory;
    private SSLSocketFactory sslSocketFactoryOrNull;
    private int writeTimeout;
    private X509TrustManager x509TrustManagerOrNull;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OkHttpClient$Builder(OkHttpClient okHttpClient) {
        this();
        okHttpClient.getClass();
        this.dispatcher = okHttpClient.dispatcher();
        this.connectionPool = okHttpClient.connectionPool();
        mf0.y(this.interceptors, okHttpClient.interceptors());
        mf0.y(this.networkInterceptors, okHttpClient.networkInterceptors());
        this.eventListenerFactory = okHttpClient.eventListenerFactory();
        this.retryOnConnectionFailure = okHttpClient.retryOnConnectionFailure();
        this.authenticator = okHttpClient.authenticator();
        this.followRedirects = okHttpClient.followRedirects();
        this.followSslRedirects = okHttpClient.followSslRedirects();
        this.cookieJar = okHttpClient.cookieJar();
        this.cache = okHttpClient.cache();
        this.dns = okHttpClient.dns();
        this.proxy = okHttpClient.proxy();
        this.proxySelector = okHttpClient.proxySelector();
        this.proxyAuthenticator = okHttpClient.proxyAuthenticator();
        this.socketFactory = okHttpClient.socketFactory();
        this.sslSocketFactoryOrNull = OkHttpClient.access$getSslSocketFactoryOrNull$p(okHttpClient);
        this.x509TrustManagerOrNull = okHttpClient.x509TrustManager();
        this.connectionSpecs = okHttpClient.connectionSpecs();
        this.protocols = okHttpClient.protocols();
        this.hostnameVerifier = okHttpClient.hostnameVerifier();
        this.certificatePinner = okHttpClient.certificatePinner();
        this.certificateChainCleaner = okHttpClient.certificateChainCleaner();
        this.callTimeout = okHttpClient.callTimeoutMillis();
        this.connectTimeout = okHttpClient.connectTimeoutMillis();
        this.readTimeout = okHttpClient.readTimeoutMillis();
        this.writeTimeout = okHttpClient.writeTimeoutMillis();
        this.pingInterval = okHttpClient.pingIntervalMillis();
        this.minWebSocketMessageToCompress = okHttpClient.minWebSocketMessageToCompress();
        this.routeDatabase = okHttpClient.getRouteDatabase();
    }

    /* JADX INFO: renamed from: -addInterceptor, reason: not valid java name */
    public final OkHttpClient$Builder m225addInterceptor(Function1 function1) {
        function1.getClass();
        return addInterceptor(new OkHttpClient$Builder$addInterceptor$2(function1));
    }

    /* JADX INFO: renamed from: -addNetworkInterceptor, reason: not valid java name */
    public final OkHttpClient$Builder m226addNetworkInterceptor(Function1 function1) {
        function1.getClass();
        return addNetworkInterceptor(new OkHttpClient$Builder$addNetworkInterceptor$2(function1));
    }

    public final OkHttpClient$Builder addInterceptor(Interceptor interceptor) {
        interceptor.getClass();
        this.interceptors.add(interceptor);
        return this;
    }

    public final OkHttpClient$Builder addNetworkInterceptor(Interceptor interceptor) {
        interceptor.getClass();
        this.networkInterceptors.add(interceptor);
        return this;
    }

    public final OkHttpClient$Builder authenticator(Authenticator authenticator) {
        authenticator.getClass();
        this.authenticator = authenticator;
        return this;
    }

    public final OkHttpClient build() {
        return new OkHttpClient(this);
    }

    public final OkHttpClient$Builder cache(Cache cache) {
        this.cache = cache;
        return this;
    }

    public final OkHttpClient$Builder callTimeout(Duration duration) {
        duration.getClass();
        callTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
        return this;
    }

    public final OkHttpClient$Builder certificatePinner(CertificatePinner certificatePinner) {
        certificatePinner.getClass();
        if (!nc2.a(certificatePinner, this.certificatePinner)) {
            this.routeDatabase = null;
        }
        this.certificatePinner = certificatePinner;
        return this;
    }

    public final OkHttpClient$Builder connectTimeout(Duration duration) {
        duration.getClass();
        connectTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
        return this;
    }

    public final OkHttpClient$Builder connectionPool(ConnectionPool connectionPool) {
        connectionPool.getClass();
        this.connectionPool = connectionPool;
        return this;
    }

    public final OkHttpClient$Builder connectionSpecs(List<ConnectionSpec> list) {
        list.getClass();
        if (!nc2.a(list, this.connectionSpecs)) {
            this.routeDatabase = null;
        }
        this.connectionSpecs = Util.toImmutableList(list);
        return this;
    }

    public final OkHttpClient$Builder cookieJar(CookieJar cookieJar) {
        cookieJar.getClass();
        this.cookieJar = cookieJar;
        return this;
    }

    public final OkHttpClient$Builder dispatcher(Dispatcher dispatcher) {
        dispatcher.getClass();
        this.dispatcher = dispatcher;
        return this;
    }

    public final OkHttpClient$Builder dns(Dns dns) {
        dns.getClass();
        if (!nc2.a(dns, this.dns)) {
            this.routeDatabase = null;
        }
        this.dns = dns;
        return this;
    }

    public final OkHttpClient$Builder eventListener(EventListener eventListener) {
        eventListener.getClass();
        this.eventListenerFactory = Util.asFactory(eventListener);
        return this;
    }

    public final OkHttpClient$Builder eventListenerFactory(EventListener$Factory eventListener$Factory) {
        eventListener$Factory.getClass();
        this.eventListenerFactory = eventListener$Factory;
        return this;
    }

    public final OkHttpClient$Builder followRedirects(boolean z) {
        this.followRedirects = z;
        return this;
    }

    public final OkHttpClient$Builder followSslRedirects(boolean z) {
        this.followSslRedirects = z;
        return this;
    }

    public final Authenticator getAuthenticator$okhttp() {
        return this.authenticator;
    }

    public final Cache getCache$okhttp() {
        return this.cache;
    }

    public final int getCallTimeout$okhttp() {
        return this.callTimeout;
    }

    public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
        return this.certificateChainCleaner;
    }

    public final CertificatePinner getCertificatePinner$okhttp() {
        return this.certificatePinner;
    }

    public final int getConnectTimeout$okhttp() {
        return this.connectTimeout;
    }

    public final ConnectionPool getConnectionPool$okhttp() {
        return this.connectionPool;
    }

    public final List<ConnectionSpec> getConnectionSpecs$okhttp() {
        return this.connectionSpecs;
    }

    public final CookieJar getCookieJar$okhttp() {
        return this.cookieJar;
    }

    public final Dispatcher getDispatcher$okhttp() {
        return this.dispatcher;
    }

    public final Dns getDns$okhttp() {
        return this.dns;
    }

    public final EventListener$Factory getEventListenerFactory$okhttp() {
        return this.eventListenerFactory;
    }

    public final boolean getFollowRedirects$okhttp() {
        return this.followRedirects;
    }

    public final boolean getFollowSslRedirects$okhttp() {
        return this.followSslRedirects;
    }

    public final HostnameVerifier getHostnameVerifier$okhttp() {
        return this.hostnameVerifier;
    }

    public final List<Interceptor> getInterceptors$okhttp() {
        return this.interceptors;
    }

    public final long getMinWebSocketMessageToCompress$okhttp() {
        return this.minWebSocketMessageToCompress;
    }

    public final List<Interceptor> getNetworkInterceptors$okhttp() {
        return this.networkInterceptors;
    }

    public final int getPingInterval$okhttp() {
        return this.pingInterval;
    }

    public final List<Protocol> getProtocols$okhttp() {
        return this.protocols;
    }

    public final Proxy getProxy$okhttp() {
        return this.proxy;
    }

    public final Authenticator getProxyAuthenticator$okhttp() {
        return this.proxyAuthenticator;
    }

    public final ProxySelector getProxySelector$okhttp() {
        return this.proxySelector;
    }

    public final int getReadTimeout$okhttp() {
        return this.readTimeout;
    }

    public final boolean getRetryOnConnectionFailure$okhttp() {
        return this.retryOnConnectionFailure;
    }

    public final RouteDatabase getRouteDatabase$okhttp() {
        return this.routeDatabase;
    }

    public final SocketFactory getSocketFactory$okhttp() {
        return this.socketFactory;
    }

    public final SSLSocketFactory getSslSocketFactoryOrNull$okhttp() {
        return this.sslSocketFactoryOrNull;
    }

    public final int getWriteTimeout$okhttp() {
        return this.writeTimeout;
    }

    public final X509TrustManager getX509TrustManagerOrNull$okhttp() {
        return this.x509TrustManagerOrNull;
    }

    public final OkHttpClient$Builder hostnameVerifier(HostnameVerifier hostnameVerifier) {
        hostnameVerifier.getClass();
        if (!nc2.a(hostnameVerifier, this.hostnameVerifier)) {
            this.routeDatabase = null;
        }
        this.hostnameVerifier = hostnameVerifier;
        return this;
    }

    public final List<Interceptor> interceptors() {
        return this.interceptors;
    }

    public final OkHttpClient$Builder minWebSocketMessageToCompress(long j) {
        if (j >= 0) {
            this.minWebSocketMessageToCompress = j;
            return this;
        }
        lt3.a("minWebSocketMessageToCompress must be positive: ", j);
        return null;
    }

    public final List<Interceptor> networkInterceptors() {
        return this.networkInterceptors;
    }

    public final OkHttpClient$Builder pingInterval(Duration duration) {
        duration.getClass();
        pingInterval(duration.toMillis(), TimeUnit.MILLISECONDS);
        return this;
    }

    public final OkHttpClient$Builder protocols(List<? extends Protocol> list) {
        list.getClass();
        List listL0 = pf0.l0(list);
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        if (!listL0.contains(protocol) && !listL0.contains(Protocol.HTTP_1_1)) {
            ra0.a("protocols must contain h2_prior_knowledge or http/1.1: ", listL0);
            return null;
        }
        if (listL0.contains(protocol) && listL0.size() > 1) {
            ra0.a("protocols containing h2_prior_knowledge cannot use other protocols: ", listL0);
            return null;
        }
        if (listL0.contains(Protocol.HTTP_1_0)) {
            ra0.a("protocols must not contain http/1.0: ", listL0);
            return null;
        }
        if (listL0.contains(null)) {
            xm5.a("protocols must not contain null");
            return null;
        }
        listL0.remove(Protocol.SPDY_3);
        if (!nc2.a(listL0, this.protocols)) {
            this.routeDatabase = null;
        }
        List<? extends Protocol> listUnmodifiableList = Collections.unmodifiableList(listL0);
        listUnmodifiableList.getClass();
        this.protocols = listUnmodifiableList;
        return this;
    }

    public final OkHttpClient$Builder proxy(Proxy proxy) {
        if (!nc2.a(proxy, this.proxy)) {
            this.routeDatabase = null;
        }
        this.proxy = proxy;
        return this;
    }

    public final OkHttpClient$Builder proxyAuthenticator(Authenticator authenticator) {
        authenticator.getClass();
        if (!nc2.a(authenticator, this.proxyAuthenticator)) {
            this.routeDatabase = null;
        }
        this.proxyAuthenticator = authenticator;
        return this;
    }

    public final OkHttpClient$Builder proxySelector(ProxySelector proxySelector) {
        proxySelector.getClass();
        if (!nc2.a(proxySelector, this.proxySelector)) {
            this.routeDatabase = null;
        }
        this.proxySelector = proxySelector;
        return this;
    }

    public final OkHttpClient$Builder readTimeout(Duration duration) {
        duration.getClass();
        readTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
        return this;
    }

    public final OkHttpClient$Builder retryOnConnectionFailure(boolean z) {
        this.retryOnConnectionFailure = z;
        return this;
    }

    public final void setAuthenticator$okhttp(Authenticator authenticator) {
        authenticator.getClass();
        this.authenticator = authenticator;
    }

    public final void setCache$okhttp(Cache cache) {
        this.cache = cache;
    }

    public final void setCallTimeout$okhttp(int i) {
        this.callTimeout = i;
    }

    public final void setCertificateChainCleaner$okhttp(CertificateChainCleaner certificateChainCleaner) {
        this.certificateChainCleaner = certificateChainCleaner;
    }

    public final void setCertificatePinner$okhttp(CertificatePinner certificatePinner) {
        certificatePinner.getClass();
        this.certificatePinner = certificatePinner;
    }

    public final void setConnectTimeout$okhttp(int i) {
        this.connectTimeout = i;
    }

    public final void setConnectionPool$okhttp(ConnectionPool connectionPool) {
        connectionPool.getClass();
        this.connectionPool = connectionPool;
    }

    public final void setConnectionSpecs$okhttp(List<ConnectionSpec> list) {
        list.getClass();
        this.connectionSpecs = list;
    }

    public final void setCookieJar$okhttp(CookieJar cookieJar) {
        cookieJar.getClass();
        this.cookieJar = cookieJar;
    }

    public final void setDispatcher$okhttp(Dispatcher dispatcher) {
        dispatcher.getClass();
        this.dispatcher = dispatcher;
    }

    public final void setDns$okhttp(Dns dns) {
        dns.getClass();
        this.dns = dns;
    }

    public final void setEventListenerFactory$okhttp(EventListener$Factory eventListener$Factory) {
        eventListener$Factory.getClass();
        this.eventListenerFactory = eventListener$Factory;
    }

    public final void setFollowRedirects$okhttp(boolean z) {
        this.followRedirects = z;
    }

    public final void setFollowSslRedirects$okhttp(boolean z) {
        this.followSslRedirects = z;
    }

    public final void setHostnameVerifier$okhttp(HostnameVerifier hostnameVerifier) {
        hostnameVerifier.getClass();
        this.hostnameVerifier = hostnameVerifier;
    }

    public final void setMinWebSocketMessageToCompress$okhttp(long j) {
        this.minWebSocketMessageToCompress = j;
    }

    public final void setPingInterval$okhttp(int i) {
        this.pingInterval = i;
    }

    public final void setProtocols$okhttp(List<? extends Protocol> list) {
        list.getClass();
        this.protocols = list;
    }

    public final void setProxy$okhttp(Proxy proxy) {
        this.proxy = proxy;
    }

    public final void setProxyAuthenticator$okhttp(Authenticator authenticator) {
        authenticator.getClass();
        this.proxyAuthenticator = authenticator;
    }

    public final void setProxySelector$okhttp(ProxySelector proxySelector) {
        this.proxySelector = proxySelector;
    }

    public final void setReadTimeout$okhttp(int i) {
        this.readTimeout = i;
    }

    public final void setRetryOnConnectionFailure$okhttp(boolean z) {
        this.retryOnConnectionFailure = z;
    }

    public final void setRouteDatabase$okhttp(RouteDatabase routeDatabase) {
        this.routeDatabase = routeDatabase;
    }

    public final void setSocketFactory$okhttp(SocketFactory socketFactory) {
        socketFactory.getClass();
        this.socketFactory = socketFactory;
    }

    public final void setSslSocketFactoryOrNull$okhttp(SSLSocketFactory sSLSocketFactory) {
        this.sslSocketFactoryOrNull = sSLSocketFactory;
    }

    public final void setWriteTimeout$okhttp(int i) {
        this.writeTimeout = i;
    }

    public final void setX509TrustManagerOrNull$okhttp(X509TrustManager x509TrustManager) {
        this.x509TrustManagerOrNull = x509TrustManager;
    }

    public final OkHttpClient$Builder socketFactory(SocketFactory socketFactory) {
        socketFactory.getClass();
        if (socketFactory instanceof SSLSocketFactory) {
            xm5.a("socketFactory instanceof SSLSocketFactory");
            return null;
        }
        if (!nc2.a(socketFactory, this.socketFactory)) {
            this.routeDatabase = null;
        }
        this.socketFactory = socketFactory;
        return this;
    }

    public final OkHttpClient$Builder sslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        sSLSocketFactory.getClass();
        if (!nc2.a(sSLSocketFactory, this.sslSocketFactoryOrNull)) {
            this.routeDatabase = null;
        }
        this.sslSocketFactoryOrNull = sSLSocketFactory;
        Platform$Companion platform$Companion = Platform.Companion;
        X509TrustManager x509TrustManagerTrustManager = platform$Companion.get().trustManager(sSLSocketFactory);
        if (x509TrustManagerTrustManager != null) {
            this.x509TrustManagerOrNull = x509TrustManagerTrustManager;
            Platform platform = platform$Companion.get();
            X509TrustManager x509TrustManager = this.x509TrustManagerOrNull;
            x509TrustManager.getClass();
            this.certificateChainCleaner = platform.buildCertificateChainCleaner(x509TrustManager);
            return this;
        }
        StringBuilder sb = new StringBuilder("Unable to extract the trust manager on ");
        sb.append(platform$Companion.get());
        Class<?> cls = sSLSocketFactory.getClass();
        sb.append(", sslSocketFactory is ");
        sb.append(cls);
        throw new IllegalStateException(sb.toString());
    }

    public final OkHttpClient$Builder writeTimeout(Duration duration) {
        duration.getClass();
        writeTimeout(duration.toMillis(), TimeUnit.MILLISECONDS);
        return this;
    }

    public final OkHttpClient$Builder callTimeout(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.callTimeout = Util.checkDuration(RtspHeaders$Values.TIMEOUT, j, timeUnit);
        return this;
    }

    public final OkHttpClient$Builder connectTimeout(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.connectTimeout = Util.checkDuration(RtspHeaders$Values.TIMEOUT, j, timeUnit);
        return this;
    }

    public final OkHttpClient$Builder pingInterval(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.pingInterval = Util.checkDuration("interval", j, timeUnit);
        return this;
    }

    public final OkHttpClient$Builder readTimeout(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.readTimeout = Util.checkDuration(RtspHeaders$Values.TIMEOUT, j, timeUnit);
        return this;
    }

    public final OkHttpClient$Builder writeTimeout(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        this.writeTimeout = Util.checkDuration(RtspHeaders$Values.TIMEOUT, j, timeUnit);
        return this;
    }

    public final OkHttpClient$Builder sslSocketFactory(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
        sSLSocketFactory.getClass();
        x509TrustManager.getClass();
        if (!nc2.a(sSLSocketFactory, this.sslSocketFactoryOrNull) || !nc2.a(x509TrustManager, this.x509TrustManagerOrNull)) {
            this.routeDatabase = null;
        }
        this.sslSocketFactoryOrNull = sSLSocketFactory;
        this.certificateChainCleaner = CertificateChainCleaner.Companion.get(x509TrustManager);
        this.x509TrustManagerOrNull = x509TrustManager;
        return this;
    }

    public OkHttpClient$Builder() {
        this.dispatcher = new Dispatcher();
        this.connectionPool = new ConnectionPool();
        this.interceptors = new ArrayList();
        this.networkInterceptors = new ArrayList();
        this.eventListenerFactory = Util.asFactory(EventListener.NONE);
        this.retryOnConnectionFailure = true;
        Authenticator authenticator = Authenticator.NONE;
        this.authenticator = authenticator;
        this.followRedirects = true;
        this.followSslRedirects = true;
        this.cookieJar = CookieJar.NO_COOKIES;
        this.dns = Dns.SYSTEM;
        this.proxyAuthenticator = authenticator;
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.socketFactory = socketFactory;
        OkHttpClient$Companion okHttpClient$Companion = OkHttpClient.Companion;
        this.connectionSpecs = okHttpClient$Companion.getDEFAULT_CONNECTION_SPECS$okhttp();
        this.protocols = okHttpClient$Companion.getDEFAULT_PROTOCOLS$okhttp();
        this.hostnameVerifier = OkHostnameVerifier.INSTANCE;
        this.certificatePinner = CertificatePinner.DEFAULT;
        this.connectTimeout = Http2CodecUtil.DEFAULT_MAX_QUEUED_CONTROL_FRAMES;
        this.readTimeout = Http2CodecUtil.DEFAULT_MAX_QUEUED_CONTROL_FRAMES;
        this.writeTimeout = Http2CodecUtil.DEFAULT_MAX_QUEUED_CONTROL_FRAMES;
        this.minWebSocketMessageToCompress = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
    }
}
