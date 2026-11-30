package defpackage;

import com.alibaba.fastjson.serializer.NameFilter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class q33 implements NameFilter {
    public final /* synthetic */ NameFilter a;
    public final /* synthetic */ NameFilter b;

    public /* synthetic */ q33(NameFilter nameFilter, NameFilter nameFilter2) {
        this.a = nameFilter;
        this.b = nameFilter2;
    }

    @Override // com.alibaba.fastjson.serializer.NameFilter, defpackage.s33
    public final String process(Object obj, String str, Object obj2) {
        return NameFilter.d(this.a, this.b, obj, str, obj2);
    }
}
