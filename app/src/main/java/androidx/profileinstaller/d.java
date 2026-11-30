package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager$NameNotFoundException;
import android.content.res.AssetFileDescriptor;
import android.os.Build$VERSION;
import com.iflytek.sparkchain.utils.DataUtil;
import defpackage.s64;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class d {
    public static final s64 a = s64.r();
    public static final Object b = new Object();
    public static d$c c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build$VERSION.SDK_INT >= 33 ? d$a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static d$c b(int i, boolean z, boolean z2, boolean z3) {
        d$c d_c = new d$c(i, z, z2, z3);
        c = d_c;
        a.o(d_c);
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x002b  */
    /* JADX WARN: Code duplicated, block: B:21:0x002d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0046 A[Catch: all -> 0x0012, TryCatch #1 {, blocks: (B:9:0x000c, B:11:0x0010, B:16:0x0019, B:22:0x002e, B:33:0x0040, B:35:0x0046, B:36:0x004c, B:38:0x004e, B:44:0x0071, B:50:0x0094, B:51:0x0098, B:53:0x00a9, B:62:0x00ba, B:64:0x00c0, B:79:0x00dc, B:82:0x00e2, B:85:0x00e9, B:87:0x00f2, B:92:0x00fe, B:93:0x0102, B:89:0x00f8, B:56:0x00b0, B:57:0x00b4, B:95:0x0104, B:96:0x010a, B:31:0x003e, B:30:0x003b), top: B:102:0x000c, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x004e A[Catch: all -> 0x0012, TryCatch #1 {, blocks: (B:9:0x000c, B:11:0x0010, B:16:0x0019, B:22:0x002e, B:33:0x0040, B:35:0x0046, B:36:0x004c, B:38:0x004e, B:44:0x0071, B:50:0x0094, B:51:0x0098, B:53:0x00a9, B:62:0x00ba, B:64:0x00c0, B:79:0x00dc, B:82:0x00e2, B:85:0x00e9, B:87:0x00f2, B:92:0x00fe, B:93:0x0102, B:89:0x00f8, B:56:0x00b0, B:57:0x00b4, B:95:0x0104, B:96:0x010a, B:31:0x003e, B:30:0x003b), top: B:102:0x000c, inners: #2, #5 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2  */
    public static d$c c(Context context, boolean z) {
        int i;
        boolean z2;
        File file;
        boolean z3;
        File file2;
        long length;
        boolean z4;
        File file3;
        d$b d_bA;
        d$b d_b;
        int i2;
        AssetFileDescriptor assetFileDescriptorOpenFd;
        d$c d_c;
        if (!z && (d_c = c) != null) {
            return d_c;
        }
        synchronized (b) {
            if (z) {
                i = 0;
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                if (assetFileDescriptorOpenFd.getLength() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                assetFileDescriptorOpenFd.close();
                if (Build$VERSION.SDK_INT == 30) {
                    return b(262144, false, false, z2);
                }
                file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length2 = file.length();
                if (file.exists()) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                length = file2.length();
                if (file2.exists()) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                long jA = a(context);
                file3 = new File(context.getFilesDir(), "profileInstalled");
                if (file3.exists()) {
                    d_bA = d$b.a(file3);
                } else {
                    d_bA = null;
                }
                if (d_bA == null) {
                    if (!z2) {
                        i = 327680;
                    } else if (z3) {
                        i = 1;
                    } else if (z4) {
                        i = 2;
                    }
                } else if (!z2) {
                    i = 327680;
                } else if (z3) {
                    i = 1;
                } else if (z4) {
                    i = 2;
                }
                if (z) {
                    i = 2;
                }
                if (d_bA != null) {
                    i = 3;
                }
                int i3 = i;
                d_b = new d$b(1, i3, jA, length);
                if (d_bA != null) {
                    d_b.b(file3);
                } else {
                    d_b.b(file3);
                }
                return b(i3, z3, z4, z2);
            }
            d$c d_c2 = c;
            if (d_c2 != null) {
                return d_c2;
            }
            i = 0;
            try {
                assetFileDescriptorOpenFd = context.getAssets().openFd("dexopt/baseline.prof");
                try {
                    if (assetFileDescriptorOpenFd.getLength() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    assetFileDescriptorOpenFd.close();
                } catch (Throwable th) {
                    if (assetFileDescriptorOpenFd == null) {
                        throw th;
                    }
                    try {
                        assetFileDescriptorOpenFd.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (IOException unused) {
                z2 = false;
            }
            if (Build$VERSION.SDK_INT == 30) {
                return b(262144, false, false, z2);
            }
            file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
            long length3 = file.length();
            if (file.exists() || length3 <= 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
            length = file2.length();
            if (file2.exists() || length <= 0) {
                z4 = false;
            } else {
                z4 = true;
            }
            try {
                long jA2 = a(context);
                file3 = new File(context.getFilesDir(), "profileInstalled");
                if (file3.exists()) {
                    try {
                        d_bA = d$b.a(file3);
                    } catch (IOException unused2) {
                        return b(131072, z3, z4, z2);
                    }
                } else {
                    d_bA = null;
                }
                if (d_bA == null && d_bA.c == jA2 && (i2 = d_bA.b) != 2) {
                    i = i2;
                } else if (!z2) {
                    i = 327680;
                } else if (z3) {
                    i = 1;
                } else if (z4) {
                    i = 2;
                }
                if (z && z4 && i != 1) {
                    i = 2;
                }
                if (d_bA != null && d_bA.b == 2 && i == 1 && length3 < d_bA.d) {
                    i = 3;
                }
                int i4 = i;
                d_b = new d$b(1, i4, jA2, length);
                if (d_bA != null || !d_bA.equals(d_b)) {
                    try {
                        d_b.b(file3);
                    } catch (IOException unused3) {
                        i4 = 196608;
                    }
                }
                return b(i4, z3, z4, z2);
            } catch (PackageManager$NameNotFoundException unused4) {
                return b(DataUtil.SIZE_64K, z3, z4, z2);
            }
            throw th;
        }
    }
}
