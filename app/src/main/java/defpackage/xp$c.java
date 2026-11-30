package defpackage;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xp$c implements WildcardType, Serializable {
    private static final long serialVersionUID = 0;
    private final Type lowerBound;
    private final Type upperBound;

    public xp$c(Type[] typeArr, Type[] typeArr2) {
        xp.s(typeArr2.length <= 1);
        xp.s(typeArr.length == 1);
        if (typeArr2.length != 1) {
            xp.t(typeArr[0]);
            this.lowerBound = null;
            this.upperBound = xp.r(typeArr[0]);
        } else {
            xp.t(typeArr2[0]);
            xp.s(typeArr[0] == Object.class);
            this.lowerBound = xp.r(typeArr2[0]);
            this.upperBound = Object.class;
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof WildcardType) && xp.A(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getLowerBounds() {
        Type type = this.lowerBound;
        return type != null ? new Type[]{type} : xp.a;
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getUpperBounds() {
        return new Type[]{this.upperBound};
    }

    public int hashCode() {
        Type type = this.lowerBound;
        return (this.upperBound.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
    }

    public String toString() {
        if (this.lowerBound != null) {
            return "? super " + xp.G0(this.lowerBound);
        }
        if (this.upperBound == Object.class) {
            return "?";
        }
        return "? extends " + xp.G0(this.upperBound);
    }
}
