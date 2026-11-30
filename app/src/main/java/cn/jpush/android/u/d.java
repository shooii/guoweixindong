package cn.jpush.android.u;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.FrameLayout$LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout$LayoutParams;
import android.widget.RelativeLayout$LayoutParams;
import android.widget.TextView;
import cn.jpush.android.ad.p;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.ui.RoundedImageView;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d extends e {
    private TextView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private ImageView k;
    private ImageView l;
    private View m;
    private View n;
    private View o;
    private View p;
    private FrameLayout q;
    private RoundedImageView r;
    private RoundedImageView s;

    public d(Context context, cn.jpush.android.t.a aVar, cn.jpush.android.d.d dVar, int i) {
        super(context, aVar, dVar, i);
    }

    private void l() {
        this.r.setVisibility(8);
        GradientDrawable gradientDrawable = (GradientDrawable) this.o.getBackground();
        gradientDrawable.mutate();
        gradientDrawable.setCornerRadius(p.a(this.d, 15));
    }

    @Override // cn.jpush.android.u.e
    public void a() {
        this.r = (RoundedImageView) b("image");
        this.l = (ImageView) b("img_bottom_close");
        this.k = (ImageView) b("img_top_close");
        this.s = (RoundedImageView) b("image_only");
        this.j = (TextView) b("btn_two");
        this.i = (TextView) b("btn_one");
        this.h = (TextView) b("text_content");
        this.g = (TextView) b("text_title");
        this.m = b("content_view");
        this.q = (FrameLayout) b("frame");
        this.n = b("margeview");
        this.o = b("bg_view");
        this.p = b("btn_parent_view");
        this.h.setMovementMethod(ScrollingMovementMethod.getInstance());
        this.h.setMaxHeight(b(150));
    }

    @Override // cn.jpush.android.u.e
    public String b() {
        return "jpush_interstitial";
    }

    @Override // cn.jpush.android.u.b
    public void c() {
        if (((e) this).f != null) {
            ((e) this).f = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0100 A[Catch: all -> 0x01c0, TryCatch #0 {all -> 0x01c0, blocks: (B:3:0x000a, B:6:0x004c, B:8:0x007a, B:15:0x0103, B:17:0x0110, B:20:0x0117, B:22:0x0127, B:24:0x012d, B:27:0x0134, B:29:0x0144, B:31:0x014b, B:33:0x0151, B:40:0x015e, B:42:0x0174, B:44:0x017a, B:46:0x0180, B:49:0x0187, B:52:0x0195, B:54:0x01b4, B:53:0x01ab, B:56:0x01ba, B:36:0x0157, B:41:0x016a, B:28:0x013f, B:21:0x0122, B:9:0x0093, B:11:0x00bc, B:13:0x00c6, B:14:0x0100), top: B:61:0x000a }] */
    @Override // cn.jpush.android.u.b
    public void d() {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject;
        ImageView imageView;
        try {
            JSONObject jSONObject2 = new JSONObject(this.b.i);
            int iA = a(30);
            RelativeLayout$LayoutParams relativeLayout$LayoutParams = (RelativeLayout$LayoutParams) this.q.getLayoutParams();
            relativeLayout$LayoutParams.leftMargin = iA;
            relativeLayout$LayoutParams.rightMargin = iA;
            this.q.setLayoutParams(relativeLayout$LayoutParams);
            RelativeLayout$LayoutParams relativeLayout$LayoutParams2 = (RelativeLayout$LayoutParams) this.k.getLayoutParams();
            relativeLayout$LayoutParams2.rightMargin = iA;
            this.k.setLayoutParams(relativeLayout$LayoutParams2);
            int i = this.e;
            RoundedImageView roundedImageView = this.s;
            if (21 == i) {
                roundedImageView.setVisibility(0);
                FrameLayout$LayoutParams frameLayout$LayoutParams = (FrameLayout$LayoutParams) this.s.getLayoutParams();
                frameLayout$LayoutParams.width = a(315);
                frameLayout$LayoutParams.height = b(292);
                this.s.setLayoutParams(frameLayout$LayoutParams);
                this.r.setRadius(45, 45, 45, 45);
                this.m.setVisibility(8);
                if (jSONObject2.has("image")) {
                    a(this.s, jSONObject2.getString("image"), jSONObject2.optJSONObject("click"), 1, a(315), b(292));
                }
            } else {
                roundedImageView.setVisibility(8);
                this.m.setVisibility(0);
                LinearLayout$LayoutParams linearLayout$LayoutParams = (LinearLayout$LayoutParams) this.n.getLayoutParams();
                linearLayout$LayoutParams.leftMargin = a(22);
                linearLayout$LayoutParams.rightMargin = a(21);
                this.n.setLayoutParams(linearLayout$LayoutParams);
                if (jSONObject2.has("image")) {
                    String strOptString = jSONObject2.optString("image");
                    if (TextUtils.isEmpty(strOptString)) {
                        l();
                    } else {
                        this.r.setVisibility(0);
                        a(this.r, strOptString, jSONObject2.optJSONObject("click"), 1, a(22), a(22));
                        LinearLayout$LayoutParams linearLayout$LayoutParams2 = (LinearLayout$LayoutParams) this.r.getLayoutParams();
                        linearLayout$LayoutParams2.height = b(142);
                        linearLayout$LayoutParams2.width = a(315);
                        this.r.setLayoutParams(linearLayout$LayoutParams2);
                        this.r.setRadius(45, 45, 0, 0);
                    }
                } else {
                    l();
                }
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("interstitial");
            if (jSONObject3.has("title")) {
                JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("title");
                if (jSONObjectOptJSONObject == null) {
                    return;
                }
                this.g.setVisibility(0);
                a(this.g, jSONObjectOptJSONObject, -1);
            } else {
                this.g.setVisibility(8);
            }
            if (jSONObject3.has("content")) {
                JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("content");
                if (jSONObjectOptJSONObject2 == null) {
                    return;
                }
                this.h.setVisibility(0);
                a(this.h, jSONObjectOptJSONObject2, -1);
            } else {
                this.h.setVisibility(8);
            }
            if (jSONObject3.has("close_location")) {
                int iOptInt = jSONObject3.optInt("close_location", 1);
                if (iOptInt == 1) {
                    imageView = this.l;
                } else {
                    imageView = iOptInt == 2 ? this.k : null;
                }
                if (imageView == null) {
                    return;
                }
                imageView.setVisibility(0);
                imageView.setOnClickListener(new d$1(this));
            } else {
                this.l.setVisibility(8);
                this.k.setVisibility(8);
            }
            if (jSONObject3.has("buttons") && (jSONArrayOptJSONArray = jSONObject3.optJSONArray("buttons")) != null && jSONArrayOptJSONArray.length() > 0) {
                this.p.setVisibility(0);
                int length = jSONArrayOptJSONArray.length();
                TextView textView = this.i;
                if (length > 1) {
                    textView.setVisibility(0);
                    a(this.i, (JSONObject) jSONArrayOptJSONArray.get(0), 4);
                    jSONObject = (JSONObject) jSONArrayOptJSONArray.get(1);
                } else {
                    textView.setVisibility(8);
                    jSONObject = (JSONObject) jSONArrayOptJSONArray.get(0);
                }
                a(this.j, jSONObject, 5);
                return;
            }
            this.p.setVisibility(8);
        } catch (Throwable th) {
            Logger.d("BaseInAppWrapper", "interstitial bindDataToView throwable=" + th);
        }
    }
}
