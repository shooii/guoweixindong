package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ji$a implements cs4 {
    public final ci a;

    public ji$a(ci ciVar) {
        this.a = ciVar;
    }

    public static /* synthetic */ Boolean a(cs4 cs4Var) {
        return Boolean.valueOf(cs4Var.P());
    }

    public static /* synthetic */ Object b(String str, cs4 cs4Var) {
        cs4Var.t(str);
        return null;
    }

    public static /* synthetic */ Object e(cs4 cs4Var) {
        return null;
    }

    @Override // defpackage.cs4
    public gs4 F(String str) {
        return new ji$b(str, this.a);
    }

    @Override // defpackage.cs4
    public Cursor I(fs4 fs4Var, CancellationSignal cancellationSignal) {
        try {
            return new ji$c(this.a.e().I(fs4Var, cancellationSignal), this.a);
        } catch (Throwable th) {
            this.a.b();
            throw th;
        }
    }

    @Override // defpackage.cs4
    public Cursor K(String str) {
        try {
            return new ji$c(this.a.e().K(str), this.a);
        } catch (Throwable th) {
            this.a.b();
            throw th;
        }
    }

    @Override // defpackage.cs4
    public boolean O() {
        if (this.a.d() == null) {
            return false;
        }
        return ((Boolean) this.a.c(new ei())).booleanValue();
    }

    @Override // defpackage.cs4
    public boolean P() {
        return ((Boolean) this.a.c(new gi())).booleanValue();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.a();
    }

    @Override // defpackage.cs4
    public String getPath() {
        return (String) this.a.c(new hi());
    }

    public void i() {
        this.a.c(new ii());
    }

    @Override // defpackage.cs4
    public boolean isOpen() {
        cs4 cs4VarD = this.a.d();
        if (cs4VarD == null) {
            return false;
        }
        return cs4VarD.isOpen();
    }

    @Override // defpackage.cs4
    public void n() {
        try {
            this.a.e().n();
        } catch (Throwable th) {
            this.a.b();
            throw th;
        }
    }

    @Override // defpackage.cs4
    public Cursor p(fs4 fs4Var) {
        try {
            return new ji$c(this.a.e().p(fs4Var), this.a);
        } catch (Throwable th) {
            this.a.b();
            throw th;
        }
    }

    @Override // defpackage.cs4
    public List r() {
        return (List) this.a.c(new fi());
    }

    @Override // defpackage.cs4
    public void t(String str) {
        this.a.c(new di(str));
    }

    @Override // defpackage.cs4
    public void w() {
        cs4 cs4VarD = this.a.d();
        if (cs4VarD != null) {
            cs4VarD.w();
        } else {
            uk5.a("setTransactionSuccessful called but delegateDb is null");
        }
    }

    @Override // defpackage.cs4
    public void x() {
        try {
            this.a.e().x();
        } catch (Throwable th) {
            this.a.b();
            throw th;
        }
    }

    @Override // defpackage.cs4
    public void y() {
        if (this.a.d() == null) {
            uk5.a("End transaction called but delegateDb is null");
            return;
        }
        try {
            this.a.d().y();
        } finally {
            this.a.b();
        }
    }
}
