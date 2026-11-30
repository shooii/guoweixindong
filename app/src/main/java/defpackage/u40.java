package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class u40 {
    public static final u40$a c = new u40$a(null);
    public final List a;
    public final w52 b;

    public u40(List list, w52 w52Var) {
        this.a = list;
        this.b = w52Var;
        hw3.b(!list.isEmpty(), "Camera ID set cannot be empty.");
    }

    public static final u40 a(String str) {
        return c.a(str);
    }

    public static final u40 b(k3 k3Var, k3 k3Var2) {
        return c.e(k3Var, k3Var2);
    }

    public final String c() {
        hw3.j(this.a.size() == 1, "getInternalId() is only available for single-camera identifiers.");
        return (String) pf0.T(this.a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u40)) {
            return false;
        }
        u40 u40Var = (u40) obj;
        return nc2.a(this.a, u40Var.a) && nc2.a(this.b, u40Var.b);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        w52 w52Var = this.b;
        return iHashCode + (w52Var != null ? w52Var.hashCode() : 0);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CameraIdentifier{cameraIds=");
        sb.append(pf0.b0(this.a, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        w52 w52Var = this.b;
        if (w52Var != null) {
            str = ", compatId=" + w52Var;
        } else {
            str = "";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }

    public /* synthetic */ u40(List list, w52 w52Var, ts0 ts0Var) {
        this(list, w52Var);
    }
}
