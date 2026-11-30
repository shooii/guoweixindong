package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$mipmap;
import net.bitdynamic.bitdynamicapp.R$string;
import net.bitdynamic.bitdynamicapp.component.TSwitchView;
import net.bitdynamic.bitdynamicapp.model.ThirdAppModel;
import net.bitdynamic.bitdynamicapp.view.LanguageActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class sl0 {
    public mm0 a;
    public d3 b;
    public Activity c;
    public TextView d;
    public TextView e;
    public int f = 0;

    public sl0(Activity activity, d3 d3Var) {
        this.c = activity;
        this.b = d3Var;
    }

    public static /* synthetic */ void a(ry4 ry4Var, Activity activity, AdapterView adapterView, View view, int i, long j) {
        ThirdAppModel thirdAppModel;
        if (i < 0 || i >= ry4Var.getCount() || (thirdAppModel = (ThirdAppModel) ry4Var.getItem(i)) == null) {
            return;
        }
        ty4.b(activity, thirdAppModel.getPackageName());
    }

    public static /* synthetic */ void b(sl0 sl0Var, View view) {
        sl0Var.l(view);
    }

    public static /* synthetic */ void d(sl0 sl0Var, View view) {
        sl0Var.k(view);
    }

    public static /* synthetic */ void e(sl0 sl0Var, View view) {
        sl0Var.m(view);
    }

    public static /* synthetic */ void f(sl0 sl0Var, View view) {
        sl0Var.j(view);
    }

    public void g() {
        mm0 mm0Var = this.a;
        if (mm0Var == null || !mm0Var.isShowing()) {
            return;
        }
        this.a.dismiss();
        this.a = null;
    }

    public final List h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ThirdAppModel("WhatsApp", R$mipmap.r0, ThirdAppModel.WHATSAPP));
        arrayList.add(new ThirdAppModel("Line", R$mipmap.Y, ThirdAppModel.LINE));
        arrayList.add(new ThirdAppModel("KakaoTalk", R$mipmap.W, ThirdAppModel.KAKAOTALK));
        arrayList.add(new ThirdAppModel("Telegram", R$mipmap.m0, ThirdAppModel.TELEGRAM));
        arrayList.add(new ThirdAppModel("Instagram", R$mipmap.U, ThirdAppModel.INSTAGRAM));
        arrayList.add(new ThirdAppModel("Messenger", R$mipmap.f0, ThirdAppModel.MESSENGER));
        arrayList.add(new ThirdAppModel("WeChat", R$mipmap.q0, ThirdAppModel.WECHAT));
        arrayList.add(new ThirdAppModel("Gmail", R$mipmap.x, ThirdAppModel.GMAIL));
        return arrayList;
    }

    public final List i() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ThirdAppModel("TikTok", R$mipmap.Q, ThirdAppModel.TIKTOK));
        arrayList.add(new ThirdAppModel("Amazon ", R$mipmap.z, ThirdAppModel.AMAZON));
        arrayList.add(new ThirdAppModel("Shopee", R$mipmap.M, ThirdAppModel.SHOPEE));
        arrayList.add(new ThirdAppModel("Lazada", R$mipmap.F, ThirdAppModel.LAZADA));
        arrayList.add(new ThirdAppModel("Instagram", R$mipmap.E, ThirdAppModel.INSTAGRAM));
        arrayList.add(new ThirdAppModel("Facebook ", R$mipmap.C, ThirdAppModel.FACEBOOK));
        arrayList.add(new ThirdAppModel("YouTube", R$mipmap.T, ThirdAppModel.YOUTUBE));
        arrayList.add(new ThirdAppModel("WeChat", R$mipmap.S, ThirdAppModel.WECHAT));
        return arrayList;
    }

    public final /* synthetic */ void j(View view) {
        g();
    }

    public final /* synthetic */ void k(View view) {
        g();
    }

    public final /* synthetic */ void l(View view) {
        n(true);
    }

    public final /* synthetic */ void m(View view) {
        n(false);
    }

    public final void n(boolean z) {
        Intent intent = new Intent(this.c, (Class<?>) LanguageActivity.class);
        intent.putExtra("side", z);
        if (this.f == 1) {
            intent.putExtra("isQwenLive", true);
        }
        this.b.a(intent);
    }

    public void o(cj2 cj2Var) {
        TextView textView = this.d;
        if (textView == null || cj2Var == null) {
            return;
        }
        textView.setText(cj2Var.getName());
    }

    public void p(int i) {
        this.f = i;
    }

    public void q(cj2 cj2Var) {
        TextView textView = this.e;
        if (textView == null || cj2Var == null) {
            return;
        }
        textView.setText(cj2Var.getName());
    }

    public void r(Activity activity) {
        g();
        View viewInflate = LayoutInflater.from(activity).inflate(R$layout.j0, (ViewGroup) null);
        viewInflate.findViewById(R$id.a1).setOnClickListener(new ml0(this));
        TSwitchView tSwitchView = (TSwitchView) viewInflate.findViewById(R$id.e6);
        tSwitchView.setOn(true);
        tSwitchView.setOnSwitchChangedListener(new nl0());
        ((TextView) viewInflate.findViewById(R$id.a9)).setText(activity.getString(this.f == 1 ? R$string.H0 : R$string.v));
        viewInflate.findViewById(R$id.v4).setOnClickListener(new ol0(this));
        viewInflate.findViewById(R$id.P3).setOnClickListener(new pl0(this));
        viewInflate.findViewById(R$id.z4).setOnClickListener(new ql0(this));
        this.d = (TextView) viewInflate.findViewById(R$id.R7);
        this.e = (TextView) viewInflate.findViewById(R$id.G8);
        if (this.f == 1) {
            cj2 cj2VarK = ej2.k();
            cj2 cj2VarL = ej2.l();
            if (cj2VarK != null) {
                this.d.setText(cj2VarK.getName());
            }
            if (cj2VarL != null) {
                this.e.setText(cj2VarL.getName());
            }
        } else {
            cj2 cj2VarG = ej2.g();
            cj2 cj2VarH = ej2.h();
            if (cj2VarG != null) {
                this.d.setText(cj2VarG.getName());
            }
            if (cj2VarH != null) {
                this.e.setText(cj2VarH.getName());
            }
        }
        GridView gridView = (GridView) viewInflate.findViewById(R$id.H);
        ry4 ry4Var = new ry4(activity, this.f == 1 ? i() : h());
        gridView.setAdapter((ListAdapter) ry4Var);
        gridView.setOnItemClickListener(new rl0(ry4Var, activity));
        mm0 mm0Var = new mm0(activity, viewInflate);
        this.a = mm0Var;
        mm0Var.show();
    }

    public static /* synthetic */ void c(boolean z) {
    }
}
