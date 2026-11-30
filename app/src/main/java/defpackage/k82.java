package defpackage;

import com.google.common.collect.o;
import com.google.common.collect.p;
import com.google.common.collect.r;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class k82 extends o {
    private final r map;

    public k82(r rVar) {
        this.map = rVar;
    }

    public static /* synthetic */ r access$000(k82 k82Var) {
        return k82Var.map;
    }

    @Override // com.google.common.collect.o
    public p asList() {
        return new k82$b(this, this.map.entrySet().asList());
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return obj != null && id2.e(iterator(), obj);
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return true;
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public e65 iterator() {
        return new k82$a(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.map.size();
    }

    @Override // com.google.common.collect.o
    public Object writeReplace() {
        return new k82$c(this.map);
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }
}
