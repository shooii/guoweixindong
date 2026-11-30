package cn.jiguang.at;

import cn.jiguang.api.utils.ProtocolUtil;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    int a;
    int b;
    int c;
    Long d;
    int e;
    long f;
    private boolean g;

    public c(boolean z, byte[] bArr) {
        this.g = z;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.a = byteBufferWrap.getShort() & Short.MAX_VALUE;
        this.b = byteBufferWrap.get();
        this.c = byteBufferWrap.get();
        Long lValueOf = Long.valueOf(byteBufferWrap.getLong());
        this.d = lValueOf;
        this.d = Long.valueOf(lValueOf.longValue() & 65535);
        if (z) {
            this.e = byteBufferWrap.getInt();
        }
        this.f = byteBufferWrap.getLong();
    }

    public int a() {
        return this.c;
    }

    public Long b() {
        return this.d;
    }

    public long c() {
        return this.f;
    }

    public int d() {
        return this.e;
    }

    public int e() {
        return this.b;
    }

    public byte[] f() {
        if (this.a == 0) {
            uk5.a("The head is not initialized yet.");
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
        byteBufferAllocate.putShort((short) this.a);
        byteBufferAllocate.put((byte) this.b);
        byteBufferAllocate.put((byte) this.c);
        byteBufferAllocate.putLong(this.d.longValue());
        if (this.g) {
            byteBufferAllocate.putInt(this.e);
        }
        byteBufferAllocate.putLong(this.f);
        byteBufferAllocate.flip();
        return ProtocolUtil.getBytesConsumed(byteBufferAllocate);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[JHead] - len:");
        sb.append(this.a);
        sb.append(", version:");
        sb.append(this.b);
        sb.append(", command:");
        sb.append(this.c);
        sb.append(", rid:");
        sb.append(this.d);
        if (this.g) {
            str = ", sid:" + this.e;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(", juid:");
        sb.append(this.f);
        return sb.toString();
    }

    public void a(int i) {
        this.a = i;
    }

    public void b(int i) {
        this.e = i;
    }

    public void a(long j) {
        this.f = j;
    }

    public c(boolean z, int i, int i2, long j) {
        this(z, 0, i, i2, j, 0, 0L);
    }

    public c(boolean z, int i, int i2, int i3, long j, int i4, long j2) {
        this.g = z;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = Long.valueOf(j);
        this.e = i4;
        this.f = j2;
    }
}
