package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class s31 implements u25 {
    public final u25 b;
    public final boolean c;

    public s31(u25 u25Var, boolean z) {
        this.b = u25Var;
        this.c = z;
    }

    @Override // defpackage.u25
    public u64 a(Context context, u64 u64Var, int i, int i2) {
        dr drVarF = a.c(context).f();
        Drawable drawable = (Drawable) u64Var.get();
        u64 u64VarA = r31.a(drVarF, drawable, i, i2);
        if (u64VarA == null) {
            if (!this.c) {
                return u64Var;
            }
            tk5.a("Unable to convert ", drawable, " to a Bitmap");
            return null;
        }
        u64 u64VarA2 = this.b.a(context, u64VarA, i, i2);
        if (!u64VarA2.equals(u64VarA)) {
            return d(context, u64VarA2);
        }
        u64VarA2.n();
        return u64Var;
    }

    @Override // defpackage.fi2
    public void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    public final u64 d(Context context, u64 u64Var) {
        return nj2.c(context.getResources(), u64Var);
    }

    @Override // defpackage.fi2
    public boolean equals(Object obj) {
        if (obj instanceof s31) {
            return this.b.equals(((s31) obj).b);
        }
        return false;
    }

    @Override // defpackage.fi2
    public int hashCode() {
        return this.b.hashCode();
    }

    public u25 c() {
        return this;
    }
}
