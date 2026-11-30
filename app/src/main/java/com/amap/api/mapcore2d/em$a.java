package com.amap.api.mapcore2d;

import defpackage.to5;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class em$a {
    final /* synthetic */ em a;
    private final em$c b;
    private final boolean[] c;
    private boolean d;
    private boolean e;

    private em$a(em emVar, em$c em_c) {
        this.a = emVar;
        this.b = em_c;
        this.c = em$c.d(em_c) ? null : new boolean[em.e(emVar)];
    }

    public OutputStream a(int i) throws IOException {
        FileOutputStream fileOutputStream;
        em$a$a em_a_a;
        if (i < 0 || i >= em.e(this.a)) {
            to5.a("Expected index ", i, " to be greater than 0 and less than the maximum value count of ", em.e(this.a));
            return null;
        }
        synchronized (this.a) {
            try {
                if (em$c.a(this.b) != this) {
                    throw new IllegalStateException();
                }
                if (!em$c.d(this.b)) {
                    this.c[i] = true;
                }
                File fileB = this.b.b(i);
                try {
                    fileOutputStream = new FileOutputStream(fileB);
                } catch (FileNotFoundException unused) {
                    em.f(this.a).mkdirs();
                    try {
                        fileOutputStream = new FileOutputStream(fileB);
                    } catch (FileNotFoundException unused2) {
                        return em.f();
                    }
                }
                em_a_a = new em$a$a(this, fileOutputStream, null);
            } catch (Throwable th) {
                throw th;
            }
        }
        return em_a_a;
    }

    public void b() throws IOException {
        em.a(this.a, this, false);
    }

    public static /* synthetic */ boolean[] b(em$a em_a) {
        return em_a.c;
    }

    public /* synthetic */ em$a(em emVar, em$c em_c, em$1 em_1) {
        this(emVar, em_c);
    }

    public static /* synthetic */ boolean a(em$a em_a, boolean z) {
        em_a.d = z;
        return z;
    }

    public static /* synthetic */ em$c a(em$a em_a) {
        return em_a.b;
    }

    public void a() throws IOException {
        boolean z = this.d;
        em emVar = this.a;
        if (z) {
            em.a(emVar, this, false);
            this.a.c(em$c.c(this.b));
        } else {
            em.a(emVar, this, true);
        }
        this.e = true;
    }
}
