package io.netty.handler.ssl;

import io.netty.internal.tcnative.SSL;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class OpenSslClientSessionCache extends OpenSslSessionCache {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Map<OpenSslClientSessionCache$HostPort, OpenSslSessionCache$NativeSslSession> sessions;

    public OpenSslClientSessionCache(OpenSslEngineMap openSslEngineMap) {
        super(openSslEngineMap);
        this.sessions = new HashMap();
    }

    private static OpenSslClientSessionCache$HostPort keyFor(String str, int i) {
        if (str != null || i >= 1) {
            return new OpenSslClientSessionCache$HostPort(str, i);
        }
        return null;
    }

    @Override // io.netty.handler.ssl.OpenSslSessionCache
    public synchronized void clear() {
        super.clear();
        this.sessions.clear();
    }

    @Override // io.netty.handler.ssl.OpenSslSessionCache
    public boolean sessionCreated(OpenSslSessionCache$NativeSslSession openSslSessionCache$NativeSslSession) {
        OpenSslClientSessionCache$HostPort openSslClientSessionCache$HostPortKeyFor = keyFor(openSslSessionCache$NativeSslSession.getPeerHost(), openSslSessionCache$NativeSslSession.getPeerPort());
        if (openSslClientSessionCache$HostPortKeyFor == null || this.sessions.containsKey(openSslClientSessionCache$HostPortKeyFor)) {
            return false;
        }
        this.sessions.put(openSslClientSessionCache$HostPortKeyFor, openSslSessionCache$NativeSslSession);
        return true;
    }

    @Override // io.netty.handler.ssl.OpenSslSessionCache
    public void sessionRemoved(OpenSslSessionCache$NativeSslSession openSslSessionCache$NativeSslSession) {
        OpenSslClientSessionCache$HostPort openSslClientSessionCache$HostPortKeyFor = keyFor(openSslSessionCache$NativeSslSession.getPeerHost(), openSslSessionCache$NativeSslSession.getPeerPort());
        if (openSslClientSessionCache$HostPortKeyFor == null) {
            return;
        }
        this.sessions.remove(openSslClientSessionCache$HostPortKeyFor);
    }

    @Override // io.netty.handler.ssl.OpenSslSessionCache
    public void setSession(long j, String str, int i) {
        OpenSslClientSessionCache$HostPort openSslClientSessionCache$HostPortKeyFor = keyFor(str, i);
        if (openSslClientSessionCache$HostPortKeyFor == null) {
            return;
        }
        synchronized (this) {
            try {
                OpenSslSessionCache$NativeSslSession openSslSessionCache$NativeSslSession = this.sessions.get(openSslClientSessionCache$HostPortKeyFor);
                if (openSslSessionCache$NativeSslSession == null) {
                    return;
                }
                if (!openSslSessionCache$NativeSslSession.isValid()) {
                    removeSessionWithId(openSslSessionCache$NativeSslSession.sessionId());
                    return;
                }
                boolean session = SSL.setSession(j, openSslSessionCache$NativeSslSession.session());
                if (session) {
                    if (openSslSessionCache$NativeSslSession.shouldBeSingleUse()) {
                        openSslSessionCache$NativeSslSession.invalidate();
                    }
                    openSslSessionCache$NativeSslSession.updateLastAccessedTime();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
