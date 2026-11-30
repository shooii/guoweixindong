package defpackage;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.c;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class z52 implements wm3 {
    public final gh2 a;

    public z52(xz3 xz3Var) {
        this.a = new gh2(xz3Var);
    }

    public static la1 b(byte[] bArr) throws m62 {
        try {
            return la1.h(new ByteArrayInputStream(bArr));
        } catch (IOException e) {
            throw new m62(0, "Failed to extract Exif from YUV-generated JPEG", e);
        }
    }

    public ap3 a(z52$a z52_a) {
        ap3 ap3VarD;
        try {
            int iE = z52_a.b().e();
            if (iE != 35) {
                if (iE != 256 && iE != 4101) {
                    throw new IllegalArgumentException("Unexpected format: " + iE);
                }
                ap3VarD = c(z52_a, iE);
            } else {
                ap3VarD = d(z52_a);
            }
            ((c) z52_a.b().c()).close();
            return ap3VarD;
        } catch (Throwable th) {
            ((c) z52_a.b().c()).close();
            throw th;
        }
    }

    @Override // defpackage.wm3
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return a((z52$a) obj);
    }

    public final ap3 c(z52$a z52_a, int i) {
        ap3 ap3VarB = z52_a.b();
        byte[] bArrA = this.a.a((c) ap3VarB.c());
        la1 la1VarD = ap3VarB.d();
        Objects.requireNonNull(la1VarD);
        return ap3.l(bArrA, la1VarD, i, ap3VarB.h(), ap3VarB.b(), ap3VarB.f(), ap3VarB.g(), ap3VarB.a());
    }

    public final ap3 d(z52$a z52_a) throws m62 {
        ap3 ap3VarB = z52_a.b();
        c cVar = (c) ap3VarB.c();
        Rect rectB = ap3VarB.b();
        try {
            byte[] bArrM = t72.m(cVar, rectB, z52_a.a(), ap3VarB.f());
            return ap3.l(bArrM, b(bArrM), 256, new Size(rectB.width(), rectB.height()), new Rect(0, 0, rectB.width(), rectB.height()), ap3VarB.f(), t25.t(ap3VarB.g(), rectB), ap3VarB.a());
        } catch (t72$a e) {
            throw new m62(1, "Failed to encode the image to JPEG.", e);
        }
    }
}
