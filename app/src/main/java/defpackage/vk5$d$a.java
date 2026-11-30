package defpackage;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class vk5$d$a extends FilterOutputStream {
    public final /* synthetic */ vk5$d a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk5$d$a(vk5$d vk5_d, OutputStream outputStream) {
        super(outputStream);
        this.a = vk5_d;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            ((FilterOutputStream) this).out.close();
        } catch (IOException unused) {
            vk5$d.f(this.a);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public final void flush() {
        try {
            ((FilterOutputStream) this).out.flush();
        } catch (IOException unused) {
            vk5$d.f(this.a);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) {
        try {
            ((FilterOutputStream) this).out.write(i);
        } catch (IOException unused) {
            vk5$d.f(this.a);
        }
    }

    public /* synthetic */ vk5$d$a(vk5$d vk5_d, OutputStream outputStream, byte b) {
        this(vk5_d, outputStream);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        try {
            ((FilterOutputStream) this).out.write(bArr, i, i2);
        } catch (IOException unused) {
            vk5$d.f(this.a);
        }
    }
}
