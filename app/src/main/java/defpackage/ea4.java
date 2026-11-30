package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ea4 implements ds4, ex0 {
    public final Context a;
    public final String b;
    public final File c;
    public final Callable d;
    public final int e;
    public final ds4 f;
    public wn0 g;
    public boolean h;

    public ea4(Context context, String str, File file, Callable callable, int i, ds4 ds4Var) {
        this.a = context;
        this.b = str;
        this.c = file;
        this.d = callable;
        this.e = i;
        this.f = ds4Var;
    }

    @Override // defpackage.ex0
    public ds4 a() {
        return this.f;
    }

    public final void b(File file, boolean z) throws IOException {
        ReadableByteChannel readableByteChannelNewChannel;
        if (this.b != null) {
            readableByteChannelNewChannel = Channels.newChannel(this.a.getAssets().open(this.b));
        } else if (this.c != null) {
            readableByteChannelNewChannel = new FileInputStream(this.c).getChannel();
        } else {
            Callable callable = this.d;
            if (callable == null) {
                uk5.a("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
                return;
            } else {
                try {
                    readableByteChannelNewChannel = Channels.newChannel((InputStream) callable.call());
                } catch (Exception e) {
                    throw new IOException("inputStreamCallable exception on call", e);
                }
            }
        }
        File fileCreateTempFile = File.createTempFile("room-copy-helper", ".tmp", this.a.getCacheDir());
        fileCreateTempFile.deleteOnExit();
        mp1.a(readableByteChannelNewChannel, new FileOutputStream(fileCreateTempFile).getChannel());
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            ii5.a("Failed to create directories for ", file.getAbsolutePath());
            return;
        }
        e(fileCreateTempFile, z);
        if (fileCreateTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + fileCreateTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    @Override // defpackage.ds4, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f.close();
        this.h = false;
    }

    public final void e(File file, boolean z) {
        wn0 wn0Var = this.g;
        if (wn0Var != null) {
            wn0Var.getClass();
        }
    }

    @Override // defpackage.ds4
    public String getDatabaseName() {
        return this.f.getDatabaseName();
    }

    @Override // defpackage.ds4
    public synchronized cs4 getWritableDatabase() {
        try {
            if (!this.h) {
                j(true);
                this.h = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f.getWritableDatabase();
    }

    public void i(wn0 wn0Var) {
        this.g = wn0Var;
    }

    public final void j(boolean z) {
        String databaseName = getDatabaseName();
        File databasePath = this.a.getDatabasePath(databaseName);
        wn0 wn0Var = this.g;
        xk0 xk0Var = new xk0(databaseName, this.a.getFilesDir(), wn0Var == null || wn0Var.l);
        try {
            xk0Var.b();
            if (!databasePath.exists()) {
                try {
                    b(databasePath, z);
                    xk0Var.c();
                    return;
                } catch (IOException e) {
                    throw new RuntimeException("Unable to copy database file.", e);
                }
            }
            if (this.g == null) {
                xk0Var.c();
                return;
            }
            try {
                int iC = wm0.c(databasePath);
                int i = this.e;
                if (iC == i) {
                    xk0Var.c();
                    return;
                }
                if (this.g.a(iC, i)) {
                    xk0Var.c();
                    return;
                }
                if (this.a.deleteDatabase(databaseName)) {
                    try {
                        b(databasePath, z);
                    } catch (IOException e2) {
                        Log.w("ROOM", "Unable to copy database file.", e2);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                xk0Var.c();
                return;
            } catch (IOException e3) {
                Log.w("ROOM", "Unable to read database version.", e3);
                xk0Var.c();
                return;
            }
        } catch (Throwable th) {
            xk0Var.c();
            throw th;
        }
        xk0Var.c();
        throw th;
    }

    @Override // defpackage.ds4
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.f.setWriteAheadLoggingEnabled(z);
    }
}
