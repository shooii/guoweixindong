package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.internal.tcnative.AsyncTask;
import io.netty.internal.tcnative.Buffer;
import io.netty.internal.tcnative.SSL;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.ReferenceCounted;
import io.netty.util.ResourceLeakDetector;
import io.netty.util.ResourceLeakDetectorFactory;
import io.netty.util.ResourceLeakTracker;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.locks.Lock;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLEngineResult$HandshakeStatus;
import javax.net.ssl.SSLEngineResult$Status;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ReferenceCountedOpenSslEngine extends SSLEngine implements ReferenceCounted, ApplicationProtocolAccessor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final SSLEngineResult CLOSED_NOT_HANDSHAKING;
    private static final SSLEngineResult NEED_UNWRAP_CLOSED;
    private static final SSLEngineResult NEED_UNWRAP_OK;
    private static final SSLEngineResult NEED_WRAP_CLOSED;
    private static final SSLEngineResult NEED_WRAP_OK;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_SSLV2 = 0;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_SSLV3 = 1;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1 = 2;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_1 = 3;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_2 = 4;
    private static final int OPENSSL_OP_NO_PROTOCOL_INDEX_TLSv1_3 = 5;
    private Object algorithmConstraints;
    final ByteBufAllocator alloc;
    private final OpenSslApplicationProtocolNegotiator apn;
    private volatile String applicationProtocol;
    private volatile ClientAuth clientAuth;
    private final boolean clientMode;
    private volatile boolean destroyed;
    private final boolean enableOcsp;
    private String endPointIdentificationAlgorithm;
    private final OpenSslEngineMap engineMap;
    private String[] explicitlyEnabledProtocols;
    private ReferenceCountedOpenSslEngine$HandshakeState handshakeState;
    private boolean isInboundDone;
    final boolean jdkCompatibilityMode;
    private volatile long lastAccessed;
    private final ResourceLeakTracker<ReferenceCountedOpenSslEngine> leak;
    private volatile Collection<?> matchers;
    private int maxWrapBufferSize;
    private int maxWrapOverhead;
    private volatile boolean needTask;
    private long networkBIO;
    private boolean outboundClosed;
    private final ReferenceCountedOpenSslContext parentContext;
    private Throwable pendingException;
    private boolean receivedShutdown;
    private final AbstractReferenceCounted refCnt;
    private final OpenSslSession session;
    private boolean sessionSet;
    private final ByteBuffer[] singleDstBuffer;
    private final ByteBuffer[] singleSrcBuffer;
    private List<String> sniHostNames;
    private long ssl;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) ReferenceCountedOpenSslEngine.class);
    private static final ResourceLeakDetector<ReferenceCountedOpenSslEngine> leakDetector = ResourceLeakDetectorFactory.instance().newResourceLeakDetector(ReferenceCountedOpenSslEngine.class);
    private static final int[] OPENSSL_OP_NO_PROTOCOLS = {SSL.SSL_OP_NO_SSLv2, SSL.SSL_OP_NO_SSLv3, SSL.SSL_OP_NO_TLSv1, SSL.SSL_OP_NO_TLSv1_1, SSL.SSL_OP_NO_TLSv1_2, SSL.SSL_OP_NO_TLSv1_3};
    static final int MAX_PLAINTEXT_LENGTH = SSL.SSL_MAX_PLAINTEXT_LENGTH;
    static final int MAX_RECORD_SIZE = SSL.SSL_MAX_RECORD_LENGTH;

    static {
        SSLEngineResult$Status sSLEngineResult$Status = SSLEngineResult$Status.OK;
        SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatus = SSLEngineResult$HandshakeStatus.NEED_UNWRAP;
        NEED_UNWRAP_OK = new SSLEngineResult(sSLEngineResult$Status, sSLEngineResult$HandshakeStatus, 0, 0);
        SSLEngineResult$Status sSLEngineResult$Status2 = SSLEngineResult$Status.CLOSED;
        NEED_UNWRAP_CLOSED = new SSLEngineResult(sSLEngineResult$Status2, sSLEngineResult$HandshakeStatus, 0, 0);
        SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatus2 = SSLEngineResult$HandshakeStatus.NEED_WRAP;
        NEED_WRAP_OK = new SSLEngineResult(sSLEngineResult$Status, sSLEngineResult$HandshakeStatus2, 0, 0);
        NEED_WRAP_CLOSED = new SSLEngineResult(sSLEngineResult$Status2, sSLEngineResult$HandshakeStatus2, 0, 0);
        CLOSED_NOT_HANDSHAKING = new SSLEngineResult(sSLEngineResult$Status2, SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING, 0, 0);
    }

    public ReferenceCountedOpenSslEngine(ReferenceCountedOpenSslContext referenceCountedOpenSslContext, ByteBufAllocator byteBufAllocator, String str, int i, boolean z, boolean z2) {
        OpenSslSession referenceCountedOpenSslEngine$DefaultOpenSslSession;
        super(str, i);
        this.handshakeState = ReferenceCountedOpenSslEngine$HandshakeState.NOT_STARTED;
        this.refCnt = new ReferenceCountedOpenSslEngine$1(this);
        ClientAuth clientAuth = ClientAuth.NONE;
        this.clientAuth = clientAuth;
        this.lastAccessed = -1L;
        this.singleSrcBuffer = new ByteBuffer[1];
        this.singleDstBuffer = new ByteBuffer[1];
        OpenSsl.ensureAvailability();
        this.engineMap = referenceCountedOpenSslContext.engineMap;
        boolean z3 = referenceCountedOpenSslContext.enableOcsp;
        this.enableOcsp = z3;
        this.jdkCompatibilityMode = z;
        this.alloc = (ByteBufAllocator) ObjectUtil.checkNotNull(byteBufAllocator, "alloc");
        this.apn = (OpenSslApplicationProtocolNegotiator) referenceCountedOpenSslContext.applicationProtocolNegotiator();
        boolean zIsClient = referenceCountedOpenSslContext.isClient();
        this.clientMode = zIsClient;
        if (PlatformDependent.javaVersion() >= 7) {
            referenceCountedOpenSslEngine$DefaultOpenSslSession = new ReferenceCountedOpenSslEngine$2(this, new ReferenceCountedOpenSslEngine$DefaultOpenSslSession(this, referenceCountedOpenSslContext.sessionContext()));
            this.session = referenceCountedOpenSslEngine$DefaultOpenSslSession;
        } else {
            referenceCountedOpenSslEngine$DefaultOpenSslSession = new ReferenceCountedOpenSslEngine$DefaultOpenSslSession(this, referenceCountedOpenSslContext.sessionContext());
            this.session = referenceCountedOpenSslEngine$DefaultOpenSslSession;
        }
        if (!referenceCountedOpenSslContext.sessionContext().useKeyManager()) {
            referenceCountedOpenSslEngine$DefaultOpenSslSession.setLocalCertificate(referenceCountedOpenSslContext.keyCertChain);
        }
        Lock lock = referenceCountedOpenSslContext.ctxLock.readLock();
        lock.lock();
        try {
            long jNewSSL = SSL.newSSL(referenceCountedOpenSslContext.ctx, !referenceCountedOpenSslContext.isClient());
            lock.unlock();
            synchronized (this) {
                this.ssl = jNewSSL;
                try {
                    this.networkBIO = SSL.bioNewByteBuffer(jNewSSL, referenceCountedOpenSslContext.getBioNonApplicationBufferSize());
                    if (!zIsClient) {
                        clientAuth = referenceCountedOpenSslContext.clientAuth;
                    }
                    setClientAuth(clientAuth);
                    String[] strArr = referenceCountedOpenSslContext.protocols;
                    if (strArr != null) {
                        setEnabledProtocols0(strArr, true);
                    } else {
                        this.explicitlyEnabledProtocols = getEnabledProtocols();
                    }
                    if (zIsClient && SslUtils.isValidHostNameForSNI(str) && (PlatformDependent.javaVersion() < 8 || Java8SslUtils.isValidHostNameForSNI(str))) {
                        SSL.setTlsExtHostName(this.ssl, str);
                        this.sniHostNames = Collections.singletonList(str);
                    }
                    if (z3) {
                        SSL.enableOcsp(this.ssl);
                    }
                    if (!z) {
                        long j = this.ssl;
                        SSL.setMode(j, SSL.getMode(j) | SSL.SSL_MODE_ENABLE_PARTIAL_WRITE);
                    }
                    if (isProtocolEnabled(SSL.getOptions(this.ssl), SSL.SSL_OP_NO_TLSv1_3, SslProtocols.TLS_v1_3)) {
                        if (zIsClient ? ReferenceCountedOpenSslContext.CLIENT_ENABLE_SESSION_TICKET_TLSV13 : ReferenceCountedOpenSslContext.SERVER_ENABLE_SESSION_TICKET_TLSV13) {
                            SSL.clearOptions(this.ssl, SSL.SSL_OP_NO_TICKET);
                        }
                    }
                    if (OpenSsl.isBoringSSL() && zIsClient) {
                        SSL.setRenegotiateMode(this.ssl, SSL.SSL_RENEGOTIATE_ONCE);
                    }
                    calculateMaxWrapOverhead();
                } catch (Throwable th) {
                    shutdown();
                    PlatformDependent.throwException(th);
                }
            }
            this.parentContext = referenceCountedOpenSslContext;
            referenceCountedOpenSslContext.retain();
            this.leak = z2 ? leakDetector.track(this) : null;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    public static /* synthetic */ ResourceLeakTracker access$000(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine) {
        return referenceCountedOpenSslEngine.leak;
    }

    public static /* synthetic */ ReferenceCountedOpenSslContext access$100(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine) {
        return referenceCountedOpenSslEngine.parentContext;
    }

    public static /* synthetic */ String access$1000(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, String str) {
        return referenceCountedOpenSslEngine.toJavaCipherSuite(str);
    }

    public static /* synthetic */ boolean access$1100(Object[] objArr) {
        return isEmpty(objArr);
    }

    public static /* synthetic */ boolean access$1200(byte[] bArr) {
        return isEmpty(bArr);
    }

    public static /* synthetic */ void access$1300(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine) {
        referenceCountedOpenSslEngine.calculateMaxWrapOverhead();
    }

    public static /* synthetic */ ReferenceCountedOpenSslEngine$HandshakeState access$1402(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, ReferenceCountedOpenSslEngine$HandshakeState referenceCountedOpenSslEngine$HandshakeState) {
        referenceCountedOpenSslEngine.handshakeState = referenceCountedOpenSslEngine$HandshakeState;
        return referenceCountedOpenSslEngine$HandshakeState;
    }

    public static /* synthetic */ boolean access$200(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine) {
        return referenceCountedOpenSslEngine.clientMode;
    }

    public static /* synthetic */ List access$300(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine) {
        return referenceCountedOpenSslEngine.sniHostNames;
    }

    public static /* synthetic */ boolean access$400(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine) {
        return referenceCountedOpenSslEngine.isDestroyed();
    }

    public static /* synthetic */ long access$500(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine) {
        return referenceCountedOpenSslEngine.ssl;
    }

    public static /* synthetic */ boolean access$600(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine) {
        return referenceCountedOpenSslEngine.enableOcsp;
    }

    public static /* synthetic */ void access$700(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine, Runnable runnable) {
        referenceCountedOpenSslEngine.runAndResetNeedTask(runnable);
    }

    public static /* synthetic */ OpenSslSession access$800(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine) {
        return referenceCountedOpenSslEngine.session;
    }

    public static /* synthetic */ long access$900(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine) {
        return referenceCountedOpenSslEngine.lastAccessed;
    }

    private static long bufferAddress(ByteBuffer byteBuffer) {
        return PlatformDependent.hasUnsafe() ? PlatformDependent.directBufferAddress(byteBuffer) : Buffer.address(byteBuffer);
    }

    private void calculateMaxWrapOverhead() {
        this.maxWrapOverhead = SSL.getMaxWrapOverhead(this.ssl);
        this.maxWrapBufferSize = this.jdkCompatibilityMode ? maxEncryptedPacketLength0() : maxEncryptedPacketLength0() << 4;
    }

    private void checkEngineClosed() throws SSLException {
        if (isDestroyed()) {
            throw new SSLException("engine closed");
        }
    }

    private void closeAll() throws SSLException {
        this.receivedShutdown = true;
        closeOutbound();
        closeInbound();
    }

    private boolean doSSLShutdown() {
        if (SSL.isInInit(this.ssl) != 0) {
            return false;
        }
        int iShutdownSSL = SSL.shutdownSSL(this.ssl);
        if (iShutdownSSL >= 0) {
            return true;
        }
        int error = SSL.getError(this.ssl, iShutdownSSL);
        if (error != SSL.SSL_ERROR_SYSCALL && error != SSL.SSL_ERROR_SSL) {
            SSL.clearError();
            return true;
        }
        InternalLogger internalLogger = logger;
        if (internalLogger.isDebugEnabled()) {
            int lastErrorNumber = SSL.getLastErrorNumber();
            internalLogger.debug("SSL_shutdown failed: OpenSSL error: {} {}", Integer.valueOf(lastErrorNumber), SSL.getErrorString(lastErrorNumber));
        }
        shutdown();
        return false;
    }

    private SSLEngineResult handleUnwrapException(int i, int i2, SSLException sSLException) throws SSLException {
        int lastErrorNumber = SSL.getLastErrorNumber();
        if (lastErrorNumber != 0) {
            return sslReadErrorResult(SSL.SSL_ERROR_SSL, lastErrorNumber, i, i2);
        }
        throw sSLException;
    }

    private SSLEngineResult$HandshakeStatus handshake() throws SSLException {
        if (this.needTask) {
            return SSLEngineResult$HandshakeStatus.NEED_TASK;
        }
        if (this.handshakeState == ReferenceCountedOpenSslEngine$HandshakeState.FINISHED) {
            return SSLEngineResult$HandshakeStatus.FINISHED;
        }
        checkEngineClosed();
        if (this.pendingException != null) {
            if (SSL.doHandshake(this.ssl) <= 0) {
                SSL.clearError();
            }
            return handshakeException();
        }
        this.engineMap.add(this);
        if (!this.sessionSet) {
            this.parentContext.sessionContext().setSessionFromCache(getPeerHost(), getPeerPort(), this.ssl);
            this.sessionSet = true;
        }
        if (this.lastAccessed == -1) {
            this.lastAccessed = System.currentTimeMillis();
        }
        int iDoHandshake = SSL.doHandshake(this.ssl);
        if (iDoHandshake > 0) {
            if (SSL.bioLengthNonApplication(this.networkBIO) > 0) {
                return SSLEngineResult$HandshakeStatus.NEED_WRAP;
            }
            this.session.handshakeFinished(SSL.getSessionId(this.ssl), SSL.getCipherForSSL(this.ssl), SSL.getVersion(this.ssl), SSL.getPeerCertificate(this.ssl), SSL.getPeerCertChain(this.ssl), SSL.getTime(this.ssl) * 1000, 1000 * this.parentContext.sessionTimeout());
            selectApplicationProtocol();
            return SSLEngineResult$HandshakeStatus.FINISHED;
        }
        int error = SSL.getError(this.ssl, iDoHandshake);
        if (error == SSL.SSL_ERROR_WANT_READ || error == SSL.SSL_ERROR_WANT_WRITE) {
            return pendingStatus(SSL.bioLengthNonApplication(this.networkBIO));
        }
        if (error == SSL.SSL_ERROR_WANT_X509_LOOKUP || error == SSL.SSL_ERROR_WANT_CERTIFICATE_VERIFY || error == SSL.SSL_ERROR_WANT_PRIVATE_KEY_OPERATION) {
            return SSLEngineResult$HandshakeStatus.NEED_TASK;
        }
        if (needWrapAgain(SSL.getLastErrorNumber())) {
            return SSLEngineResult$HandshakeStatus.NEED_WRAP;
        }
        if (this.pendingException != null) {
            return handshakeException();
        }
        throw shutdownWithError("SSL_do_handshake", error);
    }

    private SSLEngineResult$HandshakeStatus handshakeException() throws SSLException {
        if (SSL.bioLengthNonApplication(this.networkBIO) > 0) {
            return SSLEngineResult$HandshakeStatus.NEED_WRAP;
        }
        Throwable th = this.pendingException;
        this.pendingException = null;
        shutdown();
        if (th instanceof SSLHandshakeException) {
            throw ((SSLHandshakeException) th);
        }
        SSLHandshakeException sSLHandshakeException = new SSLHandshakeException("General OpenSslEngine problem");
        sSLHandshakeException.initCause(th);
        throw sSLHandshakeException;
    }

    private boolean isBytesAvailableEnoughForWrap(int i, int i2, int i3) {
        return ((long) i) - (((long) this.maxWrapOverhead) * ((long) i3)) >= ((long) i2);
    }

    private boolean isDestroyed() {
        return this.destroyed;
    }

    private static boolean isEmpty(Object[] objArr) {
        return objArr == null || objArr.length == 0;
    }

    private static boolean isEndPointVerificationEnabled(String str) {
        return (str == null || str.isEmpty()) ? false : true;
    }

    private static boolean isProtocolEnabled(int i, int i2, String str) {
        return (i & i2) == 0 && OpenSsl.SUPPORTED_PROTOCOLS_SET.contains(str);
    }

    private SSLEngineResult$HandshakeStatus mayFinishHandshake(SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatus) throws SSLException {
        if (sSLEngineResult$HandshakeStatus == SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING) {
            if (this.handshakeState != ReferenceCountedOpenSslEngine$HandshakeState.FINISHED) {
                return handshake();
            }
            if (!isDestroyed() && SSL.bioLengthNonApplication(this.networkBIO) > 0) {
                return SSLEngineResult$HandshakeStatus.NEED_WRAP;
            }
        }
        return sSLEngineResult$HandshakeStatus;
    }

    private boolean needPendingStatus() {
        if (this.handshakeState == ReferenceCountedOpenSslEngine$HandshakeState.NOT_STARTED || isDestroyed()) {
            return false;
        }
        return this.handshakeState != ReferenceCountedOpenSslEngine$HandshakeState.FINISHED || isInboundDone() || isOutboundDone();
    }

    private boolean needWrapAgain(int i) {
        if (SSL.bioLengthNonApplication(this.networkBIO) <= 0) {
            return false;
        }
        String errorString = SSL.getErrorString(i);
        Throwable sSLException = this.handshakeState == ReferenceCountedOpenSslEngine$HandshakeState.FINISHED ? new SSLException(errorString) : new SSLHandshakeException(errorString);
        Throwable th = this.pendingException;
        if (th == null) {
            this.pendingException = sSLException;
        } else {
            ThrowableUtil.addSuppressed(th, sSLException);
        }
        SSL.clearError();
        return true;
    }

    private SSLEngineResult newResult(SSLEngineResult$Status sSLEngineResult$Status, SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatus, int i, int i2) {
        if (!isOutboundDone()) {
            if (sSLEngineResult$HandshakeStatus == SSLEngineResult$HandshakeStatus.NEED_TASK) {
                this.needTask = true;
            }
            return new SSLEngineResult(sSLEngineResult$Status, sSLEngineResult$HandshakeStatus, i, i2);
        }
        if (isInboundDone()) {
            sSLEngineResult$HandshakeStatus = SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING;
            shutdown();
        }
        return new SSLEngineResult(SSLEngineResult$Status.CLOSED, sSLEngineResult$HandshakeStatus, i, i2);
    }

    private SSLEngineResult newResultMayFinishHandshake(SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatus, int i, int i2) throws SSLException {
        return newResult(mayFinishHandshake(sSLEngineResult$HandshakeStatus, i, i2), i, i2);
    }

    private static SSLEngineResult$HandshakeStatus pendingStatus(int i) {
        return i > 0 ? SSLEngineResult$HandshakeStatus.NEED_WRAP : SSLEngineResult$HandshakeStatus.NEED_UNWRAP;
    }

    private int readPlaintextData(ByteBuffer byteBuffer) throws SSLException {
        int iPosition = byteBuffer.position();
        if (byteBuffer.isDirect()) {
            int fromSSL = SSL.readFromSSL(this.ssl, bufferAddress(byteBuffer) + ((long) iPosition), byteBuffer.limit() - iPosition);
            if (fromSSL > 0) {
                byteBuffer.position(iPosition + fromSSL);
            }
            return fromSSL;
        }
        int iLimit = byteBuffer.limit();
        int iMin = Math.min(maxEncryptedPacketLength0(), iLimit - iPosition);
        ByteBuf byteBufDirectBuffer = this.alloc.directBuffer(iMin);
        try {
            int fromSSL2 = SSL.readFromSSL(this.ssl, OpenSsl.memoryAddress(byteBufDirectBuffer), iMin);
            if (fromSSL2 > 0) {
                byteBuffer.limit(iPosition + fromSSL2);
                byteBufDirectBuffer.getBytes(byteBufDirectBuffer.readerIndex(), byteBuffer);
                byteBuffer.limit(iLimit);
            }
            return fromSSL2;
        } finally {
            byteBufDirectBuffer.release();
        }
    }

    private void rejectRemoteInitiatedRenegotiation() throws SSLHandshakeException {
        if (isDestroyed()) {
            return;
        }
        if (((this.clientMode || SSL.getHandshakeCount(this.ssl) <= 1) && (!this.clientMode || SSL.getHandshakeCount(this.ssl) <= 2)) || SslProtocols.TLS_v1_3.equals(this.session.getProtocol()) || this.handshakeState != ReferenceCountedOpenSslEngine$HandshakeState.FINISHED) {
            return;
        }
        shutdown();
        throw new SSLHandshakeException("remote-initiated renegotiation not allowed");
    }

    private void resetSingleDstBuffer() {
        this.singleDstBuffer[0] = null;
    }

    private void resetSingleSrcBuffer() {
        this.singleSrcBuffer[0] = null;
    }

    private synchronized void runAndResetNeedTask(Runnable runnable) {
        try {
            if (isDestroyed()) {
                this.needTask = false;
            } else {
                runnable.run();
                this.needTask = false;
            }
        } catch (Throwable th) {
            this.needTask = false;
            throw th;
        }
    }

    private void selectApplicationProtocol() throws SSLException {
        ApplicationProtocolConfig$SelectedListenerFailureBehavior applicationProtocolConfig$SelectedListenerFailureBehaviorSelectedListenerFailureBehavior = this.apn.selectedListenerFailureBehavior();
        List<String> listProtocols = this.apn.protocols();
        int i = ReferenceCountedOpenSslEngine$3.$SwitchMap$io$netty$handler$ssl$ApplicationProtocolConfig$Protocol[this.apn.protocol().ordinal()];
        if (i != 1) {
            if (i == 2) {
                String alpnSelected = SSL.getAlpnSelected(this.ssl);
                if (alpnSelected != null) {
                    this.applicationProtocol = selectApplicationProtocol(listProtocols, applicationProtocolConfig$SelectedListenerFailureBehaviorSelectedListenerFailureBehavior, alpnSelected);
                    return;
                }
                return;
            }
            if (i == 3) {
                String nextProtoNegotiated = SSL.getNextProtoNegotiated(this.ssl);
                if (nextProtoNegotiated != null) {
                    this.applicationProtocol = selectApplicationProtocol(listProtocols, applicationProtocolConfig$SelectedListenerFailureBehaviorSelectedListenerFailureBehavior, nextProtoNegotiated);
                    return;
                }
                return;
            }
            if (i != 4) {
                nv3.a();
                return;
            }
            String alpnSelected2 = SSL.getAlpnSelected(this.ssl);
            if (alpnSelected2 == null) {
                alpnSelected2 = SSL.getNextProtoNegotiated(this.ssl);
            }
            if (alpnSelected2 != null) {
                this.applicationProtocol = selectApplicationProtocol(listProtocols, applicationProtocolConfig$SelectedListenerFailureBehaviorSelectedListenerFailureBehavior, alpnSelected2);
            }
        }
    }

    private void setClientAuth(ClientAuth clientAuth) {
        if (this.clientMode) {
            return;
        }
        synchronized (this) {
            try {
                if (this.clientAuth == clientAuth) {
                    return;
                }
                if (!isDestroyed()) {
                    int i = ReferenceCountedOpenSslEngine$3.$SwitchMap$io$netty$handler$ssl$ClientAuth[clientAuth.ordinal()];
                    if (i == 1) {
                        SSL.setVerify(this.ssl, 0, 10);
                    } else if (i == 2) {
                        SSL.setVerify(this.ssl, 2, 10);
                    } else {
                        if (i != 3) {
                            throw new Error(clientAuth.toString());
                        }
                        SSL.setVerify(this.ssl, 1, 10);
                    }
                }
                this.clientAuth = clientAuth;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0035 A[PHI: r0 r5
  0x0035: PHI (r0v15 int) = (r0v7 int), (r0v9 int), (r0v11 int), (r0v13 int), (r0v16 int) binds: [B:45:0x0070, B:38:0x0061, B:31:0x0052, B:24:0x0043, B:17:0x0033] A[DONT_GENERATE, DONT_INLINE]
  0x0035: PHI (r5v13 int) = (r5v9 int), (r5v10 int), (r5v11 int), (r5v12 int), (r5v0 int) binds: [B:45:0x0070, B:38:0x0061, B:31:0x0052, B:24:0x0043, B:17:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    private void setEnabledProtocols0(String[] strArr, boolean z) {
        ObjectUtil.checkNotNullWithIAE(strArr, "protocols");
        int length = OPENSSL_OP_NO_PROTOCOLS.length;
        int length2 = strArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = 1;
            if (i >= length2) {
                synchronized (this) {
                    if (z) {
                        try {
                            this.explicitlyEnabledProtocols = strArr;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (isDestroyed()) {
                        throw new IllegalStateException("failed to enable protocols: " + Arrays.asList(strArr));
                    }
                    SSL.clearOptions(this.ssl, SSL.SSL_OP_NO_SSLv2 | SSL.SSL_OP_NO_SSLv3 | SSL.SSL_OP_NO_TLSv1 | SSL.SSL_OP_NO_TLSv1_1 | SSL.SSL_OP_NO_TLSv1_2 | SSL.SSL_OP_NO_TLSv1_3);
                    int i4 = 0;
                    for (int i5 = 0; i5 < length; i5++) {
                        i4 |= OPENSSL_OP_NO_PROTOCOLS[i5];
                    }
                    int i6 = i2 + 1;
                    while (true) {
                        int[] iArr = OPENSSL_OP_NO_PROTOCOLS;
                        if (i6 < iArr.length) {
                            i4 |= iArr[i6];
                            i6++;
                        } else {
                            SSL.setOptions(this.ssl, i4);
                        }
                    }
                }
                return;
            }
            String str = strArr[i];
            if (!OpenSsl.SUPPORTED_PROTOCOLS_SET.contains(str)) {
                tk5.a("Protocol ", str, " is not supported.");
                return;
            }
            if (str.equals(SslProtocols.SSL_v2)) {
                if (length > 0) {
                    length = 0;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
            } else if (str.equals(SslProtocols.SSL_v3)) {
                if (length > 1) {
                    length = 1;
                }
                if (i2 < 1) {
                    i2 = i3;
                }
            } else if (str.equals(SslProtocols.TLS_v1)) {
                i3 = 2;
                if (length > 2) {
                    length = 2;
                }
                if (i2 < 2) {
                    i2 = i3;
                }
            } else if (str.equals(SslProtocols.TLS_v1_1)) {
                i3 = 3;
                if (length > 3) {
                    length = 3;
                }
                if (i2 < 3) {
                    i2 = i3;
                }
            } else if (str.equals(SslProtocols.TLS_v1_2)) {
                i3 = 4;
                if (length > 4) {
                    length = 4;
                }
                if (i2 < 4) {
                    i2 = i3;
                }
            } else if (str.equals(SslProtocols.TLS_v1_3)) {
                i3 = 5;
                if (length > 5) {
                    length = 5;
                }
                if (i2 < 5) {
                    i2 = i3;
                }
            }
            i++;
        }
    }

    private SSLException shutdownWithError(String str, int i, int i2) {
        String errorString = SSL.getErrorString(i2);
        InternalLogger internalLogger = logger;
        if (internalLogger.isDebugEnabled()) {
            internalLogger.debug("{} failed with {}: OpenSSL error: {} {}", str, Integer.valueOf(i), Integer.valueOf(i2), errorString);
        }
        shutdown();
        if (this.handshakeState == ReferenceCountedOpenSslEngine$HandshakeState.FINISHED) {
            return new SSLException(errorString);
        }
        SSLHandshakeException sSLHandshakeException = new SSLHandshakeException(errorString);
        Throwable th = this.pendingException;
        if (th != null) {
            sSLHandshakeException.initCause(th);
            this.pendingException = null;
        }
        return sSLHandshakeException;
    }

    private ByteBuffer[] singleDstBuffer(ByteBuffer byteBuffer) {
        ByteBuffer[] byteBufferArr = this.singleDstBuffer;
        byteBufferArr[0] = byteBuffer;
        return byteBufferArr;
    }

    private ByteBuffer[] singleSrcBuffer(ByteBuffer byteBuffer) {
        ByteBuffer[] byteBufferArr = this.singleSrcBuffer;
        byteBufferArr[0] = byteBuffer;
        return byteBufferArr;
    }

    private int sslPending0() {
        if (this.handshakeState != ReferenceCountedOpenSslEngine$HandshakeState.FINISHED) {
            return 0;
        }
        return SSL.sslPending(this.ssl);
    }

    private SSLEngineResult sslReadErrorResult(int i, int i2, int i3, int i4) throws SSLException {
        if (needWrapAgain(i2)) {
            return new SSLEngineResult(SSLEngineResult$Status.OK, SSLEngineResult$HandshakeStatus.NEED_WRAP, i3, i4);
        }
        throw shutdownWithError("SSL_read", i, i2);
    }

    private String toJavaCipherSuite(String str) {
        if (str == null) {
            return null;
        }
        return CipherSuiteConverter.toJava(str, toJavaCipherSuitePrefix(SSL.getVersion(this.ssl)));
    }

    private static String toJavaCipherSuitePrefix(String str) {
        char cCharAt = 0;
        if (str != null && !str.isEmpty()) {
            cCharAt = str.charAt(0);
        }
        if (cCharAt != 'S') {
            return cCharAt != 'T' ? "UNKNOWN" : "TLS";
        }
        return "SSL";
    }

    private ByteBuf writeEncryptedData(ByteBuffer byteBuffer, int i) throws SSLException {
        int iPosition = byteBuffer.position();
        if (byteBuffer.isDirect()) {
            SSL.bioSetByteBuffer(this.networkBIO, bufferAddress(byteBuffer) + ((long) iPosition), i, false);
            return null;
        }
        ByteBuf byteBufDirectBuffer = this.alloc.directBuffer(i);
        try {
            int iLimit = byteBuffer.limit();
            byteBuffer.limit(iPosition + i);
            byteBufDirectBuffer.writeBytes(byteBuffer);
            byteBuffer.position(iPosition);
            byteBuffer.limit(iLimit);
            SSL.bioSetByteBuffer(this.networkBIO, OpenSsl.memoryAddress(byteBufDirectBuffer), i, false);
            return byteBufDirectBuffer;
        } catch (Throwable th) {
            byteBufDirectBuffer.release();
            PlatformDependent.throwException(th);
            return null;
        }
    }

    private int writePlaintextData(ByteBuffer byteBuffer, int i) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        if (byteBuffer.isDirect()) {
            int iWriteToSSL = SSL.writeToSSL(this.ssl, bufferAddress(byteBuffer) + ((long) iPosition), i);
            if (iWriteToSSL > 0) {
                byteBuffer.position(iPosition + iWriteToSSL);
            }
            return iWriteToSSL;
        }
        ByteBuf byteBufDirectBuffer = this.alloc.directBuffer(i);
        try {
            byteBuffer.limit(iPosition + i);
            byteBufDirectBuffer.setBytes(0, byteBuffer);
            byteBuffer.limit(iLimit);
            int iWriteToSSL2 = SSL.writeToSSL(this.ssl, OpenSsl.memoryAddress(byteBufDirectBuffer), i);
            if (iWriteToSSL2 > 0) {
                byteBuffer.position(iPosition + iWriteToSSL2);
            } else {
                byteBuffer.position(iPosition);
            }
            return iWriteToSSL2;
        } finally {
            byteBufDirectBuffer.release();
        }
    }

    public final synchronized String[] authMethods() {
        if (isDestroyed()) {
            return EmptyArrays.EMPTY_STRINGS;
        }
        return SSL.authenticationMethods(this.ssl);
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized void beginHandshake() throws SSLException {
        try {
            int i = ReferenceCountedOpenSslEngine$3.$SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[this.handshakeState.ordinal()];
            if (i == 1) {
                this.handshakeState = ReferenceCountedOpenSslEngine$HandshakeState.STARTED_EXPLICITLY;
                if (handshake() == SSLEngineResult$HandshakeStatus.NEED_TASK) {
                    this.needTask = true;
                }
                calculateMaxWrapOverhead();
            } else {
                if (i == 2) {
                    throw new SSLException("renegotiation unsupported");
                }
                if (i == 3) {
                    checkEngineClosed();
                    this.handshakeState = ReferenceCountedOpenSslEngine$HandshakeState.STARTED_EXPLICITLY;
                    calculateMaxWrapOverhead();
                } else if (i != 4) {
                    throw new Error();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void bioSetFd(int i) {
        if (!isDestroyed()) {
            SSL.bioSetFd(this.ssl, i);
        }
    }

    public final int calculateMaxLengthForWrap(int i, int i2) {
        return (int) Math.min(this.maxWrapBufferSize, ((long) i) + (((long) this.maxWrapOverhead) * ((long) i2)));
    }

    public final boolean checkSniHostnameMatch(byte[] bArr) {
        return Java8SslUtils.checkSniHostnameMatch(this.matchers, bArr);
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized void closeInbound() throws SSLException {
        try {
            if (this.isInboundDone) {
                return;
            }
            this.isInboundDone = true;
            if (isOutboundDone()) {
                shutdown();
            }
            if (this.handshakeState != ReferenceCountedOpenSslEngine$HandshakeState.NOT_STARTED && !this.receivedShutdown) {
                throw new SSLException("Inbound closed before receiving peer's close_notify: possible truncation attack?");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized void closeOutbound() {
        try {
            if (this.outboundClosed) {
                return;
            }
            this.outboundClosed = true;
            if (this.handshakeState == ReferenceCountedOpenSslEngine$HandshakeState.NOT_STARTED || isDestroyed()) {
                shutdown();
            } else {
                int shutdown = SSL.getShutdown(this.ssl);
                int i = SSL.SSL_SENT_SHUTDOWN;
                if ((shutdown & i) != i) {
                    doSSLShutdown();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public String getApplicationProtocol() {
        return this.applicationProtocol;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized Runnable getDelegatedTask() {
        if (isDestroyed()) {
            return null;
        }
        Runnable task = SSL.getTask(this.ssl);
        if (task == null) {
            return null;
        }
        if (task instanceof AsyncTask) {
            return new ReferenceCountedOpenSslEngine$AsyncTaskDecorator(this, (AsyncTask) task);
        }
        return new ReferenceCountedOpenSslEngine$TaskDecorator(this, task);
    }

    @Override // javax.net.ssl.SSLEngine
    public final boolean getEnableSessionCreation() {
        return false;
    }

    @Override // javax.net.ssl.SSLEngine
    public final String[] getEnabledCipherSuites() {
        String[] strArr;
        boolean z;
        synchronized (this) {
            try {
                if (isDestroyed()) {
                    return EmptyArrays.EMPTY_STRINGS;
                }
                String[] ciphers = SSL.getCiphers(this.ssl);
                if (isProtocolEnabled(SSL.getOptions(this.ssl), SSL.SSL_OP_NO_TLSv1_3, SslProtocols.TLS_v1_3)) {
                    strArr = OpenSsl.EXTRA_SUPPORTED_TLS_1_3_CIPHERS;
                    z = true;
                } else {
                    strArr = EmptyArrays.EMPTY_STRINGS;
                    z = false;
                }
                if (ciphers == null) {
                    return EmptyArrays.EMPTY_STRINGS;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet(ciphers.length + strArr.length);
                synchronized (this) {
                    for (int i = 0; i < ciphers.length; i++) {
                        try {
                            String javaCipherSuite = toJavaCipherSuite(ciphers[i]);
                            if (javaCipherSuite == null) {
                                javaCipherSuite = ciphers[i];
                            }
                            if ((z && OpenSsl.isTlsv13Supported()) || !SslUtils.isTLSv13Cipher(javaCipherSuite)) {
                                linkedHashSet.add(javaCipherSuite);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Collections.addAll(linkedHashSet, strArr);
                }
                return (String[]) linkedHashSet.toArray(new String[0]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final String[] getEnabledProtocols() {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(SslProtocols.SSL_v2_HELLO);
        synchronized (this) {
            if (isDestroyed()) {
                return (String[]) arrayList.toArray(new String[0]);
            }
            int options = SSL.getOptions(this.ssl);
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_TLSv1, SslProtocols.TLS_v1)) {
                arrayList.add(SslProtocols.TLS_v1);
            }
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_TLSv1_1, SslProtocols.TLS_v1_1)) {
                arrayList.add(SslProtocols.TLS_v1_1);
            }
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_TLSv1_2, SslProtocols.TLS_v1_2)) {
                arrayList.add(SslProtocols.TLS_v1_2);
            }
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_TLSv1_3, SslProtocols.TLS_v1_3)) {
                arrayList.add(SslProtocols.TLS_v1_3);
            }
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_SSLv2, SslProtocols.SSL_v2)) {
                arrayList.add(SslProtocols.SSL_v2);
            }
            if (isProtocolEnabled(options, SSL.SSL_OP_NO_SSLv3, SslProtocols.SSL_v3)) {
                arrayList.add(SslProtocols.SSL_v3);
            }
            return (String[]) arrayList.toArray(new String[0]);
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public String getHandshakeApplicationProtocol() {
        return this.applicationProtocol;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLSession getHandshakeSession() {
        int i = ReferenceCountedOpenSslEngine$3.$SwitchMap$io$netty$handler$ssl$ReferenceCountedOpenSslEngine$HandshakeState[this.handshakeState.ordinal()];
        if (i == 1 || i == 2) {
            return null;
        }
        return this.session;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult$HandshakeStatus getHandshakeStatus() {
        if (!needPendingStatus()) {
            return SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING;
        }
        if (this.needTask) {
            return SSLEngineResult$HandshakeStatus.NEED_TASK;
        }
        return pendingStatus(SSL.bioLengthNonApplication(this.networkBIO));
    }

    @Override // javax.net.ssl.SSLEngine
    public final boolean getNeedClientAuth() {
        return this.clientAuth == ClientAuth.REQUIRE;
    }

    @Override // io.netty.handler.ssl.ApplicationProtocolAccessor
    public String getNegotiatedApplicationProtocol() {
        return this.applicationProtocol;
    }

    public byte[] getOcspResponse() {
        if (!this.enableOcsp) {
            uk5.a("OCSP stapling is not enabled");
            return null;
        }
        if (!this.clientMode) {
            uk5.a("Not a client SSLEngine");
            return null;
        }
        synchronized (this) {
            try {
                if (isDestroyed()) {
                    return EmptyArrays.EMPTY_BYTES;
                }
                return SSL.getOcspResponse(this.ssl);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLParameters getSSLParameters() {
        SSLParameters sSLParameters;
        try {
            sSLParameters = super.getSSLParameters();
            int iJavaVersion = PlatformDependent.javaVersion();
            if (iJavaVersion >= 7) {
                sSLParameters.setEndpointIdentificationAlgorithm(this.endPointIdentificationAlgorithm);
                Java7SslParametersUtils.setAlgorithmConstraints(sSLParameters, this.algorithmConstraints);
                if (iJavaVersion >= 8) {
                    List<String> list = this.sniHostNames;
                    if (list != null) {
                        Java8SslUtils.setSniHostNames(sSLParameters, list);
                    }
                    if (!isDestroyed()) {
                        Java8SslUtils.setUseCipherSuitesOrder(sSLParameters, (SSL.getOptions(this.ssl) & SSL.SSL_OP_CIPHER_SERVER_PREFERENCE) != 0);
                    }
                    Java8SslUtils.setSNIMatchers(sSLParameters, this.matchers);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return sSLParameters;
    }

    @Override // javax.net.ssl.SSLEngine
    public final SSLSession getSession() {
        return this.session;
    }

    @Override // javax.net.ssl.SSLEngine
    public final String[] getSupportedCipherSuites() {
        return (String[]) OpenSsl.AVAILABLE_CIPHER_SUITES.toArray(new String[0]);
    }

    @Override // javax.net.ssl.SSLEngine
    public final String[] getSupportedProtocols() {
        return (String[]) OpenSsl.SUPPORTED_PROTOCOLS_SET.toArray(new String[0]);
    }

    @Override // javax.net.ssl.SSLEngine
    public final boolean getUseClientMode() {
        return this.clientMode;
    }

    @Override // javax.net.ssl.SSLEngine
    public final boolean getWantClientAuth() {
        return this.clientAuth == ClientAuth.OPTIONAL;
    }

    public final void initHandshakeException(Throwable th) {
        Throwable th2 = this.pendingException;
        if (th2 == null) {
            this.pendingException = th;
        } else {
            ThrowableUtil.addSuppressed(th2, th);
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized boolean isInboundDone() {
        return this.isInboundDone;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0018  */
    @Override // javax.net.ssl.SSLEngine
    public final synchronized boolean isOutboundDone() {
        boolean z;
        if (this.outboundClosed) {
            long j = this.networkBIO;
            if (j == 0 || SSL.bioLengthNonApplication(j) == 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return z;
    }

    public synchronized boolean isSessionReused() {
        if (isDestroyed()) {
            return false;
        }
        return SSL.isSessionReused(this.ssl);
    }

    public final synchronized SecretKeySpec masterKey() {
        if (isDestroyed()) {
            return null;
        }
        return new SecretKeySpec(SSL.getMasterKey(this.ssl), "AES");
    }

    public final synchronized int maxEncryptedPacketLength() {
        return maxEncryptedPacketLength0();
    }

    public final int maxEncryptedPacketLength0() {
        return this.maxWrapOverhead + MAX_PLAINTEXT_LENGTH;
    }

    public final synchronized int maxWrapOverhead() {
        return this.maxWrapOverhead;
    }

    @Override // io.netty.util.ReferenceCounted
    public final int refCnt() {
        return this.refCnt.refCnt();
    }

    @Override // io.netty.util.ReferenceCounted
    public final boolean release() {
        return this.refCnt.release();
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public final ReferenceCounted retain() {
        this.refCnt.retain();
        return this;
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setEnableSessionCreation(boolean z) {
        if (z) {
            p71.a();
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setEnabledCipherSuites(String[] strArr) {
        ObjectUtil.checkNotNull(strArr, "cipherSuites");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        CipherSuiteConverter.convertToCipherStrings(Arrays.asList(strArr), sb, sb2, OpenSsl.isBoringSSL());
        String string = sb.toString();
        String string2 = sb2.toString();
        if (!OpenSsl.isTlsv13Supported() && !string2.isEmpty()) {
            xm5.a("TLSv1.3 is not supported by this java version.");
            return;
        }
        synchronized (this) {
            try {
                if (isDestroyed()) {
                    throw new IllegalStateException("failed to enable cipher suites: ".concat(string));
                }
                try {
                    SSL.setCipherSuites(this.ssl, string, false);
                    if (OpenSsl.isTlsv13Supported()) {
                        SSL.setCipherSuites(this.ssl, OpenSsl.checkTls13Ciphers(logger, string2), true);
                    }
                    HashSet hashSet = new HashSet(this.explicitlyEnabledProtocols.length);
                    Collections.addAll(hashSet, this.explicitlyEnabledProtocols);
                    if (string.isEmpty()) {
                        hashSet.remove(SslProtocols.TLS_v1);
                        hashSet.remove(SslProtocols.TLS_v1_1);
                        hashSet.remove(SslProtocols.TLS_v1_2);
                        hashSet.remove(SslProtocols.SSL_v3);
                        hashSet.remove(SslProtocols.SSL_v2);
                        hashSet.remove(SslProtocols.SSL_v2_HELLO);
                    }
                    if (string2.isEmpty()) {
                        hashSet.remove(SslProtocols.TLS_v1_3);
                    }
                    setEnabledProtocols0((String[]) hashSet.toArray(EmptyArrays.EMPTY_STRINGS), false);
                } catch (Exception e) {
                    throw new IllegalStateException("failed to enable cipher suites: ".concat(string), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setEnabledProtocols(String[] strArr) {
        setEnabledProtocols0(strArr, true);
    }

    public final boolean setKeyMaterial(OpenSslKeyMaterial openSslKeyMaterial) throws Exception {
        synchronized (this) {
            try {
                if (isDestroyed()) {
                    return false;
                }
                SSL.setKeyMaterial(this.ssl, openSslKeyMaterial.certificateChainAddress(), openSslKeyMaterial.privateKeyAddress());
                this.session.setLocalCertificate(openSslKeyMaterial.certificateChain());
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setNeedClientAuth(boolean z) {
        setClientAuth(z ? ClientAuth.REQUIRE : ClientAuth.NONE);
    }

    public void setOcspResponse(byte[] bArr) {
        if (!this.enableOcsp) {
            uk5.a("OCSP stapling is not enabled");
            return;
        }
        if (this.clientMode) {
            uk5.a("Not a server SSLEngine");
            return;
        }
        synchronized (this) {
            try {
                if (!isDestroyed()) {
                    SSL.setOcspResponse(this.ssl, bArr);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized void setSSLParameters(SSLParameters sSLParameters) {
        try {
            int iJavaVersion = PlatformDependent.javaVersion();
            if (iJavaVersion >= 7) {
                if (sSLParameters.getAlgorithmConstraints() != null) {
                    throw new IllegalArgumentException("AlgorithmConstraints are not supported.");
                }
                boolean zIsDestroyed = isDestroyed();
                if (iJavaVersion >= 8) {
                    if (!zIsDestroyed) {
                        if (this.clientMode) {
                            List<String> sniHostNames = Java8SslUtils.getSniHostNames(sSLParameters);
                            Iterator<String> it = sniHostNames.iterator();
                            while (it.hasNext()) {
                                SSL.setTlsExtHostName(this.ssl, it.next());
                            }
                            this.sniHostNames = sniHostNames;
                        }
                        boolean useCipherSuitesOrder = Java8SslUtils.getUseCipherSuitesOrder(sSLParameters);
                        long j = this.ssl;
                        if (useCipherSuitesOrder) {
                            SSL.setOptions(j, SSL.SSL_OP_CIPHER_SERVER_PREFERENCE);
                        } else {
                            SSL.clearOptions(j, SSL.SSL_OP_CIPHER_SERVER_PREFERENCE);
                        }
                    }
                    this.matchers = sSLParameters.getSNIMatchers();
                }
                String endpointIdentificationAlgorithm = sSLParameters.getEndpointIdentificationAlgorithm();
                if (!zIsDestroyed && this.clientMode && isEndPointVerificationEnabled(endpointIdentificationAlgorithm)) {
                    SSL.setVerify(this.ssl, 2, -1);
                }
                this.endPointIdentificationAlgorithm = endpointIdentificationAlgorithm;
                this.algorithmConstraints = sSLParameters.getAlgorithmConstraints();
            }
            super.setSSLParameters(sSLParameters);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void setSessionId(OpenSslSessionId openSslSessionId) {
        this.session.setSessionId(openSslSessionId);
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setUseClientMode(boolean z) {
        if (z == this.clientMode) {
            return;
        }
        p71.a();
    }

    public final synchronized void setVerify(int i, int i2) {
        if (!isDestroyed()) {
            SSL.setVerify(this.ssl, i, i2);
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final void setWantClientAuth(boolean z) {
        setClientAuth(z ? ClientAuth.OPTIONAL : ClientAuth.NONE);
    }

    public final synchronized void shutdown() {
        try {
            if (!this.destroyed) {
                this.destroyed = true;
                OpenSslEngineMap openSslEngineMap = this.engineMap;
                if (openSslEngineMap != null) {
                    openSslEngineMap.remove(this.ssl);
                }
                SSL.freeSSL(this.ssl);
                this.networkBIO = 0L;
                this.ssl = 0L;
                this.outboundClosed = true;
                this.isInboundDone = true;
            }
            SSL.clearError();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized int sslPending() {
        return sslPending0();
    }

    public final synchronized long sslPointer() {
        return this.ssl;
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public final ReferenceCounted touch() {
        this.refCnt.touch();
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:190:0x027c A[Catch: all -> 0x007f, TryCatch #5 {all -> 0x007f, blocks: (B:22:0x0069, B:24:0x006f, B:26:0x0075, B:29:0x007c, B:33:0x0084, B:32:0x0082, B:35:0x0086, B:37:0x008f, B:39:0x0093, B:40:0x0097, B:42:0x009f, B:43:0x00a3, B:45:0x00a5, B:47:0x00a9, B:48:0x00ab, B:50:0x00ad, B:52:0x00b1, B:53:0x00b3, B:55:0x00b5, B:59:0x00c3, B:60:0x00c9, B:62:0x00cb, B:64:0x00d2, B:66:0x00db, B:68:0x00df, B:69:0x00eb, B:71:0x00ed, B:72:0x0111, B:73:0x0112, B:75:0x0117, B:76:0x011e, B:188:0x0270, B:190:0x027c, B:192:0x0287, B:193:0x028a, B:195:0x0290, B:197:0x0295, B:198:0x0299, B:196:0x0293, B:133:0x01da, B:162:0x0229, B:134:0x01e0, B:161:0x0224, B:174:0x0247, B:183:0x0263, B:184:0x0269, B:210:0x02b2, B:211:0x02ba, B:218:0x02c7, B:219:0x02cf, B:221:0x02d1, B:222:0x02d9, B:79:0x0123, B:80:0x012a, B:84:0x0133, B:85:0x013a, B:89:0x0140, B:90:0x0147, B:92:0x0149, B:95:0x0153, B:98:0x015d, B:101:0x0163, B:111:0x0185, B:132:0x01d7, B:142:0x01f1, B:160:0x0221, B:173:0x0244, B:182:0x0260, B:201:0x029d, B:214:0x02be, B:215:0x02c1, B:209:0x02af, B:104:0x016f, B:105:0x0173, B:217:0x02c3), top: B:236:0x0069, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:192:0x0287 A[Catch: all -> 0x007f, TryCatch #5 {all -> 0x007f, blocks: (B:22:0x0069, B:24:0x006f, B:26:0x0075, B:29:0x007c, B:33:0x0084, B:32:0x0082, B:35:0x0086, B:37:0x008f, B:39:0x0093, B:40:0x0097, B:42:0x009f, B:43:0x00a3, B:45:0x00a5, B:47:0x00a9, B:48:0x00ab, B:50:0x00ad, B:52:0x00b1, B:53:0x00b3, B:55:0x00b5, B:59:0x00c3, B:60:0x00c9, B:62:0x00cb, B:64:0x00d2, B:66:0x00db, B:68:0x00df, B:69:0x00eb, B:71:0x00ed, B:72:0x0111, B:73:0x0112, B:75:0x0117, B:76:0x011e, B:188:0x0270, B:190:0x027c, B:192:0x0287, B:193:0x028a, B:195:0x0290, B:197:0x0295, B:198:0x0299, B:196:0x0293, B:133:0x01da, B:162:0x0229, B:134:0x01e0, B:161:0x0224, B:174:0x0247, B:183:0x0263, B:184:0x0269, B:210:0x02b2, B:211:0x02ba, B:218:0x02c7, B:219:0x02cf, B:221:0x02d1, B:222:0x02d9, B:79:0x0123, B:80:0x012a, B:84:0x0133, B:85:0x013a, B:89:0x0140, B:90:0x0147, B:92:0x0149, B:95:0x0153, B:98:0x015d, B:101:0x0163, B:111:0x0185, B:132:0x01d7, B:142:0x01f1, B:160:0x0221, B:173:0x0244, B:182:0x0260, B:201:0x029d, B:214:0x02be, B:215:0x02c1, B:209:0x02af, B:104:0x016f, B:105:0x0173, B:217:0x02c3), top: B:236:0x0069, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:195:0x0290 A[Catch: all -> 0x007f, TryCatch #5 {all -> 0x007f, blocks: (B:22:0x0069, B:24:0x006f, B:26:0x0075, B:29:0x007c, B:33:0x0084, B:32:0x0082, B:35:0x0086, B:37:0x008f, B:39:0x0093, B:40:0x0097, B:42:0x009f, B:43:0x00a3, B:45:0x00a5, B:47:0x00a9, B:48:0x00ab, B:50:0x00ad, B:52:0x00b1, B:53:0x00b3, B:55:0x00b5, B:59:0x00c3, B:60:0x00c9, B:62:0x00cb, B:64:0x00d2, B:66:0x00db, B:68:0x00df, B:69:0x00eb, B:71:0x00ed, B:72:0x0111, B:73:0x0112, B:75:0x0117, B:76:0x011e, B:188:0x0270, B:190:0x027c, B:192:0x0287, B:193:0x028a, B:195:0x0290, B:197:0x0295, B:198:0x0299, B:196:0x0293, B:133:0x01da, B:162:0x0229, B:134:0x01e0, B:161:0x0224, B:174:0x0247, B:183:0x0263, B:184:0x0269, B:210:0x02b2, B:211:0x02ba, B:218:0x02c7, B:219:0x02cf, B:221:0x02d1, B:222:0x02d9, B:79:0x0123, B:80:0x012a, B:84:0x0133, B:85:0x013a, B:89:0x0140, B:90:0x0147, B:92:0x0149, B:95:0x0153, B:98:0x015d, B:101:0x0163, B:111:0x0185, B:132:0x01d7, B:142:0x01f1, B:160:0x0221, B:173:0x0244, B:182:0x0260, B:201:0x029d, B:214:0x02be, B:215:0x02c1, B:209:0x02af, B:104:0x016f, B:105:0x0173, B:217:0x02c3), top: B:236:0x0069, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x0293 A[Catch: all -> 0x007f, TryCatch #5 {all -> 0x007f, blocks: (B:22:0x0069, B:24:0x006f, B:26:0x0075, B:29:0x007c, B:33:0x0084, B:32:0x0082, B:35:0x0086, B:37:0x008f, B:39:0x0093, B:40:0x0097, B:42:0x009f, B:43:0x00a3, B:45:0x00a5, B:47:0x00a9, B:48:0x00ab, B:50:0x00ad, B:52:0x00b1, B:53:0x00b3, B:55:0x00b5, B:59:0x00c3, B:60:0x00c9, B:62:0x00cb, B:64:0x00d2, B:66:0x00db, B:68:0x00df, B:69:0x00eb, B:71:0x00ed, B:72:0x0111, B:73:0x0112, B:75:0x0117, B:76:0x011e, B:188:0x0270, B:190:0x027c, B:192:0x0287, B:193:0x028a, B:195:0x0290, B:197:0x0295, B:198:0x0299, B:196:0x0293, B:133:0x01da, B:162:0x0229, B:134:0x01e0, B:161:0x0224, B:174:0x0247, B:183:0x0263, B:184:0x0269, B:210:0x02b2, B:211:0x02ba, B:218:0x02c7, B:219:0x02cf, B:221:0x02d1, B:222:0x02d9, B:79:0x0123, B:80:0x012a, B:84:0x0133, B:85:0x013a, B:89:0x0140, B:90:0x0147, B:92:0x0149, B:95:0x0153, B:98:0x015d, B:101:0x0163, B:111:0x0185, B:132:0x01d7, B:142:0x01f1, B:160:0x0221, B:173:0x0244, B:182:0x0260, B:201:0x029d, B:214:0x02be, B:215:0x02c1, B:209:0x02af, B:104:0x016f, B:105:0x0173, B:217:0x02c3), top: B:236:0x0069, inners: #4 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [io.netty.util.ReferenceCounted] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r26v0, types: [int] */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v10 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5, types: [io.netty.util.ReferenceCounted] */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r26v8, types: [io.netty.util.ReferenceCounted] */
    /* JADX WARN: Type inference failed for: r26v9, types: [io.netty.util.ReferenceCounted] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public final SSLEngineResult unwrap(ByteBuffer[] byteBufferArr, int i, int i2, ByteBuffer[] byteBufferArr2, int i3, int i4) throws SSLException {
        int i5;
        int i6;
        int i7;
        int iMin;
        int iMin2;
        SSLEngineResult$Status sSLEngineResult$Status;
        int shutdown;
        int i8;
        ?? WriteEncryptedData;
        ?? r26;
        SSLEngineResult sSLEngineResultNewResult;
        int i9 = i;
        ?? r4 = i3;
        ObjectUtil.checkNotNullWithIAE(byteBufferArr, "srcs");
        if (i9 >= byteBufferArr.length || (i5 = i9 + i2) > byteBufferArr.length) {
            h44.a("offset: ", i, ", length: ", i2, " (expected: offset <= offset + length <= srcs.length (", byteBufferArr.length, "))");
            return null;
        }
        ObjectUtil.checkNotNullWithIAE(byteBufferArr2, "dsts");
        if (r4 >= byteBufferArr2.length || (i6 = (r4 == true ? 1 : 0) + i4) > byteBufferArr2.length) {
            h44.a("offset: ", (int) i3, ", length: ", i4, " (expected: offset <= offset + length <= dsts.length (", byteBufferArr2.length, "))");
            return null;
        }
        long jRemaining = 0;
        for (int i10 = r4 == true ? 1 : 0; i10 < i6; i10++) {
            ByteBuffer byteBuffer = (ByteBuffer) ObjectUtil.checkNotNullArrayParam(byteBufferArr2[i10], i10, "dsts");
            if (byteBuffer.isReadOnly()) {
                throw new ReadOnlyBufferException();
            }
            jRemaining += (long) byteBuffer.remaining();
        }
        long jRemaining2 = 0;
        for (int i11 = i9; i11 < i5; i11++) {
            jRemaining2 += (long) ((ByteBuffer) ObjectUtil.checkNotNullArrayParam(byteBufferArr[i11], i11, "srcs")).remaining();
        }
        synchronized (this) {
            try {
                if (isInboundDone()) {
                    return (isOutboundDone() || isDestroyed()) ? CLOSED_NOT_HANDSHAKING : NEED_WRAP_CLOSED;
                }
                SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatusHandshake = SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING;
                ReferenceCountedOpenSslEngine$HandshakeState referenceCountedOpenSslEngine$HandshakeState = this.handshakeState;
                if (referenceCountedOpenSslEngine$HandshakeState != ReferenceCountedOpenSslEngine$HandshakeState.FINISHED) {
                    if (referenceCountedOpenSslEngine$HandshakeState != ReferenceCountedOpenSslEngine$HandshakeState.STARTED_EXPLICITLY) {
                        this.handshakeState = ReferenceCountedOpenSslEngine$HandshakeState.STARTED_IMPLICITLY;
                    }
                    sSLEngineResult$HandshakeStatusHandshake = handshake();
                    if (sSLEngineResult$HandshakeStatusHandshake == SSLEngineResult$HandshakeStatus.NEED_TASK) {
                        return newResult(sSLEngineResult$HandshakeStatusHandshake, 0, 0);
                    }
                    if (sSLEngineResult$HandshakeStatusHandshake == SSLEngineResult$HandshakeStatus.NEED_WRAP) {
                        return NEED_WRAP_OK;
                    }
                    if (this.isInboundDone) {
                        return NEED_WRAP_CLOSED;
                    }
                }
                int iSslPending0 = sslPending0();
                if (!this.jdkCompatibilityMode) {
                    long j = jRemaining;
                    if (jRemaining2 == 0 && iSslPending0 <= 0) {
                        return newResultMayFinishHandshake(SSLEngineResult$Status.BUFFER_UNDERFLOW, sSLEngineResult$HandshakeStatusHandshake, 0, 0);
                    }
                    if (j == 0) {
                        return newResultMayFinishHandshake(SSLEngineResult$Status.BUFFER_OVERFLOW, sSLEngineResult$HandshakeStatusHandshake, 0, 0);
                    }
                    i7 = 0;
                    iMin = (int) Math.min(2147483647L, jRemaining2);
                } else {
                    if (jRemaining2 < 5) {
                        return newResultMayFinishHandshake(SSLEngineResult$Status.BUFFER_UNDERFLOW, sSLEngineResult$HandshakeStatusHandshake, 0, 0);
                    }
                    int encryptedPacketLength = SslUtils.getEncryptedPacketLength(byteBufferArr, i);
                    if (encryptedPacketLength == -2) {
                        throw new NotSslRecordException("not an SSL/TLS record");
                    }
                    int i12 = encryptedPacketLength - 5;
                    if (i12 > jRemaining) {
                        if (i12 <= MAX_RECORD_SIZE) {
                            this.session.tryExpandApplicationBufferSize(i12);
                            return newResultMayFinishHandshake(SSLEngineResult$Status.BUFFER_OVERFLOW, sSLEngineResult$HandshakeStatusHandshake, 0, 0);
                        }
                        throw new SSLException("Illegal packet length: " + i12 + " > " + this.session.getApplicationBufferSize());
                    }
                    if (jRemaining2 < encryptedPacketLength) {
                        return newResultMayFinishHandshake(SSLEngineResult$Status.BUFFER_UNDERFLOW, sSLEngineResult$HandshakeStatusHandshake, 0, 0);
                    }
                    iMin = encryptedPacketLength;
                    i7 = 0;
                }
                int i13 = i7;
                while (true) {
                    try {
                        ByteBuffer byteBuffer2 = byteBufferArr[i9];
                        int iRemaining = byteBuffer2.remaining();
                        if (iRemaining != 0) {
                            iMin2 = Math.min(iMin, iRemaining);
                            try {
                                WriteEncryptedData = writeEncryptedData(byteBuffer2, iMin2);
                            } catch (SSLException e) {
                                SSLEngineResult sSLEngineResultHandleUnwrapException = handleUnwrapException(i7, i13, e);
                                SSL.bioClearByteBuffer(this.networkBIO);
                                rejectRemoteInitiatedRenegotiation();
                                return sSLEngineResultHandleUnwrapException;
                            }
                        } else if (iSslPending0 <= 0) {
                            i9++;
                            if (i9 >= i5) {
                                SSL.bioClearByteBuffer(this.networkBIO);
                                rejectRemoteInitiatedRenegotiation();
                                if (!this.receivedShutdown) {
                                    shutdown = SSL.getShutdown(this.ssl);
                                    i8 = SSL.SSL_RECEIVED_SHUTDOWN;
                                    if ((shutdown & i8) == i8) {
                                        closeAll();
                                    }
                                }
                                if (isInboundDone()) {
                                    sSLEngineResult$Status = SSLEngineResult$Status.CLOSED;
                                } else {
                                    sSLEngineResult$Status = SSLEngineResult$Status.OK;
                                }
                                return newResultMayFinishHandshake(sSLEngineResult$Status, sSLEngineResult$HandshakeStatusHandshake, i7, i13);
                            }
                        } else {
                            iMin2 = SSL.bioLengthByteBuffer(this.networkBIO);
                            WriteEncryptedData = 0;
                        }
                        while (true) {
                            try {
                                ByteBuffer byteBuffer3 = byteBufferArr2[r4];
                                if (byteBuffer3.hasRemaining()) {
                                    int i14 = i9;
                                    try {
                                        int plaintextData = readPlaintextData(byteBuffer3);
                                        int i15 = iMin2;
                                        i3 = WriteEncryptedData;
                                        try {
                                            int iBioLengthByteBuffer = i15 - SSL.bioLengthByteBuffer(this.networkBIO);
                                            i7 += iBioLengthByteBuffer;
                                            iMin -= iBioLengthByteBuffer;
                                            int i16 = i15 - iBioLengthByteBuffer;
                                            byteBuffer2.position(byteBuffer2.position() + iBioLengthByteBuffer);
                                            if (plaintextData > 0) {
                                                i13 += plaintextData;
                                                if (byteBuffer3.hasRemaining()) {
                                                    if (iMin != 0) {
                                                        r4 = r4;
                                                        if (this.jdkCompatibilityMode) {
                                                        }
                                                    }
                                                    if (i3 != 0) {
                                                        i3.release();
                                                    }
                                                } else {
                                                    iSslPending0 = sslPending0();
                                                    int i17 = r4 + 1;
                                                    r4 = i17;
                                                    if (i17 >= i6) {
                                                        sSLEngineResultNewResult = iSslPending0 > 0 ? newResult(SSLEngineResult$Status.BUFFER_OVERFLOW, sSLEngineResult$HandshakeStatusHandshake, i7, i13) : newResultMayFinishHandshake(isInboundDone() ? SSLEngineResult$Status.CLOSED : SSLEngineResult$Status.OK, sSLEngineResult$HandshakeStatusHandshake, i7, i13);
                                                        if (i3 != 0) {
                                                            i3.release();
                                                        }
                                                        SSL.bioClearByteBuffer(this.networkBIO);
                                                        rejectRemoteInitiatedRenegotiation();
                                                        return sSLEngineResultNewResult;
                                                    }
                                                }
                                                i9 = i14;
                                                iMin2 = i16;
                                                WriteEncryptedData = i3;
                                            } else {
                                                int error = SSL.getError(this.ssl, plaintextData);
                                                if (error != SSL.SSL_ERROR_WANT_READ && error != SSL.SSL_ERROR_WANT_WRITE) {
                                                    if (error == SSL.SSL_ERROR_ZERO_RETURN) {
                                                        if (!this.receivedShutdown) {
                                                            closeAll();
                                                        }
                                                        sSLEngineResultNewResult = newResultMayFinishHandshake(isInboundDone() ? SSLEngineResult$Status.CLOSED : SSLEngineResult$Status.OK, sSLEngineResult$HandshakeStatusHandshake, i7, i13);
                                                        if (i3 != 0) {
                                                            i3.release();
                                                        }
                                                        SSL.bioClearByteBuffer(this.networkBIO);
                                                    } else if (error == SSL.SSL_ERROR_WANT_X509_LOOKUP || error == SSL.SSL_ERROR_WANT_CERTIFICATE_VERIFY || error == SSL.SSL_ERROR_WANT_PRIVATE_KEY_OPERATION) {
                                                        sSLEngineResultNewResult = newResult(isInboundDone() ? SSLEngineResult$Status.CLOSED : SSLEngineResult$Status.OK, SSLEngineResult$HandshakeStatus.NEED_TASK, i7, i13);
                                                        if (i3 != 0) {
                                                            i3.release();
                                                        }
                                                        SSL.bioClearByteBuffer(this.networkBIO);
                                                    } else {
                                                        sSLEngineResultNewResult = sslReadErrorResult(error, SSL.getLastErrorNumber(), i7, i13);
                                                        if (i3 != 0) {
                                                            i3.release();
                                                        }
                                                        SSL.bioClearByteBuffer(this.networkBIO);
                                                    }
                                                    rejectRemoteInitiatedRenegotiation();
                                                    return sSLEngineResultNewResult;
                                                }
                                                i9 = i14 + 1;
                                                if (i9 >= i5) {
                                                    if (i3 != 0) {
                                                        i3.release();
                                                    }
                                                } else if (i3 != 0) {
                                                    i3.release();
                                                }
                                            }
                                            SSL.bioClearByteBuffer(this.networkBIO);
                                            rejectRemoteInitiatedRenegotiation();
                                            if (!this.receivedShutdown) {
                                                shutdown = SSL.getShutdown(this.ssl);
                                                i8 = SSL.SSL_RECEIVED_SHUTDOWN;
                                                if ((shutdown & i8) == i8) {
                                                    closeAll();
                                                }
                                            }
                                            if (isInboundDone()) {
                                                sSLEngineResult$Status = SSLEngineResult$Status.CLOSED;
                                            } else {
                                                sSLEngineResult$Status = SSLEngineResult$Status.OK;
                                            }
                                            return newResultMayFinishHandshake(sSLEngineResult$Status, sSLEngineResult$HandshakeStatusHandshake, i7, i13);
                                        } catch (Throwable th) {
                                            th = th;
                                            r26 = i3;
                                        }
                                    } catch (SSLException e2) {
                                        ?? r27 = WriteEncryptedData;
                                        SSLEngineResult sSLEngineResultHandleUnwrapException2 = handleUnwrapException(i7, i13, e2);
                                        if (r27 != 0) {
                                            r27.release();
                                        }
                                        SSL.bioClearByteBuffer(this.networkBIO);
                                        rejectRemoteInitiatedRenegotiation();
                                        return sSLEngineResultHandleUnwrapException2;
                                    }
                                } else {
                                    r4++;
                                    if (r4 >= i6) {
                                        if (WriteEncryptedData != 0) {
                                            WriteEncryptedData.release();
                                        }
                                        SSL.bioClearByteBuffer(this.networkBIO);
                                        rejectRemoteInitiatedRenegotiation();
                                        if (!this.receivedShutdown) {
                                            shutdown = SSL.getShutdown(this.ssl);
                                            i8 = SSL.SSL_RECEIVED_SHUTDOWN;
                                            if ((shutdown & i8) == i8) {
                                                closeAll();
                                            }
                                        }
                                        if (isInboundDone()) {
                                            sSLEngineResult$Status = SSLEngineResult$Status.CLOSED;
                                        } else {
                                            sSLEngineResult$Status = SSLEngineResult$Status.OK;
                                        }
                                        return newResultMayFinishHandshake(sSLEngineResult$Status, sSLEngineResult$HandshakeStatusHandshake, i7, i13);
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                r26 = WriteEncryptedData;
                            }
                            if (r26 != 0) {
                                r26.release();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        SSL.bioClearByteBuffer(this.networkBIO);
                        rejectRemoteInitiatedRenegotiation();
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:281:0x04bb A[Catch: all -> 0x0030, TryCatch #1 {all -> 0x0030, blocks: (B:9:0x001a, B:11:0x0020, B:13:0x0026, B:16:0x002d, B:20:0x0036, B:19:0x0034, B:35:0x0092, B:37:0x0099, B:39:0x00ae, B:38:0x00a1, B:73:0x0135, B:47:0x00c3, B:49:0x00ca, B:61:0x00fa, B:63:0x010b, B:50:0x00cf, B:51:0x00da, B:58:0x00ef, B:60:0x00f6, B:62:0x00ff, B:68:0x011a, B:70:0x0121, B:71:0x0125, B:72:0x012a, B:279:0x04b4, B:281:0x04bb, B:283:0x04d2, B:282:0x04ca, B:87:0x0162, B:89:0x0169, B:90:0x016d, B:91:0x0173, B:96:0x018d, B:98:0x0194, B:99:0x0199, B:104:0x01b9, B:106:0x01c0, B:107:0x01c5, B:116:0x01ef, B:118:0x01f6, B:119:0x01fc, B:127:0x0218, B:129:0x021f, B:130:0x0225, B:136:0x0240, B:138:0x0247, B:139:0x024d, B:161:0x02ab, B:163:0x02b2, B:164:0x02b8, B:169:0x02d1, B:171:0x02d8, B:172:0x02de, B:204:0x0360, B:206:0x0367, B:207:0x036d, B:222:0x03b3, B:224:0x03ba, B:225:0x03c0, B:228:0x03d3, B:230:0x03da, B:231:0x03e0, B:236:0x03f7, B:238:0x03fe, B:239:0x0404, B:245:0x041d, B:247:0x0424, B:248:0x042a, B:251:0x043d, B:253:0x0444, B:254:0x044a, B:266:0x0471, B:268:0x0478, B:269:0x047e, B:186:0x031f, B:188:0x0326, B:189:0x032c, B:272:0x048f, B:274:0x0496, B:275:0x049c), top: B:291:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:282:0x04ca A[Catch: all -> 0x0030, TryCatch #1 {all -> 0x0030, blocks: (B:9:0x001a, B:11:0x0020, B:13:0x0026, B:16:0x002d, B:20:0x0036, B:19:0x0034, B:35:0x0092, B:37:0x0099, B:39:0x00ae, B:38:0x00a1, B:73:0x0135, B:47:0x00c3, B:49:0x00ca, B:61:0x00fa, B:63:0x010b, B:50:0x00cf, B:51:0x00da, B:58:0x00ef, B:60:0x00f6, B:62:0x00ff, B:68:0x011a, B:70:0x0121, B:71:0x0125, B:72:0x012a, B:279:0x04b4, B:281:0x04bb, B:283:0x04d2, B:282:0x04ca, B:87:0x0162, B:89:0x0169, B:90:0x016d, B:91:0x0173, B:96:0x018d, B:98:0x0194, B:99:0x0199, B:104:0x01b9, B:106:0x01c0, B:107:0x01c5, B:116:0x01ef, B:118:0x01f6, B:119:0x01fc, B:127:0x0218, B:129:0x021f, B:130:0x0225, B:136:0x0240, B:138:0x0247, B:139:0x024d, B:161:0x02ab, B:163:0x02b2, B:164:0x02b8, B:169:0x02d1, B:171:0x02d8, B:172:0x02de, B:204:0x0360, B:206:0x0367, B:207:0x036d, B:222:0x03b3, B:224:0x03ba, B:225:0x03c0, B:228:0x03d3, B:230:0x03da, B:231:0x03e0, B:236:0x03f7, B:238:0x03fe, B:239:0x0404, B:245:0x041d, B:247:0x0424, B:248:0x042a, B:251:0x043d, B:253:0x0444, B:254:0x044a, B:266:0x0471, B:268:0x0478, B:269:0x047e, B:186:0x031f, B:188:0x0326, B:189:0x032c, B:272:0x048f, B:274:0x0496, B:275:0x049c), top: B:291:0x001a }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4, types: [int] */
    /* JADX WARN: Type inference failed for: r14v7 */
    @Override // javax.net.ssl.SSLEngine
    public final SSLEngineResult wrap(ByteBuffer[] byteBufferArr, int i, int i2, ByteBuffer byteBuffer) throws SSLException {
        int i3;
        Throwable th;
        ByteBuf byteBufDirectBuffer;
        SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatusHandshake;
        int iBioFlushByteBuffer;
        SSLEngineResult sSLEngineResultNewResultMayFinishHandshake;
        int iPosition;
        int iWritePlaintextData;
        int iBioLengthByteBuffer;
        int iPosition2;
        int iBioLengthByteBuffer2;
        SSLEngineResult sSLEngineResultNewResult;
        int iPosition3;
        ObjectUtil.checkNotNullWithIAE(byteBufferArr, "srcs");
        ObjectUtil.checkNotNullWithIAE(byteBuffer, "dst");
        ByteBuf byteBuf = null;
        if (i >= byteBufferArr.length || (i3 = i + i2) > byteBufferArr.length) {
            h44.a("offset: ", i, ", length: ", i2, " (expected: offset <= offset + length <= srcs.length (", byteBufferArr.length, "))");
            return null;
        }
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        synchronized (this) {
            try {
                if (isOutboundDone()) {
                    return (isInboundDone() || isDestroyed()) ? CLOSED_NOT_HANDSHAKING : NEED_UNWRAP_CLOSED;
                }
                ?? r14 = 0;
                int i4 = 0;
                ByteBuffer[] byteBufferArr2 = null;
                try {
                    if (byteBuffer.isDirect()) {
                        SSL.bioSetByteBuffer(this.networkBIO, bufferAddress(byteBuffer) + ((long) byteBuffer.position()), byteBuffer.remaining(), true);
                        byteBufDirectBuffer = null;
                    } else {
                        byteBufDirectBuffer = this.alloc.directBuffer(byteBuffer.remaining());
                        try {
                            SSL.bioSetByteBuffer(this.networkBIO, OpenSsl.memoryAddress(byteBufDirectBuffer), byteBufDirectBuffer.writableBytes(), true);
                        } catch (Throwable th2) {
                            th = th2;
                            byteBuf = byteBufDirectBuffer;
                            r14 = byteBufferArr2;
                            SSL.bioClearByteBuffer(this.networkBIO);
                            if (byteBuf == null) {
                                byteBuffer.position(byteBuffer.position() + r14);
                                throw th;
                            }
                            byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), (int) r14));
                            byteBuf.release();
                            throw th;
                        }
                    }
                    int iBioLengthByteBuffer3 = SSL.bioLengthByteBuffer(this.networkBIO);
                    try {
                        try {
                            if (this.outboundClosed) {
                                if (!isBytesAvailableEnoughForWrap(byteBuffer.remaining(), 2, 1)) {
                                    sSLEngineResultNewResultMayFinishHandshake = new SSLEngineResult(SSLEngineResult$Status.BUFFER_OVERFLOW, getHandshakeStatus(), 0, 0);
                                    SSL.bioClearByteBuffer(this.networkBIO);
                                    if (byteBufDirectBuffer == null) {
                                        byteBuffer.position(byteBuffer.position());
                                    } else {
                                        byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), 0));
                                    }
                                    return sSLEngineResultNewResultMayFinishHandshake;
                                }
                                iBioLengthByteBuffer2 = SSL.bioFlushByteBuffer(this.networkBIO);
                                if (iBioLengthByteBuffer2 <= 0) {
                                    sSLEngineResultNewResult = newResultMayFinishHandshake(SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING, 0, 0);
                                    SSL.bioClearByteBuffer(this.networkBIO);
                                    if (byteBufDirectBuffer == null) {
                                        iPosition3 = byteBuffer.position();
                                        byteBuffer.position(iPosition3 + iBioLengthByteBuffer2);
                                    } else {
                                        byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioLengthByteBuffer2));
                                        byteBufDirectBuffer.release();
                                    }
                                } else if (doSSLShutdown()) {
                                    iBioLengthByteBuffer = iBioLengthByteBuffer3 - SSL.bioLengthByteBuffer(this.networkBIO);
                                    sSLEngineResultNewResultMayFinishHandshake = newResultMayFinishHandshake(SSLEngineResult$HandshakeStatus.NEED_WRAP, 0, iBioLengthByteBuffer);
                                    SSL.bioClearByteBuffer(this.networkBIO);
                                    if (byteBufDirectBuffer == null) {
                                        iPosition2 = byteBuffer.position();
                                        byteBuffer.position(iPosition2 + iBioLengthByteBuffer);
                                        return sSLEngineResultNewResultMayFinishHandshake;
                                    }
                                    byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioLengthByteBuffer));
                                } else {
                                    sSLEngineResultNewResult = newResultMayFinishHandshake(SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING, 0, iBioLengthByteBuffer2);
                                    SSL.bioClearByteBuffer(this.networkBIO);
                                    if (byteBufDirectBuffer == null) {
                                        iPosition3 = byteBuffer.position();
                                        byteBuffer.position(iPosition3 + iBioLengthByteBuffer2);
                                    } else {
                                        byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioLengthByteBuffer2));
                                        byteBufDirectBuffer.release();
                                    }
                                }
                                return sSLEngineResultNewResult;
                                byteBufDirectBuffer.release();
                                return sSLEngineResultNewResultMayFinishHandshake;
                            }
                            SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatus = SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING;
                            ReferenceCountedOpenSslEngine$HandshakeState referenceCountedOpenSslEngine$HandshakeState = this.handshakeState;
                            if (referenceCountedOpenSslEngine$HandshakeState != ReferenceCountedOpenSslEngine$HandshakeState.FINISHED) {
                                if (referenceCountedOpenSslEngine$HandshakeState != ReferenceCountedOpenSslEngine$HandshakeState.STARTED_EXPLICITLY) {
                                    this.handshakeState = ReferenceCountedOpenSslEngine$HandshakeState.STARTED_IMPLICITLY;
                                }
                                iBioFlushByteBuffer = SSL.bioFlushByteBuffer(this.networkBIO);
                                try {
                                    if (this.pendingException == null) {
                                        sSLEngineResult$HandshakeStatusHandshake = handshake();
                                        iBioFlushByteBuffer = iBioLengthByteBuffer3 - SSL.bioLengthByteBuffer(this.networkBIO);
                                        if (sSLEngineResult$HandshakeStatusHandshake == SSLEngineResult$HandshakeStatus.NEED_TASK) {
                                            sSLEngineResultNewResultMayFinishHandshake = newResult(sSLEngineResult$HandshakeStatusHandshake, 0, iBioFlushByteBuffer);
                                            SSL.bioClearByteBuffer(this.networkBIO);
                                            if (byteBufDirectBuffer == null) {
                                                iPosition = byteBuffer.position();
                                                byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                            } else {
                                                byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioFlushByteBuffer));
                                                byteBufDirectBuffer.release();
                                            }
                                        } else if (iBioFlushByteBuffer > 0) {
                                            SSLEngineResult$HandshakeStatus handshakeStatus = SSLEngineResult$HandshakeStatus.FINISHED;
                                            if (sSLEngineResult$HandshakeStatusHandshake != handshakeStatus) {
                                                handshakeStatus = iBioFlushByteBuffer == iBioLengthByteBuffer3 ? SSLEngineResult$HandshakeStatus.NEED_WRAP : getHandshakeStatus(SSL.bioLengthNonApplication(this.networkBIO));
                                            }
                                            sSLEngineResultNewResultMayFinishHandshake = newResult(mayFinishHandshake(handshakeStatus), 0, iBioFlushByteBuffer);
                                            SSL.bioClearByteBuffer(this.networkBIO);
                                            if (byteBufDirectBuffer == null) {
                                                iPosition = byteBuffer.position();
                                                byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                            } else {
                                                byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioFlushByteBuffer));
                                                byteBufDirectBuffer.release();
                                            }
                                        } else {
                                            if (sSLEngineResult$HandshakeStatusHandshake != SSLEngineResult$HandshakeStatus.NEED_UNWRAP) {
                                                if (this.outboundClosed) {
                                                    iBioLengthByteBuffer2 = SSL.bioFlushByteBuffer(this.networkBIO);
                                                    sSLEngineResultNewResult = newResultMayFinishHandshake(sSLEngineResult$HandshakeStatusHandshake, 0, iBioLengthByteBuffer2);
                                                    SSL.bioClearByteBuffer(this.networkBIO);
                                                    if (byteBufDirectBuffer == null) {
                                                        iPosition3 = byteBuffer.position();
                                                        byteBuffer.position(iPosition3 + iBioLengthByteBuffer2);
                                                    } else {
                                                        byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioLengthByteBuffer2));
                                                        byteBufDirectBuffer.release();
                                                    }
                                                }
                                                return sSLEngineResultNewResult;
                                            }
                                            sSLEngineResultNewResultMayFinishHandshake = isOutboundDone() ? NEED_UNWRAP_CLOSED : NEED_UNWRAP_OK;
                                            SSL.bioClearByteBuffer(this.networkBIO);
                                            if (byteBufDirectBuffer == null) {
                                                iPosition = byteBuffer.position();
                                                byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                            } else {
                                                byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioFlushByteBuffer));
                                                byteBufDirectBuffer.release();
                                            }
                                        }
                                    } else if (iBioFlushByteBuffer > 0) {
                                        sSLEngineResultNewResultMayFinishHandshake = newResult(SSLEngineResult$HandshakeStatus.NEED_WRAP, 0, iBioFlushByteBuffer);
                                        SSL.bioClearByteBuffer(this.networkBIO);
                                        if (byteBufDirectBuffer == null) {
                                            iPosition = byteBuffer.position();
                                            byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                        } else {
                                            byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioFlushByteBuffer));
                                            byteBufDirectBuffer.release();
                                        }
                                    } else {
                                        sSLEngineResultNewResultMayFinishHandshake = newResult(handshakeException(), 0, 0);
                                        SSL.bioClearByteBuffer(this.networkBIO);
                                        if (byteBufDirectBuffer == null) {
                                            iPosition = byteBuffer.position();
                                            byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                        } else {
                                            byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioFlushByteBuffer));
                                            byteBufDirectBuffer.release();
                                        }
                                    }
                                    return sSLEngineResultNewResultMayFinishHandshake;
                                } catch (Throwable th3) {
                                    th = th3;
                                    byteBuf = byteBufDirectBuffer;
                                    r14 = iBioFlushByteBuffer;
                                    SSL.bioClearByteBuffer(this.networkBIO);
                                    if (byteBuf == null) {
                                        byteBuffer.position(byteBuffer.position() + r14);
                                        throw th;
                                    }
                                    byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), (int) r14));
                                    byteBuf.release();
                                    throw th;
                                }
                            }
                            sSLEngineResult$HandshakeStatusHandshake = sSLEngineResult$HandshakeStatus;
                            iBioFlushByteBuffer = 0;
                            if (this.jdkCompatibilityMode) {
                                int iRemaining = 0;
                                for (int i5 = i; i5 < i3; i5++) {
                                    ByteBuffer byteBuffer2 = byteBufferArr[i5];
                                    if (byteBuffer2 == null) {
                                        throw new IllegalArgumentException("srcs[" + i5 + "] is null");
                                    }
                                    int i6 = MAX_PLAINTEXT_LENGTH;
                                    if (iRemaining != i6 && ((iRemaining = iRemaining + byteBuffer2.remaining()) > i6 || iRemaining < 0)) {
                                        iRemaining = i6;
                                    }
                                }
                                if (!isBytesAvailableEnoughForWrap(byteBuffer.remaining(), iRemaining, 1)) {
                                    sSLEngineResultNewResultMayFinishHandshake = new SSLEngineResult(SSLEngineResult$Status.BUFFER_OVERFLOW, getHandshakeStatus(), 0, 0);
                                    SSL.bioClearByteBuffer(this.networkBIO);
                                    if (byteBufDirectBuffer == null) {
                                        iPosition = byteBuffer.position();
                                        byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                    } else {
                                        byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioFlushByteBuffer));
                                        byteBufDirectBuffer.release();
                                    }
                                }
                                return sSLEngineResultNewResultMayFinishHandshake;
                            }
                            iBioFlushByteBuffer = SSL.bioFlushByteBuffer(this.networkBIO);
                            if (iBioFlushByteBuffer > 0) {
                                sSLEngineResultNewResultMayFinishHandshake = newResultMayFinishHandshake(sSLEngineResult$HandshakeStatusHandshake, 0, iBioFlushByteBuffer);
                                SSL.bioClearByteBuffer(this.networkBIO);
                                if (byteBufDirectBuffer == null) {
                                    iPosition = byteBuffer.position();
                                    byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                } else {
                                    byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioFlushByteBuffer));
                                    byteBufDirectBuffer.release();
                                }
                            } else {
                                Throwable th4 = this.pendingException;
                                if (th4 != null) {
                                    this.pendingException = null;
                                    shutdown();
                                    throw new SSLException(th4);
                                }
                                while (true) {
                                    if (i >= i3) {
                                        sSLEngineResultNewResultMayFinishHandshake = newResultMayFinishHandshake(sSLEngineResult$HandshakeStatusHandshake, i4, iBioFlushByteBuffer);
                                        SSL.bioClearByteBuffer(this.networkBIO);
                                        if (byteBufDirectBuffer == null) {
                                            iPosition = byteBuffer.position();
                                            byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                        } else {
                                            byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioFlushByteBuffer));
                                            byteBufDirectBuffer.release();
                                        }
                                    } else {
                                        ByteBuffer byteBuffer3 = byteBufferArr[i];
                                        int iRemaining2 = byteBuffer3.remaining();
                                        if (iRemaining2 != 0) {
                                            if (this.jdkCompatibilityMode) {
                                                iWritePlaintextData = writePlaintextData(byteBuffer3, Math.min(iRemaining2, MAX_PLAINTEXT_LENGTH - i4));
                                            } else {
                                                int iRemaining3 = (byteBuffer.remaining() - iBioFlushByteBuffer) - this.maxWrapOverhead;
                                                if (iRemaining3 <= 0) {
                                                    sSLEngineResultNewResultMayFinishHandshake = new SSLEngineResult(SSLEngineResult$Status.BUFFER_OVERFLOW, getHandshakeStatus(), i4, iBioFlushByteBuffer);
                                                    SSL.bioClearByteBuffer(this.networkBIO);
                                                    if (byteBufDirectBuffer == null) {
                                                        iPosition = byteBuffer.position();
                                                        byteBuffer.position(iPosition + iBioFlushByteBuffer);
                                                    } else {
                                                        byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioFlushByteBuffer));
                                                    }
                                                } else {
                                                    iWritePlaintextData = writePlaintextData(byteBuffer3, Math.min(iRemaining2, iRemaining3));
                                                }
                                                byteBufDirectBuffer.release();
                                            }
                                            int iBioLengthByteBuffer4 = SSL.bioLengthByteBuffer(this.networkBIO);
                                            iBioLengthByteBuffer = (iBioLengthByteBuffer3 - iBioLengthByteBuffer4) + iBioFlushByteBuffer;
                                            if (iWritePlaintextData > 0) {
                                                i4 += iWritePlaintextData;
                                                if (!this.jdkCompatibilityMode && iBioLengthByteBuffer != byteBuffer.remaining()) {
                                                    iBioFlushByteBuffer = iBioLengthByteBuffer;
                                                    iBioLengthByteBuffer3 = iBioLengthByteBuffer4;
                                                }
                                                sSLEngineResultNewResultMayFinishHandshake = newResultMayFinishHandshake(sSLEngineResult$HandshakeStatusHandshake, i4, iBioLengthByteBuffer);
                                                SSL.bioClearByteBuffer(this.networkBIO);
                                                if (byteBufDirectBuffer == null) {
                                                    iPosition2 = byteBuffer.position();
                                                    byteBuffer.position(iPosition2 + iBioLengthByteBuffer);
                                                } else {
                                                    byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioLengthByteBuffer));
                                                    byteBufDirectBuffer.release();
                                                }
                                            } else {
                                                int error = SSL.getError(this.ssl, iWritePlaintextData);
                                                if (error == SSL.SSL_ERROR_ZERO_RETURN) {
                                                    if (!this.receivedShutdown) {
                                                        closeAll();
                                                        iBioLengthByteBuffer2 = iBioLengthByteBuffer + (iBioLengthByteBuffer4 - SSL.bioLengthByteBuffer(this.networkBIO));
                                                        SSLEngineResult$HandshakeStatus handshakeStatus2 = SSLEngineResult$HandshakeStatus.FINISHED;
                                                        if (sSLEngineResult$HandshakeStatusHandshake != handshakeStatus2) {
                                                            handshakeStatus2 = iBioLengthByteBuffer2 == byteBuffer.remaining() ? SSLEngineResult$HandshakeStatus.NEED_WRAP : getHandshakeStatus(SSL.bioLengthNonApplication(this.networkBIO));
                                                        }
                                                        sSLEngineResultNewResult = newResult(mayFinishHandshake(handshakeStatus2), i4, iBioLengthByteBuffer2);
                                                        SSL.bioClearByteBuffer(this.networkBIO);
                                                        if (byteBufDirectBuffer == null) {
                                                            iPosition3 = byteBuffer.position();
                                                            byteBuffer.position(iPosition3 + iBioLengthByteBuffer2);
                                                            return sSLEngineResultNewResult;
                                                        }
                                                        byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioLengthByteBuffer2));
                                                        byteBufDirectBuffer.release();
                                                        return sSLEngineResultNewResult;
                                                    }
                                                    sSLEngineResultNewResultMayFinishHandshake = newResult(SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING, i4, iBioLengthByteBuffer);
                                                    SSL.bioClearByteBuffer(this.networkBIO);
                                                    if (byteBufDirectBuffer == null) {
                                                        iPosition2 = byteBuffer.position();
                                                        byteBuffer.position(iPosition2 + iBioLengthByteBuffer);
                                                    } else {
                                                        byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioLengthByteBuffer));
                                                        byteBufDirectBuffer.release();
                                                    }
                                                } else if (error == SSL.SSL_ERROR_WANT_READ) {
                                                    sSLEngineResultNewResultMayFinishHandshake = newResult(SSLEngineResult$HandshakeStatus.NEED_UNWRAP, i4, iBioLengthByteBuffer);
                                                    SSL.bioClearByteBuffer(this.networkBIO);
                                                    if (byteBufDirectBuffer == null) {
                                                        iPosition2 = byteBuffer.position();
                                                        byteBuffer.position(iPosition2 + iBioLengthByteBuffer);
                                                    } else {
                                                        byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioLengthByteBuffer));
                                                        byteBufDirectBuffer.release();
                                                    }
                                                } else if (error != SSL.SSL_ERROR_WANT_WRITE) {
                                                    if (error != SSL.SSL_ERROR_WANT_X509_LOOKUP && error != SSL.SSL_ERROR_WANT_CERTIFICATE_VERIFY && error != SSL.SSL_ERROR_WANT_PRIVATE_KEY_OPERATION) {
                                                        throw shutdownWithError("SSL_write", error);
                                                    }
                                                    sSLEngineResultNewResultMayFinishHandshake = newResult(SSLEngineResult$HandshakeStatus.NEED_TASK, i4, iBioLengthByteBuffer);
                                                    SSL.bioClearByteBuffer(this.networkBIO);
                                                    if (byteBufDirectBuffer == null) {
                                                        iPosition2 = byteBuffer.position();
                                                        byteBuffer.position(iPosition2 + iBioLengthByteBuffer);
                                                    } else {
                                                        byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioLengthByteBuffer));
                                                        byteBufDirectBuffer.release();
                                                    }
                                                } else if (iBioLengthByteBuffer > 0) {
                                                    sSLEngineResultNewResultMayFinishHandshake = newResult(SSLEngineResult$HandshakeStatus.NEED_WRAP, i4, iBioLengthByteBuffer);
                                                    SSL.bioClearByteBuffer(this.networkBIO);
                                                    if (byteBufDirectBuffer == null) {
                                                        iPosition2 = byteBuffer.position();
                                                        byteBuffer.position(iPosition2 + iBioLengthByteBuffer);
                                                    } else {
                                                        byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioLengthByteBuffer));
                                                        byteBufDirectBuffer.release();
                                                    }
                                                } else {
                                                    sSLEngineResultNewResultMayFinishHandshake = newResult(SSLEngineResult$Status.BUFFER_OVERFLOW, sSLEngineResult$HandshakeStatusHandshake, i4, iBioLengthByteBuffer);
                                                    SSL.bioClearByteBuffer(this.networkBIO);
                                                    if (byteBufDirectBuffer == null) {
                                                        iPosition2 = byteBuffer.position();
                                                        byteBuffer.position(iPosition2 + iBioLengthByteBuffer);
                                                    } else {
                                                        byteBuffer.put(byteBufDirectBuffer.internalNioBuffer(byteBufDirectBuffer.readerIndex(), iBioLengthByteBuffer));
                                                        byteBufDirectBuffer.release();
                                                    }
                                                }
                                            }
                                        }
                                        i++;
                                    }
                                }
                            }
                            return sSLEngineResultNewResultMayFinishHandshake;
                        } catch (Throwable th5) {
                            th = th5;
                            byteBuf = byteBufDirectBuffer;
                            r14 = iBioLengthByteBuffer3;
                        }
                    } catch (Throwable th6) {
                        byteBufferArr2 = byteBufferArr;
                        th = th6;
                        byteBuf = byteBufDirectBuffer;
                        r14 = byteBufferArr2;
                        SSL.bioClearByteBuffer(this.networkBIO);
                        if (byteBuf == null) {
                            byteBuffer.position(byteBuffer.position() + r14);
                            throw th;
                        }
                        byteBuffer.put(byteBuf.internalNioBuffer(byteBuf.readerIndex(), (int) r14));
                        byteBuf.release();
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            } catch (Throwable th8) {
                throw th8;
            }
        }
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public final ReferenceCounted retain(int i) {
        this.refCnt.retain(i);
        return this;
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public final ReferenceCounted touch(Object obj) {
        this.refCnt.touch(obj);
        return this;
    }

    @Override // io.netty.util.ReferenceCounted
    public final boolean release(int i) {
        return this.refCnt.release(i);
    }

    private SSLEngineResult newResultMayFinishHandshake(SSLEngineResult$Status sSLEngineResult$Status, SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatus, int i, int i2) throws SSLException {
        return newResult(sSLEngineResult$Status, mayFinishHandshake(sSLEngineResult$HandshakeStatus, i, i2), i, i2);
    }

    private static boolean isEmpty(byte[] bArr) {
        return bArr == null || bArr.length == 0;
    }

    private SSLEngineResult$HandshakeStatus mayFinishHandshake(SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatus, int i, int i2) throws SSLException {
        if ((sSLEngineResult$HandshakeStatus == SSLEngineResult$HandshakeStatus.NEED_UNWRAP && i2 > 0) || (sSLEngineResult$HandshakeStatus == SSLEngineResult$HandshakeStatus.NEED_WRAP && i > 0)) {
            return handshake();
        }
        SSLEngineResult$HandshakeStatus handshakeStatus = SSLEngineResult$HandshakeStatus.FINISHED;
        if (sSLEngineResult$HandshakeStatus != handshakeStatus) {
            handshakeStatus = getHandshakeStatus();
        }
        return mayFinishHandshake(handshakeStatus);
    }

    private SSLEngineResult$HandshakeStatus getHandshakeStatus(int i) {
        if (needPendingStatus()) {
            if (this.needTask) {
                return SSLEngineResult$HandshakeStatus.NEED_TASK;
            }
            return pendingStatus(i);
        }
        return SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING;
    }

    private SSLEngineResult newResult(SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatus, int i, int i2) {
        return newResult(SSLEngineResult$Status.OK, sSLEngineResult$HandshakeStatus, i, i2);
    }

    private SSLException shutdownWithError(String str, int i) {
        return shutdownWithError(str, i, SSL.getLastErrorNumber());
    }

    private String selectApplicationProtocol(List<String> list, ApplicationProtocolConfig$SelectedListenerFailureBehavior applicationProtocolConfig$SelectedListenerFailureBehavior, String str) throws SSLException {
        if (applicationProtocolConfig$SelectedListenerFailureBehavior != ApplicationProtocolConfig$SelectedListenerFailureBehavior.ACCEPT) {
            int size = list.size();
            if (!list.contains(str)) {
                if (applicationProtocolConfig$SelectedListenerFailureBehavior == ApplicationProtocolConfig$SelectedListenerFailureBehavior.CHOOSE_MY_LAST_PROTOCOL) {
                    return list.get(size - 1);
                }
                throw new SSLException("unknown protocol " + str);
            }
        }
        return str;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult wrap(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws SSLException {
        SSLEngineResult sSLEngineResultWrap;
        try {
            sSLEngineResultWrap = wrap(singleSrcBuffer(byteBuffer), byteBuffer2);
            resetSingleSrcBuffer();
        } catch (Throwable th) {
            resetSingleSrcBuffer();
            throw th;
        }
        return sSLEngineResultWrap;
    }

    public final SSLEngineResult unwrap(ByteBuffer[] byteBufferArr, ByteBuffer[] byteBufferArr2) throws SSLException {
        return unwrap(byteBufferArr, 0, byteBufferArr.length, byteBufferArr2, 0, byteBufferArr2.length);
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr, int i, int i2) throws SSLException {
        ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine;
        try {
            try {
                referenceCountedOpenSslEngine = this;
                try {
                    SSLEngineResult sSLEngineResultUnwrap = referenceCountedOpenSslEngine.unwrap(singleSrcBuffer(byteBuffer), 0, 1, byteBufferArr, i, i2);
                    referenceCountedOpenSslEngine.resetSingleSrcBuffer();
                    return sSLEngineResultUnwrap;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    referenceCountedOpenSslEngine.resetSingleSrcBuffer();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            referenceCountedOpenSslEngine = this;
        }
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) throws SSLException {
        SSLEngineResult sSLEngineResultUnwrap;
        try {
            sSLEngineResultUnwrap = unwrap(singleSrcBuffer(byteBuffer), singleDstBuffer(byteBuffer2));
            resetSingleSrcBuffer();
            resetSingleDstBuffer();
        } catch (Throwable th) {
            resetSingleSrcBuffer();
            resetSingleDstBuffer();
            throw th;
        }
        return sSLEngineResultUnwrap;
    }

    @Override // javax.net.ssl.SSLEngine
    public final synchronized SSLEngineResult unwrap(ByteBuffer byteBuffer, ByteBuffer[] byteBufferArr) throws SSLException {
        SSLEngineResult sSLEngineResultUnwrap;
        try {
            sSLEngineResultUnwrap = unwrap(singleSrcBuffer(byteBuffer), byteBufferArr);
            resetSingleSrcBuffer();
        } catch (Throwable th) {
            resetSingleSrcBuffer();
            throw th;
        }
        return sSLEngineResultUnwrap;
    }
}
