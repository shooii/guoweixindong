package defpackage;

import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hp1$c implements hn0 {
    public final File a;
    public final hp1$d b;
    public Object c;

    public hp1$c(File file, hp1$d hp1_d) {
        this.a = file;
        this.b = hp1_d;
    }

    @Override // defpackage.hn0
    public Class a() {
        return this.b.a();
    }

    @Override // defpackage.hn0
    public void b() {
        Object obj = this.c;
        if (obj != null) {
            try {
                this.b.close(obj);
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.hn0
    public void d(mx3 mx3Var, hn0$a hn0_a) {
        try {
            Object objB = this.b.b(this.a);
            this.c = objB;
            hn0_a.f(objB);
        } catch (FileNotFoundException e) {
            Log.isLoggable("FileLoader", 3);
            hn0_a.c(e);
        }
    }

    @Override // defpackage.hn0
    public qn0 e() {
        return qn0.LOCAL;
    }

    @Override // defpackage.hn0
    public void cancel() {
    }
}
