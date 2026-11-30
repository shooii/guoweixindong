package cn.jiguang.ag;

import cn.jiguang.ad.e;
import cn.jiguang.av.x;
import cn.jiguang.w.f;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.util.Iterator;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c extends a {
    private final int j;
    private ByteBuffer k = ByteBuffer.allocate(8192);

    public c(int i, int i2) {
        this.j = i;
        this.f = i2;
    }

    private boolean b(byte[] bArr) {
        try {
            if (!b()) {
                f.k("NioSocketClient", "send error -tcp connect was invalid");
                return false;
            }
            if (bArr != null && bArr.length > 0) {
                int iWrite = this.b.write(ByteBuffer.wrap(bArr));
                if (iWrite > 0) {
                    f.a("NioSocketClient", "isWritable has send len:" + iWrite);
                    return true;
                }
                if (iWrite >= 0) {
                    return true;
                }
                f.a("NioSocketClient", "isWritable error:" + iWrite);
                return false;
            }
            f.c("NioSocketClient", "send error - invalide buffer");
            return false;
        } catch (Exception e) {
            f.j("NioSocketClient", "send data error:" + e);
            close();
            return false;
        }
    }

    @Override // cn.jiguang.ag.a
    public ByteBuffer a(int i) throws e {
        ByteBuffer byteBufferB;
        try {
            if (!b()) {
                throw new e(-991, "recv error,the connect is invalid");
            }
            int iC = c();
            if (iC > 0 && (byteBufferB = b(iC)) != null) {
                return byteBufferB;
            }
            int i2 = 0;
            int iC2 = 1048576;
            while (b() && this.c < iC2) {
                Selector selector = this.d;
                int iSelect = i > 0 ? selector.select(i) : selector.select();
                if (iSelect == 0) {
                    f.c("NioSocketClient", "readSelect:" + iSelect + ",time out:" + i);
                    if (i > 0) {
                        throw new e(-994, "recv time out");
                    }
                } else {
                    Iterator<SelectionKey> it = this.d.selectedKeys().iterator();
                    while (it.hasNext()) {
                        SelectionKey next = it.next();
                        SocketChannel socketChannel = (SocketChannel) next.channel();
                        if (next.isReadable()) {
                            int i3 = socketChannel.read(this.k);
                            if (i3 < 0) {
                                throw new e(-996, "read len < 0:" + i3);
                            }
                            this.k.flip();
                            int iLimit = this.k.limit();
                            if (this.a.remaining() < iLimit) {
                                throw new e(-996, "the total buf remaining less than readLen,remaining:" + this.a.remaining() + ",readLen:" + iLimit);
                            }
                            this.a.put(this.k);
                            this.c += iLimit;
                            this.k.compact();
                            if (this.c < this.f) {
                                f.c("NioSocketClient", "totalbuf can not parse head:" + this.c + ",peerNetData len:" + iLimit + ",read:" + i3);
                            } else {
                                iC2 = c();
                            }
                            i2 = iLimit;
                        } else {
                            next.isWritable();
                        }
                        it.remove();
                    }
                }
            }
            if (iC2 == 1048576) {
                throw new e(-997, "recv empty data or tcp has close");
            }
            f.c("NioSocketClient", "read len:" + i2 + ",recvTotalLen:" + this.c + ",shouldLen:" + iC2);
            ByteBuffer byteBufferB2 = b(iC2);
            if (byteBufferB2 != null) {
                return byteBufferB2;
            }
            throw new e(-1001, "parse error");
        } catch (Throwable th) {
            if (th instanceof SocketTimeoutException) {
                throw new e(-994, th.getMessage());
            }
            if (th instanceof e) {
                throw th;
            }
            throw new e(-997, th.getMessage());
        }
    }

    @Override // cn.jiguang.ag.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        f.c("NioSocketClient", "close this connect");
        super.close();
        Selector selector = this.d;
        if (selector != null) {
            try {
                selector.close();
            } catch (IOException unused) {
            }
        }
        x.a(this.b);
        this.b = null;
    }

    @Override // cn.jiguang.ag.a
    public synchronized int a(byte[] bArr) {
        try {
            if (bArr == null) {
                f.i("NioSocketClient", "sendData failed, send data was null");
                return 103;
            }
            f.c("NioSocketClient", "send data length:" + bArr.length);
            if (bArr.length < this.j) {
                return b(bArr) ? 0 : 103;
            }
            f.i("NioSocketClient", "sendData failed, data length must less than " + this.j);
            return 6026;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // cn.jiguang.ag.a
    public synchronized int a(String str, int i) {
        super.a(str, i);
        try {
            this.b = SocketChannel.open();
            this.d = Selector.open();
            this.b.configureBlocking(false);
            this.b.connect(new InetSocketAddress(str, i));
            f.c("NioSocketClient", "tcp connecting...");
            long jCurrentTimeMillis = System.currentTimeMillis();
            do {
                boolean zFinishConnect = this.b.finishConnect();
                boolean z = this.e;
                if (zFinishConnect) {
                    if (!z) {
                        f.c("NioSocketClient", "has close channel when connected...");
                        return -991;
                    }
                    f.c("NioSocketClient", "tcp connected [" + str + ":" + i + "]");
                    this.b.register(this.d, 1);
                    return 0;
                }
                if (!z) {
                    f.c("NioSocketClient", "has close channel when connect...");
                    return -991;
                }
                Thread.sleep(10L);
            } while (System.currentTimeMillis() - jCurrentTimeMillis <= 3000);
            close();
            return -994;
        } catch (Throwable th) {
            f.j("NioSocketClient", "tcp connect has failed:" + th);
            close();
            return th instanceof SocketTimeoutException ? -994 : -1000;
        }
    }
}
