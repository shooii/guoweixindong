package defpackage;

import com.google.gson.InstanceCreator;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class jj0 implements ObjectConstructor {
    public final /* synthetic */ InstanceCreator a;
    public final /* synthetic */ Type b;

    public /* synthetic */ jj0(InstanceCreator instanceCreator, Type type) {
        this.a = instanceCreator;
        this.b = type;
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public final Object construct() {
        return ConstructorConstructor.g(this.a, this.b);
    }
}
