package io.netty.handler.ssl;

import defpackage.d43;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.AccessController;
import java.util.List;
import java.util.function.BiFunction;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class BouncyCastleAlpnSslUtils {
    private static final Class BC_APPLICATION_PROTOCOL_SELECTOR;
    private static final Method BC_APPLICATION_PROTOCOL_SELECTOR_SELECT;
    private static final Class BC_SSL_PARAMETERS;
    private static final Method GET_APPLICATION_PROTOCOL;
    private static final Method GET_HANDSHAKE_APPLICATION_PROTOCOL;
    private static final Method GET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR;
    private static final Method SET_APPLICATION_PROTOCOLS;
    private static final Method SET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR;
    private static final Method SET_PARAMETERS;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) BouncyCastleAlpnSslUtils.class);

    static {
        Method method;
        Method method2;
        Class<?> cls;
        Method method3;
        Method method4;
        Method method5;
        Method method6;
        Method method7;
        Class<?> cls2 = null;
        try {
            Class<?> cls3 = Class.forName("org.bouncycastle.jsse.BCSSLEngine");
            Class<?> cls4 = Class.forName("org.bouncycastle.jsse.BCSSLParameters");
            Object objNewInstance = cls4.newInstance();
            cls = Class.forName("org.bouncycastle.jsse.BCApplicationProtocolSelector");
            method3 = (Method) AccessController.doPrivileged(new BouncyCastleAlpnSslUtils$1(cls));
            SSLEngine sSLEngineCreateSSLEngine = SslUtils.getSSLContext("BCJSSE").createSSLEngine();
            method4 = (Method) AccessController.doPrivileged(new BouncyCastleAlpnSslUtils$2(cls3, cls4));
            method4.invoke(sSLEngineCreateSSLEngine, objNewInstance);
            method5 = (Method) AccessController.doPrivileged(new BouncyCastleAlpnSslUtils$3(cls4));
            method5.invoke(objNewInstance, EmptyArrays.EMPTY_STRINGS);
            method2 = (Method) AccessController.doPrivileged(new BouncyCastleAlpnSslUtils$4(cls3));
            method2.invoke(sSLEngineCreateSSLEngine, null);
            method6 = (Method) AccessController.doPrivileged(new BouncyCastleAlpnSslUtils$5(cls3));
            method6.invoke(sSLEngineCreateSSLEngine, null);
            method7 = (Method) AccessController.doPrivileged(new BouncyCastleAlpnSslUtils$6(cls3, cls));
            method = (Method) AccessController.doPrivileged(new BouncyCastleAlpnSslUtils$7(cls3));
            method.invoke(sSLEngineCreateSSLEngine, null);
            cls2 = cls4;
        } catch (Throwable th) {
            logger.error("Unable to initialize BouncyCastleAlpnSslUtils.", th);
            method = null;
            method2 = null;
            cls = null;
            method3 = null;
            method4 = null;
            method5 = null;
            method6 = null;
            method7 = null;
        }
        BC_SSL_PARAMETERS = cls2;
        SET_PARAMETERS = method4;
        SET_APPLICATION_PROTOCOLS = method5;
        GET_APPLICATION_PROTOCOL = method2;
        GET_HANDSHAKE_APPLICATION_PROTOCOL = method6;
        SET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR = method7;
        GET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR = method;
        BC_APPLICATION_PROTOCOL_SELECTOR_SELECT = method3;
        BC_APPLICATION_PROTOCOL_SELECTOR = cls;
    }

    private BouncyCastleAlpnSslUtils() {
    }

    public static /* synthetic */ Method access$000() {
        return BC_APPLICATION_PROTOCOL_SELECTOR_SELECT;
    }

    public static String getApplicationProtocol(SSLEngine sSLEngine) {
        try {
            return (String) GET_APPLICATION_PROTOCOL.invoke(sSLEngine, null);
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e2) {
            d43.a(e2);
            return null;
        }
    }

    public static String getHandshakeApplicationProtocol(SSLEngine sSLEngine) {
        try {
            return (String) GET_HANDSHAKE_APPLICATION_PROTOCOL.invoke(sSLEngine, null);
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e2) {
            d43.a(e2);
            return null;
        }
    }

    public static BiFunction<SSLEngine, List<String>, String> getHandshakeApplicationProtocolSelector(SSLEngine sSLEngine) {
        try {
            return new BouncyCastleAlpnSslUtils$9(GET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR.invoke(sSLEngine, null));
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e2) {
            d43.a(e2);
            return null;
        }
    }

    public static void setApplicationProtocols(SSLEngine sSLEngine, List<String> list) {
        SSLParameters sSLParameters = sSLEngine.getSSLParameters();
        String[] strArr = (String[]) list.toArray(EmptyArrays.EMPTY_STRINGS);
        try {
            Object objNewInstance = BC_SSL_PARAMETERS.newInstance();
            SET_APPLICATION_PROTOCOLS.invoke(objNewInstance, strArr);
            SET_PARAMETERS.invoke(sSLEngine, objNewInstance);
            sSLEngine.setSSLParameters(sSLParameters);
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e2) {
            d43.a(e2);
        }
    }

    public static void setHandshakeApplicationProtocolSelector(SSLEngine sSLEngine, BiFunction<SSLEngine, List<String>, String> biFunction) {
        try {
            SET_HANDSHAKE_APPLICATION_PROTOCOL_SELECTOR.invoke(sSLEngine, Proxy.newProxyInstance(BouncyCastleAlpnSslUtils.class.getClassLoader(), new Class[]{BC_APPLICATION_PROTOCOL_SELECTOR}, new BouncyCastleAlpnSslUtils$8(biFunction)));
        } catch (UnsupportedOperationException e) {
            throw e;
        } catch (Exception e2) {
            d43.a(e2);
        }
    }
}
