package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ji implements ds4, ex0 {
    public final ds4 a;
    public final ji$a b;
    public final ci c;

    public ji(ds4 ds4Var, ci ciVar) {
        this.a = ds4Var;
        this.c = ciVar;
        ciVar.f(ds4Var);
        this.b = new ji$a(ciVar);
    }

    @Override // defpackage.ex0
    public ds4 a() {
        return this.a;
    }

    public ci b() {
        return this.c;
    }

    @Override // defpackage.ds4, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        try {
            this.b.close();
        } catch (IOException e) {
            pj4.a(e);
        }
    }

    @Override // defpackage.ds4
    public String getDatabaseName() {
        return this.a.getDatabaseName();
    }

    @Override // defpackage.ds4
    public cs4 getWritableDatabase() {
        this.b.i();
        return this.b;
    }

    @Override // defpackage.ds4
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.a.setWriteAheadLoggingEnabled(z);
    }
}
