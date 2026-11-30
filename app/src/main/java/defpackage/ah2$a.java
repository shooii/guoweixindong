package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ah2$a {
    public final ah2 a;
    public final String b;

    public ah2$a(ah2 ah2Var, String str) {
        this.a = ah2Var;
        this.b = (String) fw3.n(str);
    }

    public Appendable a(Appendable appendable, Iterator it) throws IOException {
        fw3.n(appendable);
        if (it.hasNext()) {
            Map$Entry map$Entry = (Map$Entry) it.next();
            appendable.append(this.a.i(map$Entry.getKey()));
            appendable.append(this.b);
            appendable.append(this.a.i(map$Entry.getValue()));
            while (it.hasNext()) {
                appendable.append(ah2.a(this.a));
                Map$Entry map$Entry2 = (Map$Entry) it.next();
                appendable.append(this.a.i(map$Entry2.getKey()));
                appendable.append(this.b);
                appendable.append(this.a.i(map$Entry2.getValue()));
            }
        }
        return appendable;
    }

    public StringBuilder b(StringBuilder sb, Iterable iterable) {
        return c(sb, iterable.iterator());
    }

    public StringBuilder c(StringBuilder sb, Iterator it) {
        try {
            a(sb, it);
            return sb;
        } catch (IOException e) {
            nj5.a(e);
            return null;
        }
    }

    public /* synthetic */ ah2$a(ah2 ah2Var, String str, zg2 zg2Var) {
        this(ah2Var, str);
    }
}
