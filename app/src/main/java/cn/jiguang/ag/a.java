package cn.jiguang.ag;

import java.io.Closeable;
import java.nio.ByteBuffer;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a implements Closeable {
    private static AtomicInteger j = new AtomicInteger(0);
    protected SocketChannel b;
    protected int c;
    protected Selector d;
    public int g;
    public String h;
    public int i;
    protected int f = 20;
    protected ByteBuffer a = ByteBuffer.allocate(49152);
    protected volatile boolean e = false;

    public a() {
        this.g = 0;
        this.g = j.incrementAndGet();
    }

    public int a(String str, int i) {
        ByteBuffer byteBufferAllocate = this.a;
        if (byteBufferAllocate == null) {
            byteBufferAllocate = ByteBuffer.allocate(49152);
            this.a = byteBufferAllocate;
        }
        byteBufferAllocate.clear();
        this.c = 0;
        this.e = true;
        this.h = str;
        this.i = i;
        return 0;
    }

    public abstract int a(byte[] bArr);

    public abstract ByteBuffer a(int i);

    public ByteBuffer b(int i) {
        int i2 = this.c;
        if (i2 < i) {
            return null;
        }
        this.c = i2 - i;
        byte[] bArr = new byte[i];
        this.a.flip();
        this.a.get(bArr, 0, i);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.a.compact();
        return byteBufferWrap;
    }

    public int c() {
        if (this.c < this.f) {
            return 0;
        }
        int iPosition = this.a.position();
        this.a.position(0);
        int i = this.a.getShort() & Short.MAX_VALUE;
        this.a.position(iPosition);
        return i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.e = false;
        ByteBuffer byteBuffer = this.a;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        this.c = 0;
    }

    public ByteBuffer a() {
        return a(0);
    }

    public boolean b() {
        SocketChannel socketChannel;
        return this.e && (socketChannel = this.b) != null && socketChannel.isConnected();
    }
}
