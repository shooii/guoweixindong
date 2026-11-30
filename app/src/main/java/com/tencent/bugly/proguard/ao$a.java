package com.tencent.bugly.proguard;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ao$a {
    boolean a;
    File b;
    long c = 30720;
    private String d;
    private long e;

    public ao$a(String str) {
        if (str == null || str.equals("")) {
            return;
        }
        this.d = str;
        this.a = a();
    }

    public final boolean a(String str) {
        if (!this.a) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(this.b, true);
            try {
                byte[] bytes = str.getBytes("UTF-8");
                fileOutputStream2.write(bytes);
                fileOutputStream2.flush();
                fileOutputStream2.close();
                this.e += (long) bytes.length;
                this.a = true;
                try {
                    fileOutputStream2.close();
                } catch (IOException unused) {
                }
                return true;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                try {
                    al.a(th);
                    this.a = false;
                    return false;
                } finally {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean a() {
        try {
            File file = new File(this.d);
            this.b = file;
            if (file.exists() && !this.b.delete()) {
                this.a = false;
                return false;
            }
            if (this.b.createNewFile()) {
                return true;
            }
            this.a = false;
            return false;
        } catch (Throwable th) {
            al.a(th);
            this.a = false;
            return false;
        }
    }
}
