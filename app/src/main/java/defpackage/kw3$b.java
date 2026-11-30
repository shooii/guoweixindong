package defpackage;

import java.io.Serializable;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class kw3$b implements jw3, Serializable {
    private static final long serialVersionUID = 0;
    private final List<? extends jw3> components;

    private kw3$b(List<? extends jw3> list) {
        this.components = list;
    }

    @Override // defpackage.jw3
    public boolean apply(Object obj) {
        for (int i = 0; i < this.components.size(); i++) {
            if (!this.components.get(i).apply(obj)) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof kw3$b) {
            return this.components.equals(((kw3$b) obj).components);
        }
        return false;
    }

    public int hashCode() {
        return this.components.hashCode() + 306654252;
    }

    public String toString() {
        return kw3.a("and", this.components);
    }

    public /* synthetic */ kw3$b(List list, kw3$a kw3_a) {
        this(list);
    }
}
