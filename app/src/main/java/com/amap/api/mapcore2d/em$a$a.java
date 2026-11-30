package com.amap.api.mapcore2d;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class em$a$a extends FilterOutputStream {
    final /* synthetic */ em$a a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private em$a$a(em$a em_a, OutputStream outputStream) {
        super(outputStream);
        this.a = em_a;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            ((FilterOutputStream) this).out.close();
        } catch (IOException unused) {
            em$a.a(this.a, true);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public void flush() {
        try {
            ((FilterOutputStream) this).out.flush();
        } catch (IOException unused) {
            em$a.a(this.a, true);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) {
        try {
            ((FilterOutputStream) this).out.write(i);
        } catch (IOException unused) {
            em$a.a(this.a, true);
        }
    }

    public /* synthetic */ em$a$a(em$a em_a, OutputStream outputStream, em$1 em_1) {
        this(em_a, outputStream);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        try {
            ((FilterOutputStream) this).out.write(bArr, i, i2);
        } catch (IOException unused) {
            em$a.a(this.a, true);
        }
    }
}
