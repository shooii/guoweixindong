package io.netty.handler.ssl;

import io.netty.internal.tcnative.SSLSessionCache;
import io.netty.util.internal.SystemPropertyUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
class OpenSslSessionCache implements SSLSessionCache {
    private static final int DEFAULT_CACHE_SIZE;
    private static final OpenSslSession[] EMPTY_SESSIONS = new OpenSslSession[0];
    private final OpenSslEngineMap engineMap;
    private int sessionCounter;
    private final Map<OpenSslSessionId, OpenSslSessionCache$NativeSslSession> sessions = new OpenSslSessionCache$1(this);
    private final AtomicInteger maximumCacheSize = new AtomicInteger(DEFAULT_CACHE_SIZE);
    private final AtomicInteger sessionTimeout = new AtomicInteger(300);

    static {
        int i = SystemPropertyUtil.getInt("javax.net.ssl.sessionCacheSize", 20480);
        if (i >= 0) {
            DEFAULT_CACHE_SIZE = i;
        } else {
            DEFAULT_CACHE_SIZE = 20480;
        }
    }

    public OpenSslSessionCache(OpenSslEngineMap openSslEngineMap) {
        this.engineMap = openSslEngineMap;
    }

    public static /* synthetic */ AtomicInteger access$000(OpenSslSessionCache openSslSessionCache) {
        return openSslSessionCache.maximumCacheSize;
    }

    private void expungeInvalidSessions() {
        if (this.sessions.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<Map$Entry<OpenSslSessionId, OpenSslSessionCache$NativeSslSession>> it = this.sessions.entrySet().iterator();
        while (it.hasNext()) {
            OpenSslSessionCache$NativeSslSession value = it.next().getValue();
            if (value.isValid(jCurrentTimeMillis)) {
                return;
            }
            it.remove();
            notifyRemovalAndFree(value);
        }
    }

    private void notifyRemovalAndFree(OpenSslSessionCache$NativeSslSession openSslSessionCache$NativeSslSession) {
        sessionRemoved(openSslSessionCache$NativeSslSession);
        openSslSessionCache$NativeSslSession.free();
    }

    public synchronized void clear() {
        Iterator<Map$Entry<OpenSslSessionId, OpenSslSessionCache$NativeSslSession>> it = this.sessions.entrySet().iterator();
        while (it.hasNext()) {
            OpenSslSessionCache$NativeSslSession value = it.next().getValue();
            it.remove();
            notifyRemovalAndFree(value);
        }
    }

    public final synchronized boolean containsSessionWithId(OpenSslSessionId openSslSessionId) {
        return this.sessions.containsKey(openSslSessionId);
    }

    public final List<OpenSslSessionId> getIds() {
        OpenSslSession[] openSslSessionArr;
        synchronized (this) {
            openSslSessionArr = (OpenSslSession[]) this.sessions.values().toArray(EMPTY_SESSIONS);
        }
        ArrayList arrayList = new ArrayList(openSslSessionArr.length);
        for (OpenSslSession openSslSession : openSslSessionArr) {
            if (openSslSession.isValid()) {
                arrayList.add(openSslSession.sessionId());
            }
        }
        return arrayList;
    }

    @Override // io.netty.internal.tcnative.SSLSessionCache
    public final long getSession(long j, byte[] bArr) {
        OpenSslSessionId openSslSessionId = new OpenSslSessionId(bArr);
        synchronized (this) {
            try {
                OpenSslSessionCache$NativeSslSession openSslSessionCache$NativeSslSession = this.sessions.get(openSslSessionId);
                if (openSslSessionCache$NativeSslSession == null) {
                    return -1L;
                }
                if (openSslSessionCache$NativeSslSession.isValid() && openSslSessionCache$NativeSslSession.upRef()) {
                    if (openSslSessionCache$NativeSslSession.shouldBeSingleUse()) {
                        removeSessionWithId(openSslSessionCache$NativeSslSession.sessionId());
                    }
                    openSslSessionCache$NativeSslSession.updateLastAccessedTime();
                    return openSslSessionCache$NativeSslSession.session();
                }
                removeSessionWithId(openSslSessionCache$NativeSslSession.sessionId());
                return -1L;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int getSessionCacheSize() {
        return this.maximumCacheSize.get();
    }

    public final int getSessionTimeout() {
        return this.sessionTimeout.get();
    }

    public final synchronized void removeSessionWithId(OpenSslSessionId openSslSessionId) {
        OpenSslSessionCache$NativeSslSession openSslSessionCache$NativeSslSessionRemove = this.sessions.remove(openSslSessionId);
        if (openSslSessionCache$NativeSslSessionRemove != null) {
            notifyRemovalAndFree(openSslSessionCache$NativeSslSessionRemove);
        }
    }

    @Override // io.netty.internal.tcnative.SSLSessionCache
    public final boolean sessionCreated(long j, long j2) {
        ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine = this.engineMap.get(j);
        if (referenceCountedOpenSslEngine == null) {
            return false;
        }
        OpenSslSessionCache$NativeSslSession openSslSessionCache$NativeSslSession = new OpenSslSessionCache$NativeSslSession(j2, referenceCountedOpenSslEngine.getPeerHost(), referenceCountedOpenSslEngine.getPeerPort(), 1000 * ((long) getSessionTimeout()));
        referenceCountedOpenSslEngine.setSessionId(openSslSessionCache$NativeSslSession.sessionId());
        synchronized (this) {
            try {
                int i = this.sessionCounter + 1;
                this.sessionCounter = i;
                if (i == 255) {
                    this.sessionCounter = 0;
                    expungeInvalidSessions();
                }
                if (!sessionCreated(openSslSessionCache$NativeSslSession)) {
                    openSslSessionCache$NativeSslSession.close();
                    return false;
                }
                OpenSslSessionCache$NativeSslSession openSslSessionCache$NativeSslSessionPut = this.sessions.put(openSslSessionCache$NativeSslSession.sessionId(), openSslSessionCache$NativeSslSession);
                if (openSslSessionCache$NativeSslSessionPut != null) {
                    notifyRemovalAndFree(openSslSessionCache$NativeSslSessionPut);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setSessionCacheSize(int i) {
        if (this.maximumCacheSize.getAndSet(i) > i || i == 0) {
            clear();
        }
    }

    public final void setSessionTimeout(int i) {
        if (this.sessionTimeout.getAndSet(i) > i) {
            clear();
        }
    }

    public void sessionRemoved(OpenSslSessionCache$NativeSslSession openSslSessionCache$NativeSslSession) {
    }

    public final synchronized OpenSslSession getSession(OpenSslSessionId openSslSessionId) {
        OpenSslSessionCache$NativeSslSession openSslSessionCache$NativeSslSession = this.sessions.get(openSslSessionId);
        if (openSslSessionCache$NativeSslSession == null || openSslSessionCache$NativeSslSession.isValid()) {
            return openSslSessionCache$NativeSslSession;
        }
        removeSessionWithId(openSslSessionCache$NativeSslSession.sessionId());
        return null;
    }

    public boolean sessionCreated(OpenSslSessionCache$NativeSslSession openSslSessionCache$NativeSslSession) {
        return true;
    }

    public void setSession(long j, String str, int i) {
    }
}
