package cn.jiguang.ac;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;
import java.io.EOFException;
import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o {
    protected long a;
    protected SelectionKey b;

    public o(long j) throws IOException {
        this.a = j;
        SocketChannel socketChannelOpen = SocketChannel.open();
        try {
            Selector selectorOpen = Selector.open();
            try {
                socketChannelOpen.configureBlocking(false);
                this.b = socketChannelOpen.register(selectorOpen, 1);
                if (selectorOpen != null) {
                    selectorOpen.close();
                }
                socketChannelOpen.close();
            } catch (Throwable th) {
                if (selectorOpen != null) {
                    try {
                        selectorOpen.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (socketChannelOpen != null) {
                try {
                    socketChannelOpen.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    public void a(byte[] bArr) {
        SocketChannel socketChannel = (SocketChannel) this.b.channel();
        ByteBuffer[] byteBufferArr = {ByteBuffer.wrap(new byte[]{(byte) (bArr.length >>> 8), (byte) (bArr.length & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)}), ByteBuffer.wrap(bArr)};
        this.b.interestOps(4);
        int i = 0;
        while (true) {
            try {
                int length = bArr.length + 2;
                SelectionKey selectionKey = this.b;
                if (i >= length) {
                    if (selectionKey.isValid()) {
                        this.b.interestOps(0);
                        return;
                    }
                    return;
                } else if (selectionKey.isWritable()) {
                    long jWrite = socketChannel.write(byteBufferArr);
                    if (jWrite < 0) {
                        throw new EOFException();
                    }
                    i += (int) jWrite;
                    if (i < bArr.length + 2 && System.currentTimeMillis() > this.a) {
                        throw new SocketTimeoutException();
                    }
                } else {
                    a(this.b, this.a);
                }
            } catch (Throwable th) {
                if (this.b.isValid()) {
                    this.b.interestOps(0);
                }
                throw th;
            }
        }
    }

    public void b(SocketAddress socketAddress) {
        SocketChannel socketChannel = (SocketChannel) this.b.channel();
        if (socketChannel.connect(socketAddress)) {
            return;
        }
        this.b.interestOps(8);
        while (true) {
            try {
                boolean zFinishConnect = socketChannel.finishConnect();
                SelectionKey selectionKey = this.b;
                if (!zFinishConnect) {
                    if (!selectionKey.isConnectable()) {
                        a(this.b, this.a);
                    }
                }
            } finally {
                if (this.b.isValid()) {
                    this.b.interestOps(0);
                }
            }
        }
    }

    public void b() throws IOException {
        this.b.selector().close();
        this.b.channel().close();
    }

    public static void a(SelectionKey selectionKey, long j) throws IOException {
        int iSelectNow;
        long jCurrentTimeMillis = j - System.currentTimeMillis();
        if (jCurrentTimeMillis > 0) {
            iSelectNow = selectionKey.selector().select(jCurrentTimeMillis);
        } else {
            iSelectNow = jCurrentTimeMillis == 0 ? selectionKey.selector().selectNow() : 0;
        }
        if (iSelectNow == 0) {
            throw new SocketTimeoutException();
        }
    }

    public void a(SocketAddress socketAddress) throws IOException {
        ((SocketChannel) this.b.channel()).socket().bind(socketAddress);
    }

    public byte[] a() {
        byte[] bArrA = a(2);
        byte[] bArrA2 = a(((bArrA[0] & Command.INFO_MAX_PACKET_SIZE) << 8) + (bArrA[1] & Command.INFO_MAX_PACKET_SIZE));
        return bArrA2;
    }

    private byte[] a(int i) {
        SocketChannel socketChannel = (SocketChannel) this.b.channel();
        byte[] bArr = new byte[i];
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.b.interestOps(1);
        int i2 = 0;
        while (true) {
            SelectionKey selectionKey = this.b;
            if (i2 >= i) {
                if (selectionKey.isValid()) {
                    this.b.interestOps(0);
                }
                return bArr;
            }
            try {
                if (selectionKey.isReadable()) {
                    long j = socketChannel.read(byteBufferWrap);
                    if (j < 0) {
                        throw new EOFException();
                    }
                    i2 += (int) j;
                    if (i2 < i && System.currentTimeMillis() > this.a) {
                        throw new SocketTimeoutException();
                    }
                } else {
                    a(this.b, this.a);
                }
            } catch (Throwable th) {
                if (this.b.isValid()) {
                    this.b.interestOps(0);
                }
                throw th;
            }
        }
    }

    public static byte[] a(SocketAddress socketAddress, SocketAddress socketAddress2, byte[] bArr, long j) throws IOException {
        o oVar = new o(j);
        if (socketAddress != null) {
            try {
                oVar.a(socketAddress);
            } finally {
                oVar.b();
            }
        }
        oVar.b(socketAddress2);
        oVar.a(bArr);
        return oVar.a();
    }
}
