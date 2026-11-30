package defpackage;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zq extends wh4 implements q62 {
    public final Context o;
    public final int p;

    public zq(Context context, int i) {
        super(new ip0[1], new x62[1]);
        this.o = context;
        this.p = i;
    }

    public static /* synthetic */ void x(zq zqVar, jp0 jp0Var) {
        zqVar.t(jp0Var);
    }

    public r62 A(ip0 ip0Var, x62 x62Var, boolean z) {
        ByteBuffer byteBuffer = (ByteBuffer) fw3.n(ip0Var.d);
        fw3.s(byteBuffer.hasArray());
        fw3.d(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.p;
            if (iMax == -1) {
                Context context = this.o;
                if (context != null) {
                    Point pointR = f85.R(context);
                    int i = pointR.x;
                    int i2 = pointR.y;
                    zr1 zr1Var = ip0Var.b;
                    if (zr1Var != null) {
                        int i3 = zr1Var.N;
                        if (i3 != -1) {
                            i *= i3;
                        }
                        int i4 = zr1Var.O;
                        if (i4 != -1) {
                            i2 *= i4;
                        }
                    }
                    iMax = (Math.max(i, i2) * 2) - 1;
                } else {
                    iMax = 4096;
                }
            }
            x62Var.e = hr.a(byteBuffer.array(), byteBuffer.remaining(), null, iMax);
            x62Var.b = ip0Var.f;
            return null;
        } catch (rp3 e) {
            return new r62("Could not decode image data with BitmapFactory.", e);
        } catch (IOException e2) {
            return new r62(e2);
        }
    }

    @Override // defpackage.wh4, defpackage.ep0
    public /* bridge */ /* synthetic */ x62 a() {
        return (x62) super.o();
    }

    @Override // defpackage.wh4
    public ip0 i() {
        return new ip0(1);
    }

    @Override // defpackage.wh4
    public /* bridge */ /* synthetic */ jp0 j() {
        return y();
    }

    @Override // defpackage.wh4
    public /* bridge */ /* synthetic */ gp0 k(Throwable th) {
        return z(th);
    }

    @Override // defpackage.wh4
    public /* bridge */ /* synthetic */ gp0 l(ip0 ip0Var, jp0 jp0Var, boolean z) {
        return A(ip0Var, (x62) jp0Var, z);
    }

    public x62 y() {
        return new zq$a(this);
    }

    public r62 z(Throwable th) {
        return new r62("Unexpected decode error", th);
    }

    public /* synthetic */ zq(Context context, int i, zq$a zq_a) {
        this(context, i);
    }
}
