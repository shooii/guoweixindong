package com.amap.api.col.s;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dd$a {
    final /* synthetic */ dd a;
    private final dd$c b;
    private final boolean[] c;
    private boolean d;
    private boolean e;

    private dd$a(dd ddVar, dd$c dd_c) {
        this.a = ddVar;
        this.b = dd_c;
        this.c = dd$c.e(dd_c) ? null : new boolean[dd.f(ddVar)];
    }

    public final OutputStream a() throws IOException {
        FileOutputStream fileOutputStream;
        dd$a$a dd_a_a;
        int iF = dd.f(this.a);
        dd ddVar = this.a;
        if (iF <= 0) {
            wk5.a("Expected index 0 to be greater than 0 and less than the maximum value count of ", dd.f(ddVar));
            return null;
        }
        synchronized (ddVar) {
            try {
                if (dd$c.b(this.b) != this) {
                    throw new IllegalStateException();
                }
                if (!dd$c.e(this.b)) {
                    this.c[0] = true;
                }
                File fileB = this.b.b(0);
                try {
                    fileOutputStream = new FileOutputStream(fileB);
                } catch (FileNotFoundException unused) {
                    dd.g(this.a).mkdirs();
                    try {
                        fileOutputStream = new FileOutputStream(fileB);
                    } catch (FileNotFoundException unused2) {
                        return dd.d();
                    }
                }
                dd_a_a = new dd$a$a(this, fileOutputStream, (byte) 0);
            } catch (Throwable th) {
                throw th;
            }
        }
        return dd_a_a;
    }

    public final void b() throws IOException {
        boolean z = this.d;
        dd ddVar = this.a;
        if (z) {
            dd.a(ddVar, this, false);
            this.a.c(dd$c.d(this.b));
        } else {
            dd.a(ddVar, this, true);
        }
        this.e = true;
    }

    public final void c() throws IOException {
        dd.a(this.a, this, false);
    }

    public static /* synthetic */ boolean c(dd$a dd_a) {
        dd_a.d = true;
        return true;
    }

    public /* synthetic */ dd$a(dd ddVar, dd$c dd_c, byte b) {
        this(ddVar, dd_c);
    }

    public static /* synthetic */ boolean[] b(dd$a dd_a) {
        return dd_a.c;
    }

    public static /* synthetic */ dd$c a(dd$a dd_a) {
        return dd_a.b;
    }
}
