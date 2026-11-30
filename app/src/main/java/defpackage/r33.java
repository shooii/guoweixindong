package defpackage;

import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.serializer.NameFilter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class r33 implements NameFilter {
    public final /* synthetic */ PropertyNamingStrategy a;

    public /* synthetic */ r33(PropertyNamingStrategy propertyNamingStrategy) {
        this.a = propertyNamingStrategy;
    }

    @Override // com.alibaba.fastjson.serializer.NameFilter, defpackage.s33
    public final String process(Object obj, String str, Object obj2) {
        return NameFilter.c(this.a, obj, str, obj2);
    }
}
