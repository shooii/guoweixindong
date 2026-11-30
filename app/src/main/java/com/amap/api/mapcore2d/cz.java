package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@Deprecated
public class cz extends Thread implements et$a {
    protected static boolean g = false;
    private static String i = "sodownload";
    private static String j = "sofail";
    protected cz$a a;
    protected RandomAccessFile b;
    protected String c;
    protected String d;
    protected String e;
    protected Context f;
    private et h;

    public cz(Context context, String str, String str2, String str3) {
        this.f = context;
        this.e = str3;
        this.c = a(context, str + "temp.so");
        this.d = a(context, "libwgs2gcj.so");
        cz$a cz_a = new cz$a(str2);
        this.a = cz_a;
        this.h = new et(cz_a);
    }

    private static String b(Context context, String str) {
        return a(context, str);
    }

    @Override // com.amap.api.mapcore2d.et$a
    public void a(byte[] bArr, long j2) {
        try {
            if (this.b == null) {
                File file = new File(this.c);
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                try {
                    this.b = new RandomAccessFile(file, "rw");
                } catch (FileNotFoundException e) {
                    Cdo.c(e, "sdl", "oDd");
                    d();
                }
            }
            RandomAccessFile randomAccessFile = this.b;
            if (randomAccessFile == null) {
                return;
            }
            try {
                randomAccessFile.seek(j2);
                this.b.write(bArr);
            } catch (IOException e2) {
                d();
                Cdo.c(e2, "sdl", "oDd");
            }
        } catch (Throwable th) {
            d();
            Cdo.c(th, "sdl", "oDd");
        }
    }

    @Override // com.amap.api.mapcore2d.et$a
    public void c() {
        try {
            RandomAccessFile randomAccessFile = this.b;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            String strA = cx.a(this.c);
            if (strA == null || !strA.equalsIgnoreCase(this.e)) {
                d();
            } else if (new File(this.d).exists()) {
                d();
            } else {
                new File(this.c).renameTo(new File(this.d));
            }
        } catch (Throwable th) {
            d();
            File file = new File(this.d);
            if (file.exists()) {
                file.delete();
            }
            Cdo.c(th, "sdl", "ofs");
        }
    }

    public void d() {
        File file = new File(this.c);
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            File file = new File(b(this.f, "tempfile"));
            if (file.exists()) {
                file.delete();
            }
            this.h.a(this);
        } catch (Throwable th) {
            Cdo.c(th, "sdl", "run");
            d();
        }
    }

    @Override // com.amap.api.mapcore2d.et$a
    public void b() {
        d();
    }

    public void a() {
        cz$a cz_a = this.a;
        if (cz_a == null || TextUtils.isEmpty(cz_a.h()) || !this.a.h().contains("libJni_wgs2gcj.so") || !this.a.h().contains(db.a(this.f)) || new File(this.d).exists()) {
            return;
        }
        start();
    }

    public static String a(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("libso");
        sb.append(str2);
        sb.append(str);
        return sb.toString();
    }

    @Override // com.amap.api.mapcore2d.et$a
    public void a(Throwable th) {
        try {
            RandomAccessFile randomAccessFile = this.b;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            d();
            File file = new File(b(this.f, "tempfile"));
            if (file.exists()) {
                return;
            }
            try {
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdir();
                }
                file.createNewFile();
            } catch (Throwable th2) {
                Cdo.c(th2, "sdl", "oe");
            }
        } catch (Throwable th3) {
            Cdo.c(th3, "sdl", "oe");
        }
    }
}
