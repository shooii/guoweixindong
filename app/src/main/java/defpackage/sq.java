package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$CompressFormat;
import android.os.Build$VERSION;
import java.io.ByteArrayOutputStream;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class sq implements wm3 {
    public static int b(Bitmap bitmap) {
        return (Build$VERSION.SDK_INT < 34 || !sq$a.a(bitmap)) ? 256 : 4101;
    }

    public ap3 a(sq$b sq_b) {
        ap3 ap3VarB = sq_b.b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) ap3VarB.c()).compress(Bitmap$CompressFormat.JPEG, sq_b.a(), byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        la1 la1VarD = ap3VarB.d();
        Objects.requireNonNull(la1VarD);
        return ap3.l(byteArray, la1VarD, b((Bitmap) ap3VarB.c()), ap3VarB.h(), ap3VarB.b(), ap3VarB.f(), ap3VarB.g(), ap3VarB.a());
    }

    @Override // defpackage.wm3
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return a((sq$b) obj);
    }
}
