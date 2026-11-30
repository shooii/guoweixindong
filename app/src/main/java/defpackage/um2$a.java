package defpackage;

import androidx.lifecycle.w;
import androidx.lifecycle.w$c;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class um2$a extends hb5 {
    public static final w$c m = new um2$a$a();
    public ok4 k = new ok4();
    public boolean l = false;

    public static um2$a b(nb5 nb5Var) {
        return (um2$a) new w(nb5Var, m).b(um2$a.class);
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (this.k.g() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("    ");
            if (this.k.g() <= 0) {
                return;
            }
            ch5.a(this.k.h(0));
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(this.k.e(0));
            printWriter.print(": ");
            throw null;
        }
    }

    public void c() {
        if (this.k.g() <= 0) {
            return;
        }
        ch5.a(this.k.h(0));
        throw null;
    }

    @Override // defpackage.hb5
    public void onCleared() {
        super.onCleared();
        int iG = this.k.g();
        ok4 ok4Var = this.k;
        if (iG <= 0) {
            ok4Var.b();
        } else {
            ch5.a(ok4Var.h(0));
            throw null;
        }
    }
}
