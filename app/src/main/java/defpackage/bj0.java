package defpackage;

import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class bj0 implements ObjectConstructor {
    public final /* synthetic */ Type a;

    public /* synthetic */ bj0(Type type) {
        this.a = type;
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public final Object construct() {
        return ConstructorConstructor.m(this.a);
    }
}
