package cn.jpush.android.u;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout$LayoutParams;
import android.widget.RelativeLayout$LayoutParams;
import android.widget.TextView;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.ui.RoundedImageView;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends e {
    private View g;
    private RoundedImageView h;
    private RoundedImageView i;
    private TextView j;
    private TextView k;
    private View l;
    private View m;

    public a(Context context, cn.jpush.android.t.a aVar, cn.jpush.android.d.d dVar, int i) {
        super(context, aVar, dVar, i);
    }

    @Override // cn.jpush.android.u.e
    public void a() {
        this.g = b("banner_content");
        this.h = (RoundedImageView) b("image_only");
        this.j = (TextView) b("text_content");
        this.k = (TextView) b("text_title");
        this.i = (RoundedImageView) b("image_small");
        this.l = b("banner");
        this.m = b("bg_view");
    }

    @Override // cn.jpush.android.u.e
    public String b() {
        return "jpush_banner";
    }

    @Override // cn.jpush.android.u.b
    public void d() {
        try {
            JSONObject jSONObject = new JSONObject(this.b.i);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("click");
            FrameLayout$LayoutParams frameLayout$LayoutParams = (FrameLayout$LayoutParams) this.l.getLayoutParams();
            frameLayout$LayoutParams.leftMargin = a(14);
            frameLayout$LayoutParams.width = a(345);
            frameLayout$LayoutParams.rightMargin = a(14);
            if (jSONObjectOptJSONObject != null) {
                ((e) this).f.setOnClickListener(new a$1(this, jSONObjectOptJSONObject.optInt("type"), jSONObjectOptJSONObject.optString("action")));
            }
            if (11 == this.e) {
                frameLayout$LayoutParams.height = b(92);
                this.l.setLayoutParams(frameLayout$LayoutParams);
                this.m.setVisibility(8);
                this.h.setVisibility(0);
                String string = jSONObject.getString("image");
                this.h.setRadius(45, 45, 45, 45);
                a(this.h, string, null, -1, -1, -1);
                return;
            }
            a aVar = this;
            aVar.m.setVisibility(0);
            aVar.h.setVisibility(8);
            aVar.l.setLayoutParams(frameLayout$LayoutParams);
            RelativeLayout$LayoutParams relativeLayout$LayoutParams = (RelativeLayout$LayoutParams) aVar.g.getLayoutParams();
            relativeLayout$LayoutParams.leftMargin = aVar.a(17);
            relativeLayout$LayoutParams.rightMargin = aVar.a(19);
            relativeLayout$LayoutParams.topMargin = aVar.b(15);
            relativeLayout$LayoutParams.bottomMargin = aVar.b(12);
            aVar.g.setLayoutParams(relativeLayout$LayoutParams);
            JSONObject jSONObject2 = jSONObject.getJSONObject("banner");
            try {
                if (jSONObject2.has("small_image")) {
                    String strOptString = jSONObject2.optString("small_image");
                    boolean zIsEmpty = TextUtils.isEmpty(strOptString);
                    RoundedImageView roundedImageView = aVar.i;
                    if (zIsEmpty) {
                        roundedImageView.setVisibility(8);
                    } else {
                        roundedImageView.setVisibility(0);
                        RelativeLayout$LayoutParams relativeLayout$LayoutParams2 = (RelativeLayout$LayoutParams) aVar.i.getLayoutParams();
                        relativeLayout$LayoutParams2.width = aVar.a(42);
                        relativeLayout$LayoutParams2.height = aVar.a(42);
                        aVar.i.setLayoutParams(relativeLayout$LayoutParams2);
                        aVar.i.setRadius(0, 0, 0, 0);
                        aVar.a(aVar.i, strOptString, null, -1, -1, -1);
                        aVar = aVar;
                    }
                } else {
                    aVar.i.setVisibility(8);
                }
                aVar.a(aVar.k, jSONObject2.getJSONObject("title"), -1);
                aVar.a(aVar.j, jSONObject2.getJSONObject("content"), -1);
            } catch (Throwable th) {
                Logger.d("BaseInAppWrapper", "banner bindDataToView throwable=" + th);
            }
        } catch (Throwable th2) {
            Logger.d("BaseInAppWrapper", "banner bindDataToView throwable=" + th2);
        }
    }

    @Override // cn.jpush.android.u.b
    public void c() {
    }
}
