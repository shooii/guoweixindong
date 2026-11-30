package cn.jpush.android.u;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.View$OnClickListener;
import android.widget.FrameLayout$LayoutParams;
import android.widget.ImageView;
import android.widget.TextView;
import cn.jpush.android.helper.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c extends e {
    private ImageView g;
    private ImageView h;
    private TextView i;
    private View j;

    public c(Context context, cn.jpush.android.t.a aVar, cn.jpush.android.d.d dVar, int i) {
        super(context, aVar, dVar, i);
    }

    @Override // cn.jpush.android.u.e
    public void a() {
        this.h = (ImageView) b("image");
        this.i = (TextView) b("btn_countdown");
        this.g = (ImageView) b("image_close");
        this.j = b("countdown_container");
    }

    @Override // cn.jpush.android.u.e
    public String b() {
        return "jpush_full";
    }

    @Override // cn.jpush.android.u.b
    public void d() {
        View view;
        View$OnClickListener c_2;
        try {
            JSONObject jSONObject = new JSONObject(this.b.i);
            int i = this.e;
            ImageView imageView = this.g;
            if (31 == i) {
                imageView.setVisibility(0);
                this.i.setVisibility(8);
                view = this.g;
                c_2 = new c$1(this);
            } else {
                imageView.setVisibility(8);
                this.i.setVisibility(0);
                FrameLayout$LayoutParams frameLayout$LayoutParams = (FrameLayout$LayoutParams) this.j.getLayoutParams();
                frameLayout$LayoutParams.width = a(140);
                this.j.setLayoutParams(frameLayout$LayoutParams);
                a(this.i, jSONObject.getJSONObject("full"), 3);
                view = this.i;
                c_2 = new c$2(this);
            }
            view.setOnClickListener(c_2);
            String string = jSONObject.getString("image");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("click");
            DisplayMetrics displayMetrics = this.d.getResources().getDisplayMetrics();
            a(this.h, string, jSONObjectOptJSONObject, 1, displayMetrics.widthPixels, displayMetrics.heightPixels);
        } catch (Throwable th) {
            Logger.d("BaseInAppWrapper", "full bindDataToView throwable=" + th);
        }
    }

    @Override // cn.jpush.android.u.e, cn.jpush.android.u.b
    public void g() {
        a(this.i);
    }

    @Override // cn.jpush.android.u.b
    public void c() {
    }
}
