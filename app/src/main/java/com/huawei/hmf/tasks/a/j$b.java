package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.Continuation;
import com.huawei.hmf.tasks.Task;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class j$b implements Continuation<Void, List<Task<?>>> {
    public final /* synthetic */ Collection a;

    public j$b(Collection collection) {
        this.a = collection;
    }

    @Override // com.huawei.hmf.tasks.Continuation
    public List<Task<?>> then(Task<Void> task) throws Exception {
        ArrayList arrayList = new ArrayList(this.a.size());
        arrayList.addAll(this.a);
        return arrayList;
    }
}
