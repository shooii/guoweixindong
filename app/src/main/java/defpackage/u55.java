package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class u55 extends nn {
    public final int e;
    public final byte[] f;
    public final DatagramPacket g;
    public Uri h;
    public DatagramSocket i;
    public MulticastSocket j;
    public InetAddress k;
    public boolean l;
    public int m;

    public u55(int i, int i2) {
        super(true);
        this.e = i2;
        byte[] bArr = new byte[i];
        this.f = bArr;
        this.g = new DatagramPacket(bArr, 0, i);
    }

    @Override // defpackage.pn0
    public long a(un0 un0Var) throws u55$a {
        DatagramSocket datagramSocket;
        Uri uri = un0Var.a;
        this.h = uri;
        String str = (String) fw3.n(uri.getHost());
        int port = this.h.getPort();
        r(un0Var);
        try {
            this.k = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.k, port);
            if (this.k.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.j = multicastSocket;
                multicastSocket.joinGroup(this.k);
                datagramSocket = this.j;
                this.i = datagramSocket;
            } else {
                DatagramSocket datagramSocket2 = new DatagramSocket(inetSocketAddress);
                this.i = datagramSocket2;
                datagramSocket = datagramSocket2;
            }
            datagramSocket.setSoTimeout(this.e);
            this.l = true;
            s(un0Var);
            return -1L;
        } catch (IOException e) {
            throw new u55$a(e, 2001);
        } catch (SecurityException e2) {
            throw new u55$a(e2, wt3.ERROR_CODE_IO_NO_PERMISSION);
        }
    }

    @Override // defpackage.pn0
    public void close() {
        this.h = null;
        MulticastSocket multicastSocket = this.j;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) fw3.n(this.k));
            } catch (IOException unused) {
            }
            this.j = null;
        }
        DatagramSocket datagramSocket = this.i;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.i = null;
        }
        this.k = null;
        this.m = 0;
        if (this.l) {
            this.l = false;
            q();
        }
    }

    @Override // defpackage.pn0
    public Uri getUri() {
        return this.h;
    }

    @Override // defpackage.ln0
    public int read(byte[] bArr, int i, int i2) throws u55$a {
        if (i2 == 0) {
            return 0;
        }
        if (this.m == 0) {
            try {
                ((DatagramSocket) fw3.n(this.i)).receive(this.g);
                int length = this.g.getLength();
                this.m = length;
                p(length);
            } catch (SocketTimeoutException e) {
                throw new u55$a(e, 2002);
            } catch (IOException e2) {
                throw new u55$a(e2, 2001);
            }
        }
        int length2 = this.g.getLength();
        int i3 = this.m;
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.f, length2 - i3, bArr, i, iMin);
        this.m -= iMin;
        return iMin;
    }

    public u55(int i) {
        this(i, 8000);
    }

    public u55() {
        this(2000);
    }
}
