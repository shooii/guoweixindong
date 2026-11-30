package defpackage;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class mh2$a implements gn0 {
    public final /* synthetic */ mh2 a;

    public mh2$a(mh2 mh2Var) {
        this.a = mh2Var;
    }

    @Override // defpackage.gn0
    public void a(Object obj, Writer writer) throws IOException {
        nh2 nh2Var = new nh2(writer, mh2.b(this.a), mh2.c(this.a), mh2.d(this.a), mh2.e(this.a));
        nh2Var.f(obj, false);
        nh2Var.m();
    }

    @Override // defpackage.gn0
    public String b(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            a(obj, stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }
}
