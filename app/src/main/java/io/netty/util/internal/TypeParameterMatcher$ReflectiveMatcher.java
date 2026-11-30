package io.netty.util.internal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class TypeParameterMatcher$ReflectiveMatcher extends TypeParameterMatcher {
    private final Class<?> type;

    public TypeParameterMatcher$ReflectiveMatcher(Class<?> cls) {
        this.type = cls;
    }

    @Override // io.netty.util.internal.TypeParameterMatcher
    public boolean match(Object obj) {
        return this.type.isInstance(obj);
    }
}
