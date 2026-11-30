package cn.jiguang.ac;

import com.bluetrum.devicemanager.cmd.Command;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private ByteBuffer a;
    private int b = -1;
    private int c = -1;

    public b(byte[] bArr) {
        this.a = ByteBuffer.wrap(bArr);
    }

    private void c(int i) {
        if (i <= b()) {
            return;
        }
        sk5.a("end of input");
    }

    public void a(int i) {
        if (i > this.a.capacity() - this.a.position()) {
            xm5.a("cannot set active region past end of input");
        } else {
            ByteBuffer byteBuffer = this.a;
            byteBuffer.limit(byteBuffer.position() + i);
        }
    }

    public void b(int i) {
        if (i >= this.a.capacity()) {
            xm5.a("cannot jump past end of input");
            return;
        }
        this.a.position(i);
        ByteBuffer byteBuffer = this.a;
        byteBuffer.limit(byteBuffer.capacity());
    }

    public void d() {
        this.b = this.a.position();
        this.c = this.a.limit();
    }

    public void e() {
        int i = this.b;
        if (i < 0) {
            uk5.a("no previous state");
            return;
        }
        this.a.position(i);
        this.a.limit(this.c);
        this.b = -1;
        this.c = -1;
    }

    public int f() {
        c(1);
        return this.a.get() & Command.INFO_MAX_PACKET_SIZE;
    }

    public int g() {
        c(2);
        return this.a.getShort() & 65535;
    }

    public long h() {
        c(4);
        return ((long) this.a.getInt()) & 4294967295L;
    }

    public void c() {
        ByteBuffer byteBuffer = this.a;
        byteBuffer.limit(byteBuffer.capacity());
    }

    public int b() {
        return this.a.remaining();
    }

    public int a() {
        return this.a.position();
    }

    public void a(byte[] bArr, int i, int i2) {
        c(i2);
        this.a.get(bArr, i, i2);
    }
}
