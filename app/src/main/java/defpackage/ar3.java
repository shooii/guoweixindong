package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build$VERSION;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View$OnClickListener;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class ar3 {
    public static void A(Activity activity) {
        if (!lq3.c()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new cj2(activity.getString(R$string.y1), activity.getString(R$string.z1), "", ""));
            D(activity, arrayList, new mq3(activity));
        } else {
            u(activity, activity.getString(R$string.I1) + activity.getString(R$string.y1) + ", " + activity.getString(R$string.z1));
        }
    }

    public static void B(Activity activity) {
        if (!lq3.d()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new cj2(activity.getString(R$string.B1), activity.getString(R$string.C1), "", ""));
            D(activity, arrayList, new tq3(activity));
        } else {
            u(activity, activity.getString(R$string.I1) + activity.getString(R$string.B1) + ", " + activity.getString(R$string.C1));
        }
    }

    public static void C(Activity activity, View$OnClickListener view$OnClickListener) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cj2(activity.getString(R$string.E1), activity.getString(R$string.D1), "", ""));
        D(activity, arrayList, view$OnClickListener);
    }

    public static void D(Activity activity, List list, View$OnClickListener view$OnClickListener) {
        View viewInflate = LayoutInflater.from(activity).inflate(R$layout.k1, (ViewGroup) null);
        a aVarD = p11.d(activity, viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R$id.e7);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.Y6);
        TextView textView3 = (TextView) viewInflate.findViewById(R$id.Z6);
        textView.setText(activity.getString(R$string.A1));
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R$id.u5);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(activity));
        recyclerViewFindViewById.setAdapter(new kq3(activity, list));
        textView3.setText(activity.getString(R$string.r));
        textView3.setOnClickListener(new wq3(aVarD, view$OnClickListener));
        textView2.setOnClickListener(new xq3(aVarD));
        aVarD.show();
    }

    public static void E(Activity activity, View$OnClickListener view$OnClickListener) {
        if (!lq3.e()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new cj2(activity.getString(R$string.G1), activity.getString(R$string.H1), "", ""));
            G(activity, arrayList, new pq3(view$OnClickListener));
        }
        view$OnClickListener.onClick(null);
    }

    public static void F(Activity activity) {
        if (!lq3.c()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new cj2(activity.getString(R$string.r1), activity.getString(R$string.s1), "", ""));
            arrayList.add(new cj2(activity.getString(R$string.y1), activity.getString(R$string.z1), "", ""));
            D(activity, arrayList, new vq3(activity));
            return;
        }
        u(activity, activity.getString(R$string.I1) + activity.getString(R$string.r1) + "、" + activity.getString(R$string.y1) + ", " + activity.getString(R$string.z1));
    }

    public static void G(Activity activity, List list, View$OnClickListener view$OnClickListener) {
        View viewInflate = LayoutInflater.from(activity).inflate(R$layout.l1, (ViewGroup) null);
        a aVarD = p11.d(activity, viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R$id.e7);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.Z6);
        textView.setText(activity.getString(R$string.A1));
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R$id.u5);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(activity));
        recyclerViewFindViewById.setAdapter(new kq3(activity, list));
        textView2.setText(activity.getString(R$string.r));
        textView2.setOnClickListener(new qq3(aVarD, view$OnClickListener));
        aVarD.setCancelable(false);
        aVarD.setCanceledOnTouchOutside(false);
        aVarD.show();
    }

    public static /* synthetic */ void a(Activity activity, View view) {
        s2.l(activity, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 2008);
    }

    public static /* synthetic */ void b(a aVar, View$OnClickListener view$OnClickListener, View view) {
        aVar.dismiss();
        view$OnClickListener.onClick(view);
    }

    public static /* synthetic */ void c(Activity activity, View view) {
        s2.l(activity, new String[]{"android.permission.RECORD_AUDIO"}, 2005);
    }

    public static /* synthetic */ void d(Activity activity, View view) {
        s2.l(activity, new String[]{"android.permission.CAMERA"}, 2006);
    }

    public static /* synthetic */ void e(a aVar, Activity activity, View view) {
        aVar.dismiss();
        w(activity);
    }

    public static /* synthetic */ void f(a aVar, View view) {
        aVar.dismiss();
    }

    public static /* synthetic */ void g(Activity activity, View view) {
        s2.l(activity, new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"}, 2007);
    }

    public static /* synthetic */ void h(a aVar, View$OnClickListener view$OnClickListener, View view) {
        aVar.dismiss();
        view$OnClickListener.onClick(view);
    }

    public static /* synthetic */ void i(a aVar, View view) {
        aVar.dismiss();
    }

    public static /* synthetic */ void j(Activity activity, View view) {
        s2.l(activity, new String[]{"android.permission.RECORD_AUDIO", "android.permission.CAMERA"}, 2010);
    }

    public static /* synthetic */ void k(View$OnClickListener view$OnClickListener, View view) {
        lq3.f(true);
        view$OnClickListener.onClick(view);
    }

    public static /* synthetic */ void l(Activity activity, View view) {
        s2.l(activity, new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 2008);
    }

    public static /* synthetic */ void m(a aVar, Activity activity, View view) {
        aVar.dismiss();
        Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
        activity.startActivity(intent);
    }

    public static /* synthetic */ void n(a aVar, View view) {
        aVar.dismiss();
    }

    public static boolean o(Activity activity) {
        return mk0.a(activity, "android.permission.RECORD_AUDIO") == 0;
    }

    public static boolean p(Activity activity) {
        if (Build$VERSION.SDK_INT >= 31) {
            return mk0.a(activity, "android.permission.BLUETOOTH_SCAN") == 0 && mk0.a(activity, "android.permission.BLUETOOTH_CONNECT") == 0;
        }
        return r(activity);
    }

    public static boolean q(Activity activity) {
        return mk0.a(activity, "android.permission.CAMERA") == 0;
    }

    public static boolean r(Activity activity) {
        return mk0.a(activity, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    public static boolean s(Activity activity) {
        return mk0.a(activity, "android.permission.RECORD_AUDIO") == 0 && mk0.a(activity, "android.permission.CAMERA") == 0;
    }

    public static void t(Activity activity, String str) {
        View viewInflate = LayoutInflater.from(activity).inflate(R$layout.k0, (ViewGroup) null);
        a aVarD = p11.d(activity, viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R$id.e7);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.a7);
        TextView textView3 = (TextView) viewInflate.findViewById(R$id.Y6);
        TextView textView4 = (TextView) viewInflate.findViewById(R$id.Z6);
        textView2.setVisibility(0);
        textView2.setText(str);
        textView.setText(activity.getString(R$string.F1));
        textView4.setText(activity.getString(R$string.m0));
        textView4.setTextColor(activity.getColor(R$color.o));
        textView4.setOnClickListener(new rq3(aVarD, activity));
        textView3.setOnClickListener(new sq3(aVarD));
        aVarD.show();
    }

    public static void u(Activity activity, String str) {
        View viewInflate = LayoutInflater.from(activity).inflate(R$layout.k0, (ViewGroup) null);
        a aVarD = p11.d(activity, viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R$id.e7);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.a7);
        TextView textView3 = (TextView) viewInflate.findViewById(R$id.Y6);
        TextView textView4 = (TextView) viewInflate.findViewById(R$id.Z6);
        textView2.setVisibility(0);
        textView2.setText(str);
        textView.setText(activity.getString(R$string.F1));
        textView4.setText(activity.getString(R$string.m0));
        textView4.setTextColor(activity.getColor(R$color.o));
        textView4.setOnClickListener(new nq3(aVarD, activity));
        textView3.setOnClickListener(new oq3(aVarD));
        aVarD.show();
    }

    public static void v(int i, String[] strArr, int[] iArr) {
        if (i == 2005) {
            try {
                if (strArr.length <= 0 || iArr.length <= 0) {
                    return;
                }
                Arrays.toString(strArr);
                Arrays.toString(iArr);
                if (!"android.permission.RECORD_AUDIO".equals(strArr[0]) || iArr[0] == 0) {
                    return;
                }
                lq3.g(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void w(Activity activity) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", activity.getPackageName(), null));
        activity.startActivity(intent);
    }

    public static void x(Activity activity) {
        if (!lq3.a()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new cj2(activity.getString(R$string.r1), activity.getString(R$string.s1), "", ""));
            D(activity, arrayList, new uq3(activity));
        } else {
            u(activity, activity.getString(R$string.I1) + activity.getString(R$string.r1) + ", " + activity.getString(R$string.s1));
        }
    }

    public static void y(Activity activity) {
        if (!lq3.d()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new cj2(activity.getString(R$string.B1), activity.getString(R$string.x1), "", ""));
            D(activity, arrayList, new zq3(activity));
        } else {
            u(activity, activity.getString(R$string.I1) + activity.getString(R$string.B1) + ", " + activity.getString(R$string.x1));
        }
    }

    public static void z(Activity activity) {
        if (!lq3.b()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new cj2(activity.getString(R$string.t1), activity.getString(R$string.u1), "", ""));
            arrayList.add(new cj2(activity.getString(R$string.v1), activity.getString(R$string.w1), "", ""));
            D(activity, arrayList, new yq3(activity));
            return;
        }
        u(activity, activity.getString(R$string.I1) + activity.getString(R$string.t1) + ", " + activity.getString(R$string.x1));
    }
}
