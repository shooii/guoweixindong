package net.bitdynamic.bitdynamicapp.translate;

import defpackage.*;
import android.content.Context;
import android.util.Log;
import defpackage.g85;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class OfflineTranslation {
    public static volatile OfflineTranslation d = null;
    public static boolean e = false;
    public boolean a = false;
    public boolean b = false;
    public String c = null;

    static {
        try {
            System.loadLibrary("offline_translation");
            e = true;
        } catch (UnsatisfiedLinkError e2) {
            Log.e("AABB", "加载 offline_translation 失败，离线翻译不可用: " + e2.getMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static void a(Context context, String str, File file) throws IOException {
        InputStream inputStreamOpen = context.getAssets().open(str);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = inputStreamOpen.read(bArr);
                    if (i <= 0) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStreamOpen.close();
                        return;
                    }
                    fileOutputStream.write(bArr, 0, i);
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (Throwable th) {
                            th.addSuppressed(th);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            throw th4;
        }
    }

    public static OfflineTranslation c() {
        if (d == null) {
            synchronized (OfflineTranslation.class) {
                try {
                    if (d == null) {
                        d = new OfflineTranslation();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    private native void nativeDestroy();

    private native boolean nativeInit(String str);

    private native String nativeTranslate(String str, String str2, String str3, OfflineTranslation$PieceCallback offlineTranslation$PieceCallback);

    public synchronized void b() {
        if (this.a) {
            nativeDestroy();
            this.a = false;
        }
    }

    public synchronized boolean d(Context context) {
        if (this.a) {
            return true;
        }
        if (this.b) {
            return false;
        }
        if (!e) {
            this.b = true;
            return false;
        }
        try {
            File file = new File(g85.j(context), "Hy-MT1.5-1.8B-1.25bit.gguf");
            if (!file.exists() || file.length() == 0) {
                file.getAbsolutePath();
                a(context, "Hy-MT1.5-1.8B-1.25bit.gguf", file);
                file.length();
            } else {
                file.length();
            }
            if (file.length() < 104857600) {
                Log.e("AABB", "Model file too small (" + file.length() + " bytes), may be corrupted. Deleting and retry once.");
                file.delete();
                a(context, "Hy-MT1.5-1.8B-1.25bit.gguf", file);
                file.length();
                if (file.length() < 104857600) {
                    Log.e("AABB", "Model still too small after retry!");
                    this.b = true;
                    return false;
                }
            }
            this.c = file.getAbsolutePath();
            file.length();
            boolean zNativeInit = nativeInit(this.c);
            this.a = zNativeInit;
            if (!zNativeInit) {
                this.b = true;
                Log.e("AABB", "nativeInit failed!");
            }
        } catch (Exception e2) {
            Log.e("AABB", "Init failed", e2);
            this.b = true;
            this.a = false;
        }
        return this.a;
    }

    public boolean e() {
        return this.a;
    }

    public synchronized String f(String str, String str2, String str3, OfflineTranslation$PieceCallback offlineTranslation$PieceCallback) {
        if (!this.a) {
            Log.e("AABB", "Not initialized! Call init() first.");
            return null;
        }
        if (str3 == null || str3.trim().isEmpty()) {
            return "";
        }
        try {
            String strNativeTranslate = nativeTranslate(str, str2, str3, offlineTranslation$PieceCallback);
            if (strNativeTranslate != null) {
                strNativeTranslate = strNativeTranslate.trim();
            }
            return strNativeTranslate;
        } catch (Exception e2) {
            Log.e("AABB", "translate error", e2);
            return null;
        }
    }
}
