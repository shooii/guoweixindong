package defpackage;

import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class k82$a extends e65 {
    public final e65 a;
    public final /* synthetic */ k82 b;

    public k82$a(k82 k82Var) {
        this.b = k82Var;
        this.a = k82.access$000(k82Var).entrySet().iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return ((Map$Entry) this.a.next()).getValue();
    }
}
