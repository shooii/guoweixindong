package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build$VERSION;
import defpackage.g11;
import defpackage.j81;
import defpackage.ny3;
import defpackage.oy3;
import defpackage.v01;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    public final AssetManager a;
    public final Executor b;
    public final c$c c;
    public final File e;
    public final String f;
    public final String g;
    public final String h;
    public g11[] j;
    public byte[] k;
    public boolean i = false;
    public final byte[] d = d();

    public b(AssetManager assetManager, Executor executor, c$c c_c, String str, String str2, String str3, File file) {
        this.a = assetManager;
        this.b = executor;
        this.c = c_c;
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.e = file;
    }

    public static /* synthetic */ void a(b bVar, int i, Object obj) {
        bVar.c.a(i, obj);
    }

    public static byte[] d() {
        int i = Build$VERSION.SDK_INT;
        if (i >= 31) {
            return oy3.a;
        }
        if (i == 29 || i == 30) {
            return oy3.b;
        }
        return null;
    }

    public static boolean j() {
        return Build$VERSION.SDK_INT >= 31;
    }

    public final b b(g11[] g11VarArr, byte[] bArr) {
        try {
            InputStream inputStreamG = g(this.a, this.h);
            if (inputStreamG == null) {
                if (inputStreamG != null) {
                    inputStreamG.close();
                }
                return null;
            }
            try {
                this.j = ny3.r(inputStreamG, ny3.p(inputStreamG, ny3.b), bArr, g11VarArr);
                inputStreamG.close();
                return this;
            } catch (Throwable th) {
                try {
                    inputStreamG.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e) {
            this.c.a(9, e);
        } catch (IOException e2) {
            this.c.a(7, e2);
        } catch (IllegalStateException e3) {
            this.j = null;
            this.c.a(8, e3);
        }
    }

    public final void c() {
        if (this.i) {
            return;
        }
        uk5.a("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
    }

    public boolean e() {
        if (this.d == null) {
            k(3, Integer.valueOf(Build$VERSION.SDK_INT));
            return false;
        }
        boolean zExists = this.e.exists();
        File file = this.e;
        if (!zExists) {
            try {
                if (!file.createNewFile()) {
                    k(4, null);
                    return false;
                }
            } catch (IOException unused) {
                k(4, null);
                return false;
            }
        } else if (!file.canWrite()) {
            k(4, null);
            return false;
        }
        this.i = true;
        return true;
    }

    public final InputStream f(AssetManager assetManager) {
        try {
            return g(assetManager, this.g);
        } catch (FileNotFoundException e) {
            this.c.a(6, e);
            return null;
        } catch (IOException e2) {
            this.c.a(7, e2);
            return null;
        }
    }

    public final InputStream g(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.c.b(5, null);
            }
            return null;
        }
    }

    public b h() {
        b bVarB;
        c();
        if (this.d != null) {
            InputStream inputStreamF = f(this.a);
            if (inputStreamF != null) {
                this.j = i(inputStreamF);
            }
            g11[] g11VarArr = this.j;
            if (g11VarArr != null && j() && (bVarB = b(g11VarArr, this.d)) != null) {
                return bVarB;
            }
        }
        return this;
    }

    public final g11[] i(InputStream inputStream) {
        try {
            try {
                try {
                    g11[] g11VarArrX = ny3.x(inputStream, ny3.p(inputStream, ny3.a), this.f);
                    try {
                        inputStream.close();
                        return g11VarArrX;
                    } catch (IOException e) {
                        this.c.a(7, e);
                        return g11VarArrX;
                    }
                } catch (IllegalStateException e2) {
                    this.c.a(8, e2);
                    try {
                        inputStream.close();
                    } catch (IOException e3) {
                        this.c.a(7, e3);
                    }
                    return null;
                }
            } catch (IOException e4) {
                this.c.a(7, e4);
                inputStream.close();
                return null;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (IOException e5) {
                this.c.a(7, e5);
            }
            throw th;
        }
    }

    public final void k(int i, Object obj) {
        this.b.execute(new v01(this, i, obj));
    }

    public b l() {
        g11[] g11VarArr = this.j;
        byte[] bArr = this.d;
        if (g11VarArr != null && bArr != null) {
            c();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ny3.F(byteArrayOutputStream, bArr);
                    if (!ny3.C(byteArrayOutputStream, bArr, g11VarArr)) {
                        this.c.a(5, null);
                        this.j = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.k = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.j = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                this.c.a(7, e);
            } catch (IllegalStateException e2) {
                this.c.a(8, e2);
            }
        }
        return this;
    }

    public boolean m() {
        byte[] bArr = this.k;
        if (bArr == null) {
            return false;
        }
        c();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.e);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                j81.l(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                k(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                this.k = null;
                                this.j = null;
                                return true;
                            } catch (Throwable th) {
                                if (fileLockTryLock != null) {
                                    try {
                                        fileLockTryLock.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                    throw th7;
                }
            } catch (FileNotFoundException e) {
                k(6, e);
                this.k = null;
                this.j = null;
                return false;
            } catch (IOException e2) {
                k(7, e2);
                this.k = null;
                this.j = null;
                return false;
            }
        } catch (Throwable th9) {
            this.k = null;
            this.j = null;
            throw th9;
        }
    }
}
