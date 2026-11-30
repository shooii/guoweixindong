package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import java.io.File;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dz implements et$a {
    protected ea a;
    protected da b;
    protected String c;
    protected RandomAccessFile d;
    protected Context e;
    private et f;

    public dz(Context context, ea eaVar, da daVar) {
        try {
            this.e = context.getApplicationContext();
            this.b = daVar;
            if (eaVar == null) {
                return;
            }
            this.a = eaVar;
            this.f = new et(new ej(eaVar));
            this.c = eb.a(context, this.a.b);
        } catch (Throwable th) {
            eh.a(th, "dDownLoad", "DexDownLoad()");
        }
    }

    private void a(String str) {
        String strC = this.a.c();
        dt dtVar = new dt(this.e, ed.c());
        ea eaVar = this.a;
        ee eeVarA = new ee$a(eaVar.b, str, eaVar.c, strC, eaVar.e).a("copy").a();
        ea eaVar2 = this.a;
        eb$a.a(dtVar, eeVarA, ee.a(eaVar2.b, eaVar2.c, strC, eaVar2.e));
        a(this.e, this.a.c);
        try {
            eg.b().a().submit(new dz$a(this, dtVar, 2));
        } catch (Throwable th) {
            eh.a(th, "dDownLoad", "onFinish1");
        }
    }

    @Override // com.amap.api.mapcore2d.et$a
    public void c() {
        try {
            RandomAccessFile randomAccessFile = this.d;
            if (randomAccessFile != null) {
                eh.a(randomAccessFile);
                String strB = this.a.b();
                if (eh.b(this.c, strB)) {
                    a(strB);
                    ff ffVar = new ff(this.e, this.b.a(), this.b.b(), "O008");
                    ffVar.a("{\"param_int_first\":1}");
                    fg.a(ffVar, this.e);
                } else {
                    try {
                        new File(this.c).delete();
                    } catch (Throwable th) {
                        eh.a(th, "dDownLoad", "onFinish");
                    }
                }
            }
        } catch (Throwable th2) {
            eh.a(th2, "dDownLoad", "onFinish()");
        }
    }

    public boolean d() {
        ea eaVar = this.a;
        boolean z = eaVar != null && eaVar.d();
        try {
            if (db.b(this.e) || !eh.a(this.b, this.a) || !eh.a(this.a) || !eh.a(this.e, z) || eh.a(this.e, this.a, this.b) || !eh.a(this.e, this.b, this.a)) {
                return false;
            }
            eb.b(this.e, this.b.a());
            return true;
        } catch (Throwable th) {
            eh.a(th, "dDownLoad", "isNeedDownload()");
            return false;
        }
    }

    @Override // com.amap.api.mapcore2d.et$a
    public void b() {
    }

    public void a() {
        try {
            eg.b().a().submit(new dz$a(this, 0));
        } catch (Throwable th) {
            eh.a(th, "dDownLoad", "startDownload()");
        }
    }

    @Override // com.amap.api.mapcore2d.et$a
    public void a(byte[] bArr, long j) {
        try {
            RandomAccessFile randomAccessFile = this.d;
            if (randomAccessFile == null) {
                File file = new File(this.c);
                File parentFile = file.getParentFile();
                if (!parentFile.exists()) {
                    parentFile.mkdirs();
                }
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rw");
                this.d = randomAccessFile2;
                randomAccessFile = randomAccessFile2;
            }
            randomAccessFile.seek(j);
            this.d.write(bArr);
        } catch (Throwable th) {
            eh.a(th, "dDownLoad", "onDownload()");
        }
    }

    @Override // com.amap.api.mapcore2d.et$a
    public void a(Throwable th) {
        try {
            eh.a(this.d);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static /* synthetic */ et a(dz dzVar) {
        return dzVar.f;
    }

    private void a(Context context, String str) {
        try {
            SharedPreferences$Editor sharedPreferences$EditorEdit = context.getSharedPreferences(str, 0).edit();
            sharedPreferences$EditorEdit.clear();
            sharedPreferences$EditorEdit.commit();
        } catch (Throwable th) {
            eh.a(th, "dDownLoad", "clearMarker()");
        }
    }
}
