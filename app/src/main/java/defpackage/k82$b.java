package defpackage;

import com.google.common.collect.p;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class k82$b extends p {
    final /* synthetic */ k82 this$0;
    final /* synthetic */ p val$entryList;

    public k82$b(k82 k82Var, p pVar) {
        this.val$entryList = pVar;
        this.this$0 = k82Var;
    }

    @Override // java.util.List
    public Object get(int i) {
        return ((Map$Entry) this.val$entryList.get(i)).getValue();
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.val$entryList.size();
    }

    @Override // com.google.common.collect.p, com.google.common.collect.o
    public Object writeReplace() {
        return super.writeReplace();
    }
}
