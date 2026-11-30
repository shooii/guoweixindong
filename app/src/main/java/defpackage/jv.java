package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jv implements on0 {
    public final hv a;
    public final long b;
    public final int c;
    public un0 d;
    public long e;
    public File f;
    public OutputStream g;
    public long h;
    public long i;
    public g84 j;

    public jv(hv hvVar, long j, int i) {
        fw3.t(j > 0 || j == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j != -1 && j < PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) {
            nn2.h("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.a = (hv) fw3.n(hvVar);
        this.b = j == -1 ? Long.MAX_VALUE : j;
        this.c = i;
    }

    @Override // defpackage.on0
    public void a(un0 un0Var) throws jv$a {
        fw3.n(un0Var.i);
        if (un0Var.h == -1 && un0Var.d(2)) {
            this.d = null;
            return;
        }
        this.d = un0Var;
        this.e = un0Var.d(4) ? this.b : Long.MAX_VALUE;
        this.i = 0L;
        try {
            c(un0Var);
        } catch (IOException e) {
            throw new jv$a(e);
        }
    }

    public final void b() {
        OutputStream outputStream = this.g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            f85.l(this.g);
            this.g = null;
            File file = (File) f85.h(this.f);
            this.f = null;
            this.a.g(file, this.h);
        } catch (Throwable th) {
            f85.l(this.g);
            this.g = null;
            File file2 = (File) f85.h(this.f);
            this.f = null;
            file2.delete();
            throw th;
        }
    }

    public final void c(un0 un0Var) {
        long j = un0Var.h;
        this.f = this.a.a((String) f85.h(un0Var.i), un0Var.g + this.i, j != -1 ? Math.min(j - this.i, this.e) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f);
        if (this.c > 0) {
            g84 g84Var = this.j;
            if (g84Var == null) {
                this.j = new g84(fileOutputStream, this.c);
            } else {
                g84Var.a(fileOutputStream);
            }
            this.g = this.j;
        } else {
            this.g = fileOutputStream;
        }
        this.h = 0L;
    }

    @Override // defpackage.on0
    public void close() throws jv$a {
        if (this.d == null) {
            return;
        }
        try {
            b();
        } catch (IOException e) {
            throw new jv$a(e);
        }
    }

    @Override // defpackage.on0
    public void write(byte[] bArr, int i, int i2) throws jv$a {
        un0 un0Var = this.d;
        if (un0Var == null) {
            return;
        }
        int i3 = 0;
        while (i3 < i2) {
            try {
                if (this.h == this.e) {
                    b();
                    c(un0Var);
                }
                int iMin = (int) Math.min(i2 - i3, this.e - this.h);
                ((OutputStream) f85.h(this.g)).write(bArr, i + i3, iMin);
                i3 += iMin;
                long j = iMin;
                this.h += j;
                this.i += j;
            } catch (IOException e) {
                throw new jv$a(e);
            }
        }
    }
}
