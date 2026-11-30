package cn.jiguang.af;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    public int a;
    public int b;
    public int c;
    public byte d;
    public long e;
    public int f;
    public long g;
    private boolean h;

    public c(boolean z, byte[] bArr) {
        try {
            this.h = z;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            this.a = byteBufferWrap.getShort() & Short.MAX_VALUE;
            this.b = byteBufferWrap.get();
            this.c = byteBufferWrap.get();
            this.d = byteBufferWrap.get();
            byteBufferWrap.get();
            byteBufferWrap.getInt();
            this.e = byteBufferWrap.getShort();
            if (z) {
                this.f = byteBufferWrap.getInt();
            }
            this.g = byteBufferWrap.getLong();
        } catch (Throwable unused) {
        }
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
        sb.append(this.e);
        if (this.h) {
            str = ", sid:" + this.f;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(", juid:");
        sb.append(this.g);
        return sb.toString();
    }
}
