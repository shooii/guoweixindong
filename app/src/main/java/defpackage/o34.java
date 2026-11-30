package defpackage;

import android.content.Context;
import android.content.pm.PackageManager$NameNotFoundException;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.content.res.Resources$NotFoundException;
import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o34 extends nn {
    public final Context e;
    public un0 f;
    public AssetFileDescriptor g;
    public InputStream h;
    public long i;
    public boolean j;

    public o34(Context context) {
        super(false);
        this.e = context.getApplicationContext();
    }

    @Deprecated
    public static Uri buildRawResourceUri(int i) {
        return Uri.parse("rawresource:///" + i);
    }

    public static AssetFileDescriptor t(Context context, un0 un0Var) throws o34$a {
        Resources resourcesForApplication;
        int identifier;
        Uri uriNormalizeScheme = un0Var.a.normalizeScheme();
        if (TextUtils.equals("rawresource", uriNormalizeScheme.getScheme())) {
            resourcesForApplication = context.getResources();
            List<String> pathSegments = uriNormalizeScheme.getPathSegments();
            if (pathSegments.size() != 1) {
                throw new o34$a("rawresource:// URI must have exactly one path element, found " + pathSegments.size());
            }
            identifier = u(pathSegments.get(0));
        } else {
            if (!TextUtils.equals("android.resource", uriNormalizeScheme.getScheme())) {
                throw new o34$a("Unsupported URI scheme (" + uriNormalizeScheme.getScheme() + "). Only android.resource is supported.", null, 1004);
            }
            String strSubstring = (String) fw3.n(uriNormalizeScheme.getPath());
            if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            String packageName = TextUtils.isEmpty(uriNormalizeScheme.getHost()) ? context.getPackageName() : uriNormalizeScheme.getHost();
            if (packageName.equals(context.getPackageName())) {
                resourcesForApplication = context.getResources();
            } else {
                try {
                    resourcesForApplication = context.getPackageManager().getResourcesForApplication(packageName);
                } catch (PackageManager$NameNotFoundException e) {
                    throw new o34$a("Package in android.resource:// URI not found. Check http://g.co/dev/packagevisibility.", e, wt3.ERROR_CODE_IO_FILE_NOT_FOUND);
                }
            }
            if (strSubstring.matches("\\d+")) {
                identifier = u(strSubstring);
            } else {
                identifier = resourcesForApplication.getIdentifier(packageName + ":" + strSubstring, "raw", null);
                if (identifier == 0) {
                    throw new o34$a("Resource not found.", null, wt3.ERROR_CODE_IO_FILE_NOT_FOUND);
                }
            }
        }
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = resourcesForApplication.openRawResourceFd(identifier);
            if (assetFileDescriptorOpenRawResourceFd != null) {
                return assetFileDescriptorOpenRawResourceFd;
            }
            throw new o34$a("Resource is compressed: " + uriNormalizeScheme, null, 2000);
        } catch (Resources$NotFoundException e2) {
            throw new o34$a(null, e2, wt3.ERROR_CODE_IO_FILE_NOT_FOUND);
        }
    }

    public static int u(String str) throws o34$a {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            throw new o34$a("Resource identifier must be an integer.", null, 1004);
        }
    }

    @Override // defpackage.pn0
    public long a(un0 un0Var) throws o34$a {
        long size;
        this.f = un0Var;
        r(un0Var);
        AssetFileDescriptor assetFileDescriptorT = t(this.e, un0Var);
        this.g = assetFileDescriptorT;
        long length = assetFileDescriptorT.getLength();
        FileInputStream fileInputStream = new FileInputStream(this.g.getFileDescriptor());
        this.h = fileInputStream;
        if (length != -1) {
            try {
                if (un0Var.g > length) {
                    throw new o34$a(null, null, 2008);
                }
            } catch (o34$a e) {
                throw e;
            } catch (IOException e2) {
                throw new o34$a(null, e2, 2000);
            }
        }
        long startOffset = this.g.getStartOffset();
        long jSkip = fileInputStream.skip(un0Var.g + startOffset) - startOffset;
        if (jSkip != un0Var.g) {
            throw new o34$a(null, null, 2008);
        }
        if (length == -1) {
            FileChannel channel = fileInputStream.getChannel();
            if (channel.size() == 0) {
                this.i = -1L;
                size = -1;
            } else {
                size = channel.size() - channel.position();
                this.i = size;
                if (size < 0) {
                    throw new o34$a(null, null, 2008);
                }
            }
        } else {
            size = length - jSkip;
            this.i = size;
            if (size < 0) {
                throw new rn0(2008);
            }
        }
        long jMin = un0Var.h;
        if (jMin != -1) {
            if (size != -1) {
                jMin = Math.min(size, jMin);
            }
            this.i = jMin;
        }
        this.j = true;
        s(un0Var);
        long j = un0Var.h;
        return j != -1 ? j : this.i;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x000e */
    /* JADX WARN: Bottom block not found for handler: all -> 0x004e */
    @Override // defpackage.pn0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void close() {
        this.f = null;
        try {
            InputStream inputStream = this.h;
            if (inputStream != null) {
                inputStream.close();
            }
            this.h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = this.g;
                    if (assetFileDescriptor != null) {
                        assetFileDescriptor.close();
                    }
                    this.g = null;
                    if (this.j) {
                        this.j = false;
                        q();
                    }
                } catch (IOException e) {
                    throw new o34$a(null, e, 2000);
                }
            } catch (Throwable th) {
                this.g = null;
                if (this.j) {
                    this.j = false;
                    q();
                }
                throw th;
            }
        } catch (IOException e2) {
            throw new o34$a(null, e2, 2000);
        }
    }

    @Override // defpackage.pn0
    public Uri getUri() {
        un0 un0Var = this.f;
        if (un0Var != null) {
            return un0Var.a;
        }
        return null;
    }

    @Override // defpackage.ln0
    public int read(byte[] bArr, int i, int i2) throws o34$a {
        if (i2 == 0) {
            return 0;
        }
        long j = this.i;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new o34$a(null, e, 2000);
            }
        }
        int i3 = ((InputStream) f85.h(this.h)).read(bArr, i, i2);
        long j2 = this.i;
        if (i3 == -1) {
            if (j2 == -1) {
                return -1;
            }
            throw new o34$a("End of stream reached having not read sufficient data.", new EOFException(), 2000);
        }
        if (j2 != -1) {
            this.i = j2 - ((long) i3);
        }
        p(i3);
        return i3;
    }
}
