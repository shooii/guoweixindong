package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class vm2 implements hn0 {
    public final Uri a;
    public final ContentResolver b;
    public Object c;

    public vm2(ContentResolver contentResolver, Uri uri) {
        this.b = contentResolver;
        this.a = uri;
    }

    @Override // defpackage.hn0
    public void b() {
        Object obj = this.c;
        if (obj != null) {
            try {
                c(obj);
            } catch (IOException unused) {
            }
        }
    }

    public abstract void c(Object obj);

    @Override // defpackage.hn0
    public final void d(mx3 mx3Var, hn0$a hn0_a) {
        try {
            Object objF = f(this.a, this.b);
            this.c = objF;
            hn0_a.f(objF);
        } catch (FileNotFoundException e) {
            Log.isLoggable("LocalUriFetcher", 3);
            hn0_a.c(e);
        }
    }

    @Override // defpackage.hn0
    public qn0 e() {
        return qn0.LOCAL;
    }

    public abstract Object f(Uri uri, ContentResolver contentResolver);

    @Override // defpackage.hn0
    public void cancel() {
    }
}
