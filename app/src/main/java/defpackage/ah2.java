package defpackage;

import java.io.IOException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ah2 {
    public final String a;

    public ah2(String str) {
        this.a = (String) fw3.n(str);
    }

    public static /* synthetic */ String a(ah2 ah2Var) {
        return ah2Var.a;
    }

    public static ah2 g(char c) {
        return new ah2(String.valueOf(c));
    }

    public static ah2 h(String str) {
        return new ah2(str);
    }

    public Appendable b(Appendable appendable, Iterator it) throws IOException {
        fw3.n(appendable);
        if (it.hasNext()) {
            appendable.append(i(it.next()));
            while (it.hasNext()) {
                appendable.append(this.a);
                appendable.append(i(it.next()));
            }
        }
        return appendable;
    }

    public final StringBuilder c(StringBuilder sb, Iterable iterable) {
        return d(sb, iterable.iterator());
    }

    public final StringBuilder d(StringBuilder sb, Iterator it) {
        try {
            b(sb, it);
            return sb;
        } catch (IOException e) {
            nj5.a(e);
            return null;
        }
    }

    public final String e(Iterable iterable) {
        return f(iterable.iterator());
    }

    public final String f(Iterator it) {
        return d(new StringBuilder(), it).toString();
    }

    public CharSequence i(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    public ah2$a j(String str) {
        return new ah2$a(this, str, null);
    }
}
