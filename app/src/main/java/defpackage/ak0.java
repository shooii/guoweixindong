package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.R$string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ak0 {
    public final String a = "service@bitdynamic.co";

    public static /* synthetic */ void a(ak0 ak0Var, Activity activity, View view) {
        ak0Var.c(activity, view);
    }

    public void b(Activity activity, TextView textView) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ik4$b("service@bitdynamic.co", activity.getColor(R$color.o), new zj0(this, activity)));
        ik4.a(textView, activity.getString(R$string.j0) + " service@bitdynamic.co", arrayList);
    }

    public final /* synthetic */ void c(Activity activity, View view) {
        d(activity);
    }

    public final void d(Activity activity) {
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("mailto:").buildUpon().appendQueryParameter("to", TextUtils.join(",", new String[]{"service@bitdynamic.co"})).appendQueryParameter("subject", "").appendQueryParameter("body", "").build());
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            activity.startActivity(Intent.createChooser(intent, "Email"));
        } else {
            g85.a(activity, "service@bitdynamic.co");
        }
    }
}
