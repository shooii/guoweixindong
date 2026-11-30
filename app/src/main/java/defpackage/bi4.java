package defpackage;

import com.iflytek.sparkchain.utils.DataUtil;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class bi4 extends wh4 implements xp4 {
    public final String o;

    public bi4(String str) {
        super(new aq4[2], new bq4[2]);
        this.o = str;
        w(DataUtil.SIZE_1K);
    }

    public static /* synthetic */ void x(bi4 bi4Var, jp0 jp0Var) {
        bi4Var.t(jp0Var);
    }

    public final yp4 A(Throwable th) {
        return new yp4("Unexpected decode error", th);
    }

    public abstract wp4 B(byte[] bArr, int i, boolean z);

    public final yp4 C(aq4 aq4Var, bq4 bq4Var, boolean z) {
        try {
            ByteBuffer byteBuffer = (ByteBuffer) fw3.n(aq4Var.d);
            bq4Var.u(aq4Var.f, B(byteBuffer.array(), byteBuffer.limit(), z), aq4Var.j);
            bq4Var.d = false;
            return null;
        } catch (yp4 e) {
            return e;
        }
    }

    @Override // defpackage.wh4
    public /* bridge */ /* synthetic */ ip0 i() {
        return y();
    }

    @Override // defpackage.wh4
    public /* bridge */ /* synthetic */ jp0 j() {
        return z();
    }

    @Override // defpackage.wh4
    public /* bridge */ /* synthetic */ gp0 k(Throwable th) {
        return A(th);
    }

    @Override // defpackage.wh4
    public /* bridge */ /* synthetic */ gp0 l(ip0 ip0Var, jp0 jp0Var, boolean z) {
        return C((aq4) ip0Var, (bq4) jp0Var, z);
    }

    public final aq4 y() {
        return new aq4();
    }

    public final bq4 z() {
        return new bi4$a(this);
    }

    @Override // defpackage.xp4
    public void b(long j) {
    }
}
