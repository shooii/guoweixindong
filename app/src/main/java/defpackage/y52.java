package defpackage;

import android.graphics.Bitmap;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.c;
import androidx.camera.core.e;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y52 implements wm3 {
    public Bitmap a(ap3 ap3Var) throws Throwable {
        Bitmap bitmapL;
        e eVar = null;
        try {
            try {
                int iE = ap3Var.e();
                if (iE == 35) {
                    c cVar = (c) ap3Var.c();
                    boolean z = ap3Var.f() % 180 != 0;
                    e eVar2 = new e(p72.a(z ? cVar.getHeight() : cVar.getWidth(), z ? cVar.getWidth() : cVar.getHeight(), 1, 2));
                    try {
                        c cVarD = ImageProcessingUtil.d(cVar, eVar2, ByteBuffer.allocateDirect(cVar.getWidth() * cVar.getHeight() * 4), ap3Var.f(), false);
                        cVar.close();
                        if (cVarD == null) {
                            throw new m62(0, "Can't covert YUV to RGB", null);
                        }
                        bitmapL = t72.b(cVarD);
                        cVarD.close();
                        eVar = eVar2;
                    } catch (UnsupportedOperationException e) {
                        e = e;
                        throw new m62(0, "Can't convert " + (ap3Var.e() == 35 ? "YUV" : "JPEG") + " to bitmap", e);
                    } catch (Throwable th) {
                        th = th;
                        eVar = eVar2;
                        if (eVar != null) {
                            eVar.close();
                        }
                        throw th;
                    }
                } else {
                    if (iE != 256 && iE != 4101) {
                        throw new IllegalArgumentException("Invalid postview image format : " + ap3Var.e());
                    }
                    c cVar2 = (c) ap3Var.c();
                    Bitmap bitmapB = t72.b(cVar2);
                    cVar2.close();
                    bitmapL = t72.l(bitmapB, ap3Var.f());
                }
                if (eVar != null) {
                    eVar.close();
                }
                return bitmapL;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (UnsupportedOperationException e2) {
            e = e2;
        }
    }

    @Override // defpackage.wm3
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return a((ap3) obj);
    }
}
