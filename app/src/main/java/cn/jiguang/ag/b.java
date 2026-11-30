package cn.jiguang.ag;

import cn.jiguang.ad.e;
import cn.jiguang.av.k;
import cn.jiguang.av.x;
import cn.jiguang.net.JGTrustManager;
import cn.jiguang.v.j;
import cn.jiguang.w.f;
import defpackage.ik5;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;
import java.security.SecureRandom;
import java.util.Iterator;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLEngineResult$HandshakeStatus;
import javax.net.ssl.SSLEngineResult$Status;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b extends a {
    public static final String k = k.b(new byte[]{66, 93, 99});
    protected SSLContext j;
    private SSLEngine l;
    private ByteBuffer m;
    private ByteBuffer n;
    private ByteBuffer o = ByteBuffer.allocate(8192);
    private ByteBuffer p;
    private final int q;
    private boolean r;

    public b(int i, int i2) {
        this.q = i;
        this.f = i2;
    }

    private boolean b(byte[] bArr) {
        try {
            if (!b()) {
                f.k("NioSSLSocketClient", "send error - connect was invalid");
                return false;
            }
            if (bArr != null && bArr.length > 0) {
                return c(bArr);
            }
            f.c("NioSSLSocketClient", "send error - invalide buffer");
            return false;
        } catch (Exception e) {
            f.j("NioSSLSocketClient", "send data error:" + e.getMessage());
            close();
            return false;
        }
    }

    private boolean c(byte[] bArr) throws Exception {
        this.m.clear();
        this.m.put(bArr);
        this.m.flip();
        while (this.m.hasRemaining()) {
            this.n.clear();
            SSLEngineResult sSLEngineResultWrap = this.l.wrap(this.m, this.n);
            int i = b$1.a[sSLEngineResultWrap.getStatus().ordinal()];
            int iWrite = 0;
            if (i == 1) {
                this.n.flip();
                while (this.n.hasRemaining()) {
                    iWrite += this.b.write(this.n);
                }
                f.c("NioSSLSocketClient", "send data to server, writeLen: " + iWrite + ", isRemaining: " + this.m.hasRemaining());
            } else {
                if (i != 2) {
                    if (i == 3) {
                        cn.jiguang.as.a.a().a(13);
                        throw new SSLException("Buffer underflow occured after a wrap. I don't think we should ever get here.");
                    }
                    if (i == 4) {
                        throw new Exception("connect close");
                    }
                    cn.jiguang.as.a.a().a(11);
                    ik5.a("Invalid SSL status: ", sSLEngineResultWrap.getStatus());
                    return false;
                }
                this.n = a(this.l, this.n);
            }
        }
        return true;
    }

    private SSLEngineResult$HandshakeStatus e() {
        Runnable delegatedTask;
        while (this.e && (delegatedTask = this.l.getDelegatedTask()) != null) {
            f.a("NioSSLSocketClient", "running delegated task...");
            delegatedTask.run();
        }
        SSLEngineResult$HandshakeStatus handshakeStatus = this.l.getHandshakeStatus();
        if (handshakeStatus == SSLEngineResult$HandshakeStatus.NEED_TASK) {
            f.a("NioSSLSocketClient", "handshake shouldn't need additional tasks");
        }
        return handshakeStatus;
    }

    private SSLEngineResult$HandshakeStatus f() throws SSLException {
        SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatusE;
        do {
            SSLEngineResult sSLEngineResultUnwrap = this.l.unwrap(this.o, this.p);
            sSLEngineResult$HandshakeStatusE = e();
            if (sSLEngineResultUnwrap.getStatus() == SSLEngineResult$Status.BUFFER_UNDERFLOW || !this.e || sSLEngineResult$HandshakeStatusE != SSLEngineResult$HandshakeStatus.NEED_UNWRAP) {
                break;
            }
        } while (this.o.remaining() > 0);
        this.o.compact();
        return sSLEngineResult$HandshakeStatusE;
    }

    private SSLEngineResult$HandshakeStatus g() throws SSLException {
        this.l.wrap(ByteBuffer.wrap("".getBytes()), this.n);
        SSLEngineResult$HandshakeStatus sSLEngineResult$HandshakeStatusE = e();
        this.n.flip();
        return sSLEngineResult$HandshakeStatusE;
    }

    @Override // cn.jiguang.ag.a
    public ByteBuffer a(int i) throws e {
        ByteBuffer byteBufferB;
        if (!b()) {
            throw new e(-991, "recv error,the connect is invalid");
        }
        int iC = c();
        if (iC > 0 && (byteBufferB = b(iC)) != null) {
            cn.jiguang.as.a.a().a(0);
            return byteBufferB;
        }
        try {
            int i2 = 4;
            if (!b()) {
                f.c("NioSSLSocketClient", "recv register error,the connect is invalid");
                cn.jiguang.as.a.a().a(4);
                return null;
            }
            int iLimit = 0;
            int iC2 = 1048576;
            while (b() && this.c < iC2) {
                Selector selector = this.d;
                int iSelect = i > 0 ? selector.select(i) : selector.select();
                if (iSelect == 0) {
                    f.c("NioSSLSocketClient", "readSelect:" + iSelect + ", time out:" + i);
                    if (i > 0) {
                        cn.jiguang.as.a.a().a(2);
                        throw new e(-994, "recv time out");
                    }
                } else {
                    Iterator<SelectionKey> it = this.d.selectedKeys().iterator();
                    while (it.hasNext()) {
                        SelectionKey next = it.next();
                        it.remove();
                        SocketChannel socketChannel = (SocketChannel) next.channel();
                        if (!b()) {
                            f.c("NioSSLSocketClient", "tcp connect has set false in select key");
                            cn.jiguang.as.a.a().a(i2);
                            return null;
                        }
                        if (!next.isReadable()) {
                            next.isWritable();
                        } else if (this.l.getHandshakeStatus() != SSLEngineResult$HandshakeStatus.NOT_HANDSHAKING) {
                            continue;
                        } else {
                            int iA = a(socketChannel, this.l);
                            if (iA != 0) {
                                next.cancel();
                                return null;
                            }
                            this.p.flip();
                            iLimit = this.p.limit();
                            if (this.a.remaining() < iLimit) {
                                cn.jiguang.as.a.a().a(5);
                                throw new e(-996, "the total buf remaining less than readLen,remaining:" + this.a.remaining() + ",readLen:" + iLimit);
                            }
                            this.a.put(this.p);
                            this.c += iLimit;
                            this.p.compact();
                            if (this.c < this.f) {
                                cn.jiguang.as.a.a().a(6);
                                f.c("NioSSLSocketClient", "totalbuf can not parse head:" + this.c + ",peerNetData len:" + iLimit + ",read:" + iA);
                            } else {
                                iC2 = c();
                            }
                        }
                        i2 = 4;
                    }
                }
            }
            if (iC2 == 1048576) {
                cn.jiguang.as.a.a().a(9);
                throw new e(-997, "recv empty data or tcp has close");
            }
            f.c("NioSSLSocketClient", "read len:" + iLimit + ",recvTotalLen:" + this.c + ",shouldLen:" + iC2);
            ByteBuffer byteBufferB2 = b(iC2);
            if (byteBufferB2 != null) {
                cn.jiguang.as.a.a().a(0);
                return byteBufferB2;
            }
            cn.jiguang.as.a.a().a(8);
            throw new e(-1001, "parse error");
        } catch (Throwable th) {
            if (th instanceof SocketTimeoutException) {
                cn.jiguang.as.a.a().a(2);
                throw new e(-994, th.getMessage());
            }
            if (th instanceof e) {
                throw th;
            }
            cn.jiguang.as.a.a().a(7);
            throw new e(-997, th.getMessage());
        }
    }

    @Override // cn.jiguang.ag.a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        f.a("NioSSLSocketClient", "close this connect...");
        super.close();
        ByteBuffer byteBuffer = this.m;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.n;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        ByteBuffer byteBuffer3 = this.p;
        if (byteBuffer3 != null) {
            byteBuffer3.clear();
        }
        ByteBuffer byteBuffer4 = this.o;
        if (byteBuffer4 != null) {
            byteBuffer4.clear();
        }
        Selector selector = this.d;
        if (selector != null) {
            try {
                selector.close();
            } catch (Exception e) {
                f.c("NioSSLSocketClient", "selector close error：" + e.getMessage());
            }
        }
        x.a(this.b);
        this.b = null;
        f.a("NioSSLSocketClient", "tcp has closed");
    }

    public boolean d() {
        try {
            SSLContext sSLContext = SSLContext.getInstance(k);
            this.j = sSLContext;
            sSLContext.init(null, new TrustManager[]{new JGTrustManager(j.a())}, new SecureRandom());
            SSLEngine sSLEngineCreateSSLEngine = this.j.createSSLEngine();
            this.l = sSLEngineCreateSSLEngine;
            sSLEngineCreateSSLEngine.setUseClientMode(true);
            SSLSession session = this.l.getSession();
            int applicationBufferSize = session.getApplicationBufferSize();
            int packetBufferSize = session.getPacketBufferSize();
            this.p = ByteBuffer.allocate(applicationBufferSize + 10);
            this.o = ByteBuffer.allocate(packetBufferSize);
            this.m = ByteBuffer.allocate(packetBufferSize);
            this.n = ByteBuffer.allocate(packetBufferSize);
            f.a("NioSSLSocketClient", "application size:" + session.getApplicationBufferSize() + ",package size:" + session.getPacketBufferSize());
            return true;
        } catch (Throwable th) {
            cn.jiguang.as.a.a().a(1);
            f.j("NioSSLSocketClient", "NioSSLSocketClient create ssl error, cur time is:" + System.currentTimeMillis() + ",error:" + th);
            return false;
        }
    }

    @Override // cn.jiguang.ag.a
    public boolean b() {
        return super.b() && this.r;
    }

    private ByteBuffer b(SSLEngine sSLEngine, ByteBuffer byteBuffer) {
        return a(byteBuffer, sSLEngine.getSession().getApplicationBufferSize());
    }

    private ByteBuffer c(SSLEngine sSLEngine, ByteBuffer byteBuffer) {
        if (sSLEngine.getSession().getPacketBufferSize() < byteBuffer.limit()) {
            return byteBuffer;
        }
        ByteBuffer byteBufferA = a(sSLEngine, byteBuffer);
        byteBuffer.flip();
        byteBufferA.put(byteBuffer);
        return byteBufferA;
    }

    private int a(SocketChannel socketChannel, SSLEngine sSLEngine) throws e, IOException {
        this.p.clear();
        int i = socketChannel.read(this.o);
        if (i < 0) {
            cn.jiguang.as.a.a().a(12);
            throw new e(-996, "read len < 0: " + i);
        }
        while (this.o.hasRemaining()) {
            try {
                this.o.flip();
                SSLEngineResult sSLEngineResultUnwrap = sSLEngine.unwrap(this.o, this.p);
                this.o.compact();
                int i2 = b$1.a[sSLEngineResultUnwrap.getStatus().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            this.o = c(sSLEngine, this.o);
                            return 0;
                        }
                        if (i2 != 4) {
                            cn.jiguang.as.a.a().a(11);
                            ik5.a("Invalid SSL status: ", sSLEngineResultUnwrap.getStatus());
                            return 0;
                        }
                        f.i("NioSSLSocketClient", "ssl connect need to close[" + this.h + ":" + this.i + "]");
                        return -1;
                    }
                    this.p = b(sSLEngine, this.p);
                }
            } catch (Throwable th) {
                f.i("NioSSLSocketClient", "recv data failed for unwrap net data, " + th);
                cn.jiguang.as.a.a().a(10);
                throw new SSLException("unwrap ssl net data failed: " + th.getMessage());
            }
        }
        return 0;
    }

    @Override // cn.jiguang.ag.a
    public synchronized int a(byte[] bArr) {
        try {
            if (bArr == null) {
                f.c("NioSSLSocketClient", "sendData failed, send data was null");
                return 103;
            }
            f.c("NioSSLSocketClient", "send data length:" + bArr.length);
            if (bArr.length < this.q) {
                return b(bArr) ? 0 : 103;
            }
            f.c("NioSSLSocketClient", "sendData failed, data length must less than " + this.q);
            return 6026;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // cn.jiguang.ag.a
    public synchronized int a(String str, int i) {
        super.a(str, i);
        int i2 = 3;
        try {
            if (!d()) {
                f.a("NioSSLSocketClient", "#unexcepted - create SSL failed");
                return -992;
            }
            f.a("NioSSLSocketClient", "tcp connecting...");
            this.b = SocketChannel.open();
            this.d = Selector.open();
            this.b.configureBlocking(false);
            this.b.connect(new InetSocketAddress(str, i));
            long jCurrentTimeMillis = System.currentTimeMillis();
            do {
                boolean zFinishConnect = this.b.finishConnect();
                boolean z = this.e;
                if (zFinishConnect) {
                    if (!z) {
                        f.c("NioSSLSocketClient", "has close channel when connected...");
                        return -991;
                    }
                    f.c("NioSSLSocketClient", "begin doHandShake");
                    boolean zA = a(this.b);
                    this.r = zA;
                    if (!zA) {
                        f.c("NioSSLSocketClient", "handShake failed");
                        cn.jiguang.as.a.a().a(3);
                        return -992;
                    }
                    this.o.clear();
                    f.c("NioSSLSocketClient", "tcp connected [" + str + ":" + i + "]");
                    return 0;
                }
                if (!z) {
                    f.c("NioSSLSocketClient", "has close channel when connect...");
                    return -991;
                }
                Thread.sleep(10L);
            } while (System.currentTimeMillis() - jCurrentTimeMillis <= 3000);
            close();
            cn.jiguang.as.a.a().a(2);
            return -994;
        } catch (Throwable th) {
            f.j("NioSSLSocketClient", "tcp connect has failed:" + th);
            cn.jiguang.as.a aVarA = cn.jiguang.as.a.a();
            if (!(th instanceof SocketTimeoutException)) {
                i2 = 4;
            }
            aVarA.a(i2);
            close();
            return th instanceof SocketTimeoutException ? -994 : -1000;
        }
    }

    private ByteBuffer a(ByteBuffer byteBuffer, int i) {
        return i > byteBuffer.capacity() ? ByteBuffer.allocate(i) : ByteBuffer.allocate(byteBuffer.capacity() * 2);
    }

    private ByteBuffer a(SSLEngine sSLEngine, ByteBuffer byteBuffer) {
        return a(byteBuffer, sSLEngine.getSession().getPacketBufferSize());
    }

    private boolean a(SocketChannel socketChannel) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.l.beginHandshake();
        SSLEngineResult$HandshakeStatus handshakeStatus = this.l.getHandshakeStatus();
        while (this.e) {
            if (System.currentTimeMillis() - jCurrentTimeMillis > 15000) {
                f.c("NioSSLSocketClient", "ssl hand shake time out");
                cn.jiguang.as.a.a().a(14);
                return false;
            }
            int i = b$1.b[handshakeStatus.ordinal()];
            if (i == 2) {
                handshakeStatus = e();
            } else if (i == 3) {
                if (socketChannel.read(this.o) > 0) {
                    f.c("NioSSLSocketClient", "NEED_UNWRAP read:" + this.o.toString());
                }
                this.o.flip();
                handshakeStatus = f();
            } else if (i == 4) {
                handshakeStatus = g();
                socketChannel.write(this.n);
                this.n.clear();
            } else if (i == 5) {
                socketChannel.configureBlocking(false);
                socketChannel.register(this.d, 1);
                return true;
            }
        }
        return false;
    }
}
