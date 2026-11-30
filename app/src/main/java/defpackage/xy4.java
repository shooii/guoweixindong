package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.a;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xy4 implements hn0 {
    public final Uri a;
    public final bz4 b;
    public InputStream c;

    public xy4(Uri uri, bz4 bz4Var) {
        this.a = uri;
        this.b = bz4Var;
    }

    public static xy4 c(Context context, Uri uri, zy4 zy4Var) {
        return new xy4(uri, new bz4(a.c(context).j().g(), zy4Var, a.c(context).e(), context.getContentResolver()));
    }

    public static xy4 f(Context context, Uri uri) {
        return c(context, uri, new xy4$a(context.getContentResolver()));
    }

    public static xy4 g(Context context, Uri uri) {
        return c(context, uri, new xy4$b(context.getContentResolver()));
    }

    @Override // defpackage.hn0
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.hn0
    public void b() {
        InputStream inputStream = this.c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.hn0
    public void d(mx3 mx3Var, hn0$a hn0_a) throws Throwable {
        try {
            InputStream inputStreamH = h();
            this.c = inputStreamH;
            hn0_a.f(inputStreamH);
        } catch (FileNotFoundException e) {
            Log.isLoggable("MediaStoreThumbFetcher", 3);
            hn0_a.c(e);
        }
    }

    @Override // defpackage.hn0
    public qn0 e() {
        return qn0.LOCAL;
    }

    public final InputStream h() throws Throwable {
        InputStream inputStreamD = this.b.d(this.a);
        int iA = inputStreamD != null ? this.b.a(this.a) : -1;
        return iA != -1 ? new ra1(inputStreamD, iA) : inputStreamD;
    }

    @Override // defpackage.hn0
    public void cancel() {
    }
}
