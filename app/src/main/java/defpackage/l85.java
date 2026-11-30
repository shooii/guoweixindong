package defpackage;

import com.alibaba.fastjson.serializer.ValueFilter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class l85 implements ValueFilter {
    public final /* synthetic */ ValueFilter a;
    public final /* synthetic */ ValueFilter b;

    public /* synthetic */ l85(ValueFilter valueFilter, ValueFilter valueFilter2) {
        this.a = valueFilter;
        this.b = valueFilter2;
    }

    @Override // com.alibaba.fastjson.serializer.ValueFilter
    public final Object process(Object obj, String str, Object obj2) {
        return ValueFilter.g(this.a, this.b, obj, str, obj2);
    }
}
