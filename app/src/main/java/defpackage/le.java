package defpackage;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class le extends nn {
    public final AssetManager e;
    public Uri f;
    public InputStream g;
    public long h;
    public boolean i;

    public le(Context context) {
        super(false);
        this.e = context.getAssets();
    }

    @Override // defpackage.pn0
    public long a(un0 un0Var) throws le$a {
        try {
            Uri uri = un0Var.a;
            this.f = uri;
            String strSubstring = (String) fw3.n(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            r(un0Var);
            InputStream inputStreamOpen = this.e.open(strSubstring, 1);
            this.g = inputStreamOpen;
            if (inputStreamOpen.skip(un0Var.g) < un0Var.g) {
                throw new le$a(null, 2008);
            }
            long j = un0Var.h;
            if (j != -1) {
                this.h = j;
            } else {
                long jAvailable = this.g.available();
                this.h = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.h = -1L;
                }
            }
            this.i = true;
            s(un0Var);
            return this.h;
        } catch (le$a e) {
            throw e;
        } catch (IOException e2) {
            throw new le$a(e2, e2 instanceof FileNotFoundException ? wt3.ERROR_CODE_IO_FILE_NOT_FOUND : 2000);
        }
    }

    @Override // defpackage.pn0
    public void close() {
        this.f = null;
        try {
            try {
                InputStream inputStream = this.g;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.g = null;
                if (this.i) {
                    this.i = false;
                    q();
                }
            } catch (IOException e) {
                throw new le$a(e, 2000);
            }
        } catch (Throwable th) {
            this.g = null;
            if (this.i) {
                this.i = false;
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
    public int read(byte[] bArr, int i, int i2) throws le$a {
        if (i2 == 0) {
            return 0;
        }
        long j = this.h;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new le$a(e, 2000);
            }
        }
        int i3 = ((InputStream) f85.h(this.g)).read(bArr, i, i2);
        if (i3 == -1) {
            return -1;
        }
        long j2 = this.h;
        if (j2 != -1) {
            this.h = j2 - ((long) i3);
        }
        p(i3);
        return i3;
    }
}
