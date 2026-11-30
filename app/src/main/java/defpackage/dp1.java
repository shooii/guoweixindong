package defpackage;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dp1 extends nn {
    public RandomAccessFile e;
    public Uri f;
    public long g;
    public boolean h;

    public dp1() {
        super(false);
    }

    public static RandomAccessFile t(Uri uri) throws dp1$b {
        int i = wt3.ERROR_CODE_IO_NO_PERMISSION;
        try {
            return new RandomAccessFile((String) fw3.n(uri.getPath()), "r");
        } catch (FileNotFoundException e) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new dp1$b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e, 1004);
            }
            if (!(e.getCause() instanceof ErrnoException) || ((ErrnoException) e.getCause()).errno != OsConstants.EACCES) {
                i = wt3.ERROR_CODE_IO_FILE_NOT_FOUND;
            }
            throw new dp1$b(e, i);
        } catch (SecurityException e2) {
            throw new dp1$b(e2, wt3.ERROR_CODE_IO_NO_PERMISSION);
        } catch (RuntimeException e3) {
            throw new dp1$b(e3, 2000);
        }
    }

    @Override // defpackage.pn0
    public long a(un0 un0Var) throws dp1$b {
        Uri uri = un0Var.a;
        this.f = uri;
        r(un0Var);
        RandomAccessFile randomAccessFileT = t(uri);
        this.e = randomAccessFileT;
        try {
            randomAccessFileT.seek(un0Var.g);
            long length = un0Var.h;
            if (length == -1) {
                length = this.e.length() - un0Var.g;
            }
            this.g = length;
            if (length < 0) {
                throw new dp1$b(null, null, 2008);
            }
            this.h = true;
            s(un0Var);
            return this.g;
        } catch (IOException e) {
            throw new dp1$b(e, 2000);
        }
    }

    @Override // defpackage.pn0
    public void close() {
        this.f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
                this.e = null;
                if (this.h) {
                    this.h = false;
                    q();
                }
            } catch (IOException e) {
                throw new dp1$b(e, 2000);
            }
        } catch (Throwable th) {
            this.e = null;
            if (this.h) {
                this.h = false;
                q();
            }
            throw th;
        }
    }

    @Override // defpackage.pn0
    public Uri getUri() {
        return this.f;
    }

    @Override // defpackage.ln0
    public int read(byte[] bArr, int i, int i2) throws dp1$b {
        if (i2 == 0) {
            return 0;
        }
        if (this.g == 0) {
            return -1;
        }
        try {
            int i3 = ((RandomAccessFile) f85.h(this.e)).read(bArr, i, (int) Math.min(this.g, i2));
            if (i3 > 0) {
                this.g -= (long) i3;
                p(i3);
            }
            return i3;
        } catch (IOException e) {
            throw new dp1$b(e, 2000);
        }
    }
}
