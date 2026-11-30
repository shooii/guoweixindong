package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dz$a implements Runnable {
    final /* synthetic */ dz a;
    private int b;
    private dt c;
    private String d;

    public dz$a(dz dzVar, dt dtVar, int i) {
        this.a = dzVar;
        this.b = i;
        this.c = dtVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i = this.b;
        if (i == 0) {
            try {
                if (this.a.d()) {
                    dz dzVar = this.a;
                    ff ffVar = new ff(dzVar.e, dzVar.b.a(), this.a.b.b(), "O008");
                    ffVar.a("{\"param_int_first\":0}");
                    fg.a(ffVar, this.a.e);
                    dz.a(this.a).a(this.a);
                    return;
                }
                return;
            } catch (Throwable th) {
                eh.a(th, "dDownLoad", "run()");
                return;
            }
        }
        if (i == 1 || i == 2) {
            try {
                dz dzVar2 = this.a;
                eb.a(dzVar2.e, this.c, dzVar2.b, dzVar2.c, dzVar2.a.e);
                dz dzVar3 = this.a;
                eb.a(dzVar3.e, dzVar3.b);
                return;
            } catch (Throwable th2) {
                eh.a(th2, "dDownLoad", "onFinish2");
                return;
            }
        }
        if (i != 3) {
            return;
        }
        try {
            dz dzVar4 = this.a;
            eb.a(dzVar4.e, this.c, dzVar4.b, dzVar4.c, this.d);
            dz dzVar5 = this.a;
            eb.a(dzVar5.e, dzVar5.b);
        } catch (Throwable th3) {
            eh.a(th3, "dDownLoad", "processDownloadedFile()");
        }
    }

    public dz$a(dz dzVar, int i) {
        this.a = dzVar;
        this.b = i;
    }
}
