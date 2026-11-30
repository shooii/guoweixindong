package io.netty.channel;

import defpackage.th5;
import io.netty.util.internal.ObjectUtil;
import java.util.AbstractMap$SimpleEntry;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DefaultMaxBytesRecvByteBufAllocator implements MaxBytesRecvByteBufAllocator {
    private volatile int maxBytesPerIndividualRead;
    private volatile int maxBytesPerRead;

    public DefaultMaxBytesRecvByteBufAllocator(int i, int i2) {
        checkMaxBytesPerReadPair(i, i2);
        this.maxBytesPerRead = i;
        this.maxBytesPerIndividualRead = i2;
    }

    private static void checkMaxBytesPerReadPair(int i, int i2) {
        ObjectUtil.checkPositive(i, "maxBytesPerRead");
        ObjectUtil.checkPositive(i2, "maxBytesPerIndividualRead");
        if (i >= i2) {
            return;
        }
        th5.a("maxBytesPerRead cannot be less than maxBytesPerIndividualRead (", i2, "): ", i);
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public DefaultMaxBytesRecvByteBufAllocator maxBytesPerIndividualRead(int i) {
        ObjectUtil.checkPositive(i, "maxBytesPerIndividualRead");
        synchronized (this) {
            try {
                int iMaxBytesPerRead = maxBytesPerRead();
                if (i > iMaxBytesPerRead) {
                    throw new IllegalArgumentException("maxBytesPerIndividualRead cannot be greater than maxBytesPerRead (" + iMaxBytesPerRead + "): " + i);
                }
                this.maxBytesPerIndividualRead = i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public DefaultMaxBytesRecvByteBufAllocator maxBytesPerRead(int i) {
        ObjectUtil.checkPositive(i, "maxBytesPerRead");
        synchronized (this) {
            try {
                int iMaxBytesPerIndividualRead = maxBytesPerIndividualRead();
                if (i < iMaxBytesPerIndividualRead) {
                    throw new IllegalArgumentException("maxBytesPerRead cannot be less than maxBytesPerIndividualRead (" + iMaxBytesPerIndividualRead + "): " + i);
                }
                this.maxBytesPerRead = i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public synchronized Map$Entry<Integer, Integer> maxBytesPerReadPair() {
        return new AbstractMap$SimpleEntry(Integer.valueOf(this.maxBytesPerRead), Integer.valueOf(this.maxBytesPerIndividualRead));
    }

    @Override // io.netty.channel.RecvByteBufAllocator
    public RecvByteBufAllocator$Handle newHandle() {
        return new DefaultMaxBytesRecvByteBufAllocator$HandleImpl(this, null);
    }

    public DefaultMaxBytesRecvByteBufAllocator() {
        this(65536, 65536);
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public /* bridge */ /* synthetic */ MaxBytesRecvByteBufAllocator maxBytesPerReadPair(int i, int i2) {
        return maxBytesPerReadPair(i, i2);
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public DefaultMaxBytesRecvByteBufAllocator maxBytesPerReadPair(int i, int i2) {
        checkMaxBytesPerReadPair(i, i2);
        synchronized (this) {
            this.maxBytesPerRead = i;
            this.maxBytesPerIndividualRead = i2;
        }
        return this;
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public int maxBytesPerIndividualRead() {
        return this.maxBytesPerIndividualRead;
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public int maxBytesPerRead() {
        return this.maxBytesPerRead;
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public /* bridge */ /* synthetic */ MaxBytesRecvByteBufAllocator maxBytesPerIndividualRead(int i) {
        return maxBytesPerIndividualRead(i);
    }

    @Override // io.netty.channel.MaxBytesRecvByteBufAllocator
    public /* bridge */ /* synthetic */ MaxBytesRecvByteBufAllocator maxBytesPerRead(int i) {
        return maxBytesPerRead(i);
    }
}
