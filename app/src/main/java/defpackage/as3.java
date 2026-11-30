package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.b;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$drawable;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$mipmap;
import net.bitdynamic.bitdynamicapp.R$string;
import net.bitdynamic.bitdynamicapp.model.AppCategoryModel;
import net.bitdynamic.bitdynamicapp.view.AvatarSelectActivity;
import net.bitdynamic.bitdynamicapp.view.DeviceGuideActivity;
import net.bitdynamic.bitdynamicapp.view.FaqActivity;
import net.bitdynamic.bitdynamicapp.view.HelpSupportActivity;
import net.bitdynamic.bitdynamicapp.view.LanguageActivity;
import net.bitdynamic.bitdynamicapp.view.MessageListActivity;
import net.bitdynamic.bitdynamicapp.view.ServerNodeActivity;
import net.bitdynamic.bitdynamicapp.view.ServerSupportActivity;
import net.bitdynamic.bitdynamicapp.view.SettingActivity;
import net.bitdynamic.bitdynamicapp.view.WarrantyServiceActivity;
import net.bitdynamic.bitdynamicapp.view.WebViewActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class as3 extends ws1 {
    public ViewPager2 f0;
    public TextView g0;
    public TextView h0;
    public TextView i0;
    public LinearLayout j0;
    public cb k0;
    public d3 l0;
    public int m0 = (int) (Resources.getSystem().getDisplayMetrics().density * 10.0f);
    public int n0 = (int) (Resources.getSystem().getDisplayMetrics().density * 20.0f);
    public ImageView o0;

    private /* synthetic */ void A2(View view) {
        try {
            if (m() != null) {
                p11.j(m(), 1000);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private /* synthetic */ void B2(View view) {
        L2(SettingActivity.class);
    }

    private /* synthetic */ void C2(View view) {
        L2(DeviceGuideActivity.class);
    }

    private /* synthetic */ void D2(View view) {
        L2(FaqActivity.class);
    }

    private /* synthetic */ void E2(View view) {
        L2(HelpSupportActivity.class);
    }

    private /* synthetic */ void F2(View view) {
        L2(ServerNodeActivity.class);
    }

    private /* synthetic */ void G2(View view) {
        L2(MessageListActivity.class);
    }

    private void L2(Class cls) {
        try {
            if (m() != null) {
                K1(new Intent((Context) m(), (Class<?>) cls));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void M2() {
        this.l0 = t1(new c3(), new ir3(this));
    }

    public static /* synthetic */ void O1(as3 as3Var, View view) {
        as3Var.B2(view);
    }

    private void O2() {
        new Thread(new br3(this)).start();
    }

    public static /* synthetic */ void P1(as3 as3Var, EditText editText, a aVar, View view) {
        as3Var.K2(editText, aVar, view);
    }

    public static /* synthetic */ void Q1(as3 as3Var) {
        as3Var.J2();
    }

    public static /* synthetic */ void R1(as3 as3Var, String str) {
        as3Var.x2(str);
    }

    public static /* synthetic */ void S1(as3 as3Var, View view) {
        as3Var.y2(view);
    }

    public static /* synthetic */ void T1(as3 as3Var, View view) {
        as3Var.C2(view);
    }

    public static /* synthetic */ void U1(as3 as3Var, List list) {
        as3Var.s2(list);
    }

    public static /* synthetic */ void V1(as3 as3Var, View view) {
        as3Var.F2(view);
    }

    public static /* synthetic */ void W1(as3 as3Var, View view) {
        as3Var.t2(view);
    }

    public static /* synthetic */ void X1(as3 as3Var, View view) {
        as3Var.D2(view);
    }

    public static /* synthetic */ void Y1(as3 as3Var, cj2 cj2Var) {
        as3Var.H2(cj2Var);
    }

    public static /* synthetic */ void Z1(as3 as3Var, View view) {
        as3Var.w2(view);
    }

    public static /* synthetic */ void b2(as3 as3Var, View view) {
        as3Var.E2(view);
    }

    public static /* synthetic */ void c2(as3 as3Var, View view) {
        as3Var.G2(view);
    }

    public static /* synthetic */ void d2(a aVar, View view) {
        aVar.dismiss();
    }

    public static /* synthetic */ void e2(as3 as3Var, v2 v2Var) {
        as3Var.I2(v2Var);
    }

    public static /* synthetic */ void f2(as3 as3Var, View view) {
        as3Var.v2(view);
    }

    public static /* synthetic */ void g2(View view, Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
    }

    public static /* synthetic */ void h2(as3 as3Var, View view) {
        as3Var.A2(view);
    }

    public static /* synthetic */ void i2(as3 as3Var, int i, AppCategoryModel appCategoryModel) {
        as3Var.r2(i, appCategoryModel);
    }

    public static /* synthetic */ void j2(as3 as3Var, View view) {
        as3Var.z2(view);
    }

    public static /* synthetic */ void k2(as3 as3Var, View view) {
        as3Var.u2(view);
    }

    public static /* bridge */ /* synthetic */ void l2(as3 as3Var) {
        as3Var.n2();
    }

    public static /* bridge */ /* synthetic */ void m2(as3 as3Var) {
        as3Var.O2();
    }

    private void n2() {
        String strE = pw3.e();
        String strD = pw3.d();
        TextView textView = this.g0;
        if (strE == null) {
            strE = "";
        }
        textView.setText(strE);
        this.h0.setText(strD);
    }

    private void p2(View view) {
        this.o0 = (ImageView) view.findViewById(R$id.R0);
        this.f0 = view.findViewById(R$id.C9);
        this.g0 = (TextView) view.findViewById(R$id.o6);
        this.h0 = (TextView) view.findViewById(R$id.n6);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.C3);
        this.i0 = (TextView) view.findViewById(R$id.o7);
        TextView textView = (TextView) view.findViewById(R$id.u6);
        ImageView imageView = (ImageView) view.findViewById(R$id.D1);
        if (pw3.m() != null && !fy1.o.equals(pw3.m())) {
            imageView.setVisibility(0);
        }
        textView.setText(String.format("%s(%s)", fy1.o, "" + fy1.p));
        this.i0.setText(gj2.e());
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R$id.J4);
        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(R$id.Z2);
        LinearLayout linearLayout4 = (LinearLayout) view.findViewById(R$id.K4);
        ((LinearLayout) view.findViewById(R$id.e5)).setOnClickListener(new mr3(this));
        linearLayout.setOnClickListener(new vr3(this));
        linearLayout2.setOnClickListener(new wr3(this));
        linearLayout3.setOnClickListener(new xr3(this));
        linearLayout4.setOnClickListener(new cr3(this));
        ((LinearLayout) view.findViewById(R$id.h3)).setOnClickListener(new dr3(this));
        view.findViewById(R$id.v3).setOnClickListener(new er3(this));
        view.findViewById(R$id.A3).setOnClickListener(new fr3(this));
        LinearLayout linearLayout5 = (LinearLayout) view.findViewById(R$id.I4);
        this.j0 = linearLayout5;
        linearLayout5.setOnClickListener(new gr3(this));
        View viewFindViewById = view.findViewById(R$id.t9);
        view.findViewById(R$id.b4).setOnClickListener(new hr3(this));
        n2();
        q2();
        o2(view);
        xg4.f().d().h(this, new qr3(viewFindViewById));
        this.h0.setOnClickListener(new rr3(this));
        this.o0.setOnClickListener(new sr3(this));
        xg4.f().u().h(this, new tr3(this));
        view.findViewById(R$id.i5).setOnClickListener(new ur3(this));
    }

    private /* synthetic */ void t2(View view) {
        try {
            if (m() != null) {
                if (pw3.m() == null || fy1.o.equals(pw3.m())) {
                    new a95().h(m());
                } else {
                    new a95().k(m());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private /* synthetic */ void u2(View view) {
        Q2();
    }

    private /* synthetic */ void v2(View view) {
        P2();
    }

    private /* synthetic */ void w2(View view) {
        L2(AvatarSelectActivity.class);
    }

    private /* synthetic */ void y2(View view) {
        L2(WarrantyServiceActivity.class);
    }

    private /* synthetic */ void z2(View view) {
        R2();
    }

    public void D0(boolean z) {
        super.D0(z);
        if (z) {
            return;
        }
        n2();
    }

    public final /* synthetic */ void H2(cj2 cj2Var) {
        this.i0.setText(cj2Var.getEnName());
    }

    public final /* synthetic */ void I2(v2 v2Var) {
        Intent intentA;
        if (v2Var.b() != -1 || (intentA = v2Var.a()) == null) {
            return;
        }
        try {
            v1().runOnUiThread(new lr3(this, (cj2) intentA.getSerializableExtra("language")));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void J2() {
        m42 m42Var = new m42();
        m42Var.o();
        m42Var.u(new as3$a(this));
    }

    public final /* synthetic */ void K2(EditText editText, a aVar, View view) {
        N2(editText.getText().toString().trim());
        aVar.dismiss();
    }

    public final void N2(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        new m42().m(str, pw3.w(), new as3$b(this));
    }

    public void O0() {
        super.O0();
        O2();
    }

    public final void P2() {
        View viewInflate = LayoutInflater.from(m()).inflate(R$layout.h1, (ViewGroup) null);
        a aVarD = p11.d(m(), viewInflate);
        ((TextView) viewInflate.findViewById(R$id.e7)).setText(W(R$string.Y0));
        TextView textView = (TextView) viewInflate.findViewById(R$id.Y6);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.Z6);
        textView2.setText(W(R$string.r));
        EditText editText = (EditText) viewInflate.findViewById(R$id.x);
        editText.setText(pw3.d());
        textView2.setOnClickListener(new jr3(this, editText, aVarD));
        textView.setOnClickListener(new kr3(aVarD));
        aVarD.show();
    }

    public final void Q2() {
        Intent intent = new Intent((Context) v1(), (Class<?>) LanguageActivity.class);
        intent.putExtra("locale", true);
        this.l0.a(intent);
    }

    public final void R2() {
        K1(new Intent((Context) v1(), (Class<?>) ServerSupportActivity.class));
    }

    public final void o2(View view) {
        try {
            RecyclerView recyclerViewFindViewById = view.findViewById(R$id.B5);
            recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(m()));
            cb cbVar = new cb(m());
            this.k0 = cbVar;
            recyclerViewFindViewById.setAdapter(cbVar);
            this.k0.E(new nr3(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
        xg4.f().b().h(this, new or3(this));
    }

    public final void q2() {
        this.f0.setAdapter(new qw2(v1()));
        this.f0.setClipToPadding(false);
        this.f0.setClipChildren(false);
        this.f0.setOffscreenPageLimit(3);
        ViewPager2 viewPager2 = this.f0;
        int i = this.n0;
        viewPager2.setPadding(i, 0, i, 0);
        this.f0.setPageTransformer(new b(this.m0));
        ck2.a().b().h(this, new pr3());
    }

    public final /* synthetic */ void r2(int i, AppCategoryModel appCategoryModel) {
        JSONObject object;
        if (appCategoryModel == null || TextUtils.isEmpty(appCategoryModel.getUrl()) || m() == null) {
            return;
        }
        Intent intent = new Intent((Context) m(), (Class<?>) WebViewActivity.class);
        intent.putExtra("webViewUrl", appCategoryModel.getUrl());
        intent.putExtra("webViewTitle", appCategoryModel.getName());
        String parameter = appCategoryModel.getParameter();
        if (parameter != null && (object = JSON.parseObject(parameter)) != null && object.getBooleanValue("addtoken")) {
            intent.putExtra("token", pw3.c());
        }
        K1(intent);
    }

    public final /* synthetic */ void s2(List list) {
        if (list != null) {
            try {
                cb cbVar = this.k0;
                if (cbVar != null) {
                    cbVar.B(list);
                    this.k0.l();
                    LinearLayout linearLayout = this.j0;
                    if (linearLayout != null) {
                        linearLayout.setBackgroundResource(list.isEmpty() ? R$drawable.w : R$drawable.u);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public View x0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R$layout.z0, viewGroup, false);
        p2(viewInflate);
        M2();
        return viewInflate;
    }

    public final /* synthetic */ void x2(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bumptech.glide.a.t(this).s(str).H0(com.bumptech.glide.a.t(this).r(Integer.valueOf(R$mipmap.g0))).h(R$mipmap.g0).c().y0(this.o0);
    }

    public static /* synthetic */ void a2(List list) {
    }
}
