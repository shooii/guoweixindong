package com.umeng.commonsdk.statistics;

import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler$a;
import com.umeng.commonsdk.statistics.internal.d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$1 implements d {
    final /* synthetic */ c a;

    public c$1(c cVar) {
        this.a = cVar;
    }

    @Override // com.umeng.commonsdk.statistics.internal.d
    public void onImprintChanged(ImprintHandler$a imprintHandler$a) {
        c.a(this.a).onImprintChanged(imprintHandler$a);
        c cVar = this.a;
        cVar.a = UMEnvelopeBuild.imprintProperty(c.b(cVar), "track_list", null);
    }
}
