package defpackage;

import android.graphics.Bitmap;
import android.os.AsyncTask;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hp3$b$a extends AsyncTask {
    public final /* synthetic */ hp3$d a;
    public final /* synthetic */ hp3$b b;

    public hp3$b$a(hp3$b hp3_b, hp3$d hp3_d) {
        this.b = hp3_b;
        this.a = hp3_d;
    }

    public hp3 a(Bitmap... bitmapArr) {
        try {
            return this.b.a();
        } catch (Exception e) {
            Log.e("Palette", "Exception thrown during async generate", e);
            return null;
        }
    }

    public void b(hp3 hp3Var) {
        this.a.a(hp3Var);
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        return a((Bitmap[]) objArr);
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ void onPostExecute(Object obj) {
        b((hp3) obj);
    }
}
