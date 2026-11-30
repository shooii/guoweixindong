package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Bitmap$CompressFormat;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class sg4$a extends sm0 {
    public final /* synthetic */ Context d;
    public final /* synthetic */ sg4 e;

    public sg4$a(sg4 sg4Var, Context context) {
        this.e = sg4Var;
        this.d = context;
    }

    public /* bridge */ /* synthetic */ void b(Object obj, b35 b35Var) {
        h((Bitmap) obj, b35Var);
    }

    public void h(Bitmap bitmap, b35 b35Var) {
        try {
            File file = new File(this.d.getExternalCacheDir(), "images");
            file.mkdirs();
            File file2 = new File(file, "share_" + System.currentTimeMillis() + ".jpg");
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bitmap.compress(Bitmap$CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.close();
            Uri uriH = FileProvider.h(this.d.getApplicationContext(), this.d.getPackageName() + ".fileprovider", file2);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("image/*");
            intent.putExtra("android.intent.extra.STREAM", uriH);
            intent.addFlags(1);
            this.d.startActivity(Intent.createChooser(intent, "share Image"));
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public void d(Drawable drawable) {
    }
}
