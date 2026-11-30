package io.netty.handler.codec.spdy;

import io.netty.util.internal.PlatformDependent;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class SpdySession {
    private final AtomicInteger receiveWindowSize;
    private final AtomicInteger sendWindowSize;
    private final AtomicInteger activeLocalStreams = new AtomicInteger();
    private final AtomicInteger activeRemoteStreams = new AtomicInteger();
    private final Map<Integer, SpdySession$StreamState> activeStreams = PlatformDependent.newConcurrentHashMap();
    private final SpdySession$StreamComparator streamComparator = new SpdySession$StreamComparator(this);

    public SpdySession(int i, int i2) {
        this.sendWindowSize = new AtomicInteger(i);
        this.receiveWindowSize = new AtomicInteger(i2);
    }

    public static /* synthetic */ Map access$000(SpdySession spdySession) {
        return spdySession.activeStreams;
    }

    private SpdySession$StreamState removeActiveStream(int i, boolean z) {
        SpdySession$StreamState spdySession$StreamStateRemove = this.activeStreams.remove(Integer.valueOf(i));
        if (spdySession$StreamStateRemove != null) {
            if (z) {
                this.activeRemoteStreams.decrementAndGet();
                return spdySession$StreamStateRemove;
            }
            this.activeLocalStreams.decrementAndGet();
        }
        return spdySession$StreamStateRemove;
    }

    public void acceptStream(int i, byte b, boolean z, boolean z2, int i2, int i3, boolean z3) {
        if (!(z && z2) && this.activeStreams.put(Integer.valueOf(i), new SpdySession$StreamState(b, z, z2, i2, i3)) == null) {
            if (z3) {
                this.activeRemoteStreams.incrementAndGet();
            } else {
                this.activeLocalStreams.incrementAndGet();
            }
        }
    }

    public Map<Integer, SpdySession$StreamState> activeStreams() {
        TreeMap treeMap = new TreeMap(this.streamComparator);
        treeMap.putAll(this.activeStreams);
        return treeMap;
    }

    public void closeLocalSide(int i, boolean z) {
        SpdySession$StreamState spdySession$StreamState = this.activeStreams.get(Integer.valueOf(i));
        if (spdySession$StreamState != null) {
            spdySession$StreamState.closeLocalSide();
            if (spdySession$StreamState.isRemoteSideClosed()) {
                removeActiveStream(i, z);
            }
        }
    }

    public void closeRemoteSide(int i, boolean z) {
        SpdySession$StreamState spdySession$StreamState = this.activeStreams.get(Integer.valueOf(i));
        if (spdySession$StreamState != null) {
            spdySession$StreamState.closeRemoteSide();
            if (spdySession$StreamState.isLocalSideClosed()) {
                removeActiveStream(i, z);
            }
        }
    }

    public SpdySession$PendingWrite getPendingWrite(int i) {
        SpdySession$PendingWrite pendingWrite;
        if (i != 0) {
            SpdySession$StreamState spdySession$StreamState = this.activeStreams.get(Integer.valueOf(i));
            if (spdySession$StreamState != null) {
                return spdySession$StreamState.getPendingWrite();
            }
            return null;
        }
        Iterator<Map$Entry<Integer, SpdySession$StreamState>> it = activeStreams().entrySet().iterator();
        while (it.hasNext()) {
            SpdySession$StreamState value = it.next().getValue();
            if (value.getSendWindowSize() > 0 && (pendingWrite = value.getPendingWrite()) != null) {
                return pendingWrite;
            }
        }
        return null;
    }

    public int getReceiveWindowSizeLowerBound(int i) {
        SpdySession$StreamState spdySession$StreamState;
        if (i == 0 || (spdySession$StreamState = this.activeStreams.get(Integer.valueOf(i))) == null) {
            return 0;
        }
        return spdySession$StreamState.getReceiveWindowSizeLowerBound();
    }

    public int getSendWindowSize(int i) {
        if (i == 0) {
            return this.sendWindowSize.get();
        }
        SpdySession$StreamState spdySession$StreamState = this.activeStreams.get(Integer.valueOf(i));
        if (spdySession$StreamState != null) {
            return spdySession$StreamState.getSendWindowSize();
        }
        return -1;
    }

    public boolean hasReceivedReply(int i) {
        SpdySession$StreamState spdySession$StreamState = this.activeStreams.get(Integer.valueOf(i));
        return spdySession$StreamState != null && spdySession$StreamState.hasReceivedReply();
    }

    public boolean isActiveStream(int i) {
        return this.activeStreams.containsKey(Integer.valueOf(i));
    }

    public boolean isLocalSideClosed(int i) {
        SpdySession$StreamState spdySession$StreamState = this.activeStreams.get(Integer.valueOf(i));
        return spdySession$StreamState == null || spdySession$StreamState.isLocalSideClosed();
    }

    public boolean isRemoteSideClosed(int i) {
        SpdySession$StreamState spdySession$StreamState = this.activeStreams.get(Integer.valueOf(i));
        return spdySession$StreamState == null || spdySession$StreamState.isRemoteSideClosed();
    }

    public boolean noActiveStreams() {
        return this.activeStreams.isEmpty();
    }

    public int numActiveStreams(boolean z) {
        return z ? this.activeRemoteStreams.get() : this.activeLocalStreams.get();
    }

    public boolean putPendingWrite(int i, SpdySession$PendingWrite spdySession$PendingWrite) {
        SpdySession$StreamState spdySession$StreamState = this.activeStreams.get(Integer.valueOf(i));
        return spdySession$StreamState != null && spdySession$StreamState.putPendingWrite(spdySession$PendingWrite);
    }

    public void receivedReply(int i) {
        SpdySession$StreamState spdySession$StreamState = this.activeStreams.get(Integer.valueOf(i));
        if (spdySession$StreamState != null) {
            spdySession$StreamState.receivedReply();
        }
    }

    public SpdySession$PendingWrite removePendingWrite(int i) {
        SpdySession$StreamState spdySession$StreamState = this.activeStreams.get(Integer.valueOf(i));
        if (spdySession$StreamState != null) {
            return spdySession$StreamState.removePendingWrite();
        }
        return null;
    }

    public void removeStream(int i, Throwable th, boolean z) {
        SpdySession$StreamState spdySession$StreamStateRemoveActiveStream = removeActiveStream(i, z);
        if (spdySession$StreamStateRemoveActiveStream != null) {
            spdySession$StreamStateRemoveActiveStream.clearPendingWrites(th);
        }
    }

    public void updateAllReceiveWindowSizes(int i) {
        for (SpdySession$StreamState spdySession$StreamState : this.activeStreams.values()) {
            spdySession$StreamState.updateReceiveWindowSize(i);
            if (i < 0) {
                spdySession$StreamState.setReceiveWindowSizeLowerBound(i);
            }
        }
    }

    public void updateAllSendWindowSizes(int i) {
        Iterator<SpdySession$StreamState> it = this.activeStreams.values().iterator();
        while (it.hasNext()) {
            it.next().updateSendWindowSize(i);
        }
    }

    public int updateReceiveWindowSize(int i, int i2) {
        if (i == 0) {
            return this.receiveWindowSize.addAndGet(i2);
        }
        SpdySession$StreamState spdySession$StreamState = this.activeStreams.get(Integer.valueOf(i));
        if (spdySession$StreamState == null) {
            return -1;
        }
        if (i2 > 0) {
            spdySession$StreamState.setReceiveWindowSizeLowerBound(0);
        }
        return spdySession$StreamState.updateReceiveWindowSize(i2);
    }

    public int updateSendWindowSize(int i, int i2) {
        if (i == 0) {
            return this.sendWindowSize.addAndGet(i2);
        }
        SpdySession$StreamState spdySession$StreamState = this.activeStreams.get(Integer.valueOf(i));
        if (spdySession$StreamState != null) {
            return spdySession$StreamState.updateSendWindowSize(i2);
        }
        return -1;
    }
}
