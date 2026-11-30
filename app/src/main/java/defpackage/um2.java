package defpackage;

import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class um2 extends tm2 {
    public final uk2 a;
    public final um2$a b;

    public um2(uk2 uk2Var, nb5 nb5Var) {
        this.a = uk2Var;
        this.b = um2$a.b(nb5Var);
    }

    @Override // defpackage.tm2
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.b.a(str, fileDescriptor, printWriter, strArr);
    }

    @Override // defpackage.tm2
    public void c() {
        this.b.c();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        go0.a(this.a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
