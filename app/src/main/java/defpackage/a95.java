package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.a;
import java.util.Date;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class a95 {
    public static /* synthetic */ void a(a aVar, boolean z, View view) {
        aVar.dismiss();
        if (z) {
            System.exit(0);
        } else {
            aVar.dismiss();
        }
    }

    public static /* synthetic */ void b(a95 a95Var, Activity activity, boolean z, a aVar, View view) {
        a95Var.f(activity, z, aVar, view);
    }

    public static /* synthetic */ void c(a95 a95Var, Activity activity) {
        a95Var.g(activity);
    }

    public void d(Activity activity, String str, boolean z) {
        String strM = pw3.m();
        if (strM == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(activity).inflate(R$layout.t1, (ViewGroup) null);
        a aVarD = p11.d(activity, viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R$id.f7);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.d7);
        TextView textView3 = (TextView) viewInflate.findViewById(R$id.b7);
        TextView textView4 = (TextView) viewInflate.findViewById(R$id.Y6);
        TextView textView5 = (TextView) viewInflate.findViewById(R$id.Z6);
        textView.setText(strM);
        textView2.setText(str);
        textView3.setText(activity.getString(z ? R$string.l0 : R$string.b1));
        textView4.setText(activity.getString(z ? R$string.Y : R$string.A));
        textView5.setOnClickListener(new x85(this, activity, z, aVarD));
        textView4.setOnClickListener(new y85(aVarD, z));
        aVarD.show();
    }

    public void e() {
        if (new Date().compareTo(new Date(pw3.i() + 86400000)) == 1) {
            pw3.I(new Date().getTime());
            pw3.O(0);
        }
    }

    public final /* synthetic */ void f(Activity activity, boolean z, a aVar, View view) {
        h(activity);
        if (z) {
            return;
        }
        aVar.dismiss();
    }

    public final /* synthetic */ void g(Activity activity) {
        new m42().U(new a95$a(this, activity));
    }

    public void h(Context context) {
        i(context, context.getPackageName(), null);
    }

    public void i(Context context, String str, String str2) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + str));
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            e.getMessage();
            j(context);
        }
    }

    public void j(Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://bitdynamic.ai/"));
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public void k(Activity activity) {
        new Thread(new w85(this, activity)).start();
    }

    public void l(Activity activity) {
        if (new Date().compareTo(new Date(pw3.k() + 86400000)) == 1) {
            k(activity);
        }
    }
}
