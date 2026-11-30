package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class px1 implements u25 {
    public final u25 b;

    public px1(u25 u25Var) {
        this.b = (u25) cw3.d(u25Var);
    }

    @Override // defpackage.u25
    public u64 a(Context context, u64 u64Var, int i, int i2) {
        lx1 lx1Var = (lx1) u64Var.get();
        fr frVar = new fr(lx1Var.e(), a.c(context).f());
        u64 u64VarA = this.b.a(context, frVar, i, i2);
        if (frVar != u64VarA) {
            frVar.n();
        }
        lx1Var.m(this.b, (Bitmap) u64VarA.get());
        return u64Var;
    }

    @Override // defpackage.fi2
    public void b(MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // defpackage.fi2
    public boolean equals(Object obj) {
        if (obj instanceof px1) {
            return this.b.equals(((px1) obj).b);
        }
        return false;
    }

    @Override // defpackage.fi2
    public int hashCode() {
        return this.b.hashCode();
    }
}
