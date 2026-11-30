package cn.jpush.android.u;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import cn.jpush.android.ad.g;
import cn.jpush.android.ad.i;
import cn.jpush.android.ad.p;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.helper.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class e extends b {
    protected View f;

    public e(Context context, cn.jpush.android.t.a aVar, cn.jpush.android.d.d dVar, int i) {
        super(context, aVar, dVar, i);
    }

    private void d(int i) {
        long j;
        if (i == 1) {
            j = 4000;
        } else if (i == 2) {
            j = 4011;
        } else if (i == 3) {
            j = 4012;
        } else if (i != 4) {
            j = i != 5 ? -1L : 4013L;
        } else {
            j = 4014;
        }
        a(j);
    }

    private int e(int i) {
        if (i != 2) {
            return i != 3 ? 17 : 5;
        }
        return 3;
    }

    public abstract void a();

    public void a(TextView textView, JSONObject jSONObject, int i) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        try {
            String strOptString = jSONObject.optString("text");
            if (jSONObject.has("duration")) {
                textView.setText((jSONObject.optInt("duration") / 1000) + "s" + strOptString);
            } else {
                textView.setText(strOptString);
            }
            if (jSONObject.has("style") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("style")) != null && jSONArrayOptJSONArray.length() == 4) {
                if (jSONArrayOptJSONArray.optInt(0) == 1) {
                    textView.setTypeface(Typeface.DEFAULT_BOLD);
                }
                int iOptInt = jSONArrayOptJSONArray.optInt(1);
                if (iOptInt > 0) {
                    textView.setTextSize(iOptInt);
                }
                int iOptInt2 = jSONArrayOptJSONArray.optInt(2);
                if (iOptInt2 > 0) {
                    textView.setGravity(e(iOptInt2));
                }
                String strOptString2 = jSONArrayOptJSONArray.optString(3);
                if (!TextUtils.isEmpty(strOptString2) && strOptString2.startsWith("#")) {
                    textView.setTextColor(Color.parseColor(strOptString2));
                }
            }
            if (jSONObject.has("click") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("click")) != null) {
                textView.setOnClickListener(new e$1(this, jSONObjectOptJSONObject.optInt("type"), jSONObjectOptJSONObject.optString("action"), i));
            }
            if (jSONObject.has("bg_color")) {
                String strOptString3 = jSONObject.optString("bg_color");
                if (TextUtils.isEmpty(strOptString3) || !strOptString3.startsWith("#")) {
                    return;
                }
                ((GradientDrawable) textView.getBackground()).setColor(Color.parseColor(strOptString3));
            }
        } catch (Throwable th) {
            Logger.d("BaseInAppWrapper", "native updateTextView throwable=" + th);
        }
    }

    public final <T extends View> T b(String str) {
        int identifier = this.d.getResources().getIdentifier(str, "id", this.d.getPackageName());
        if (identifier <= 0) {
            tk5.a("view id=\"", str, "\" not found, check layout.xml or not confused keep it");
            return null;
        }
        T t = (T) this.f.findViewById(identifier);
        if (t != null) {
            return t;
        }
        tk5.a("view id=\"", str, "\" not found, check layout.xml or not confused keep it");
        return null;
    }

    public abstract String b();

    @Override // cn.jpush.android.u.b
    public boolean f() {
        long j;
        try {
            this.f = a(b());
            try {
                a();
                return true;
            } catch (Throwable th) {
                Logger.ke("BaseInAppWrapper", "findViewByName throwable =" + th.getMessage());
                j = 3014;
                a(j);
                return false;
            }
        } catch (Throwable th2) {
            Logger.ke("BaseInAppWrapper", "inflateLayout throwable " + th2.getMessage());
            j = 3013;
        }
    }

    @Override // cn.jpush.android.u.b
    public View e() {
        return this.f;
    }

    @Override // cn.jpush.android.u.b
    public void g() {
    }

    public void a(int i, String str, int i2) {
        String str2;
        if (i == 1 || i == 2) {
            cn.jpush.android.k.a.a(this.d, this.b);
            str2 = str;
            a(i, i.a().a(this.d, -1, str2, (String) null, (String) null));
        } else {
            str2 = str;
        }
        cn.jpush.android.x.b.a(this.d, JPushInterface.ACTION_IN_APP_MSG_CLICK, this.b, (Intent) null, str2);
        b$a b_a = this.a;
        if (b_a != null) {
            b_a.a(this.d, e(), this.b);
        }
        d(i2);
    }

    private void a(int i, boolean z) {
        long j;
        if (i == 1) {
            j = z ? 4004L : 4003L;
        } else if (i != 2) {
            j = -1;
        } else {
            j = z ? 4002L : 4001L;
        }
        a(j);
    }

    private void a(long j) {
        Logger.d("BaseInAppWrapper", "report code=" + j);
        if (j > 0) {
            cn.jpush.android.helper.d.a(this.d, this.b.d, j, 4);
        }
    }

    public void a(ImageView imageView, String str, JSONObject jSONObject, int i, int i2, int i3) {
        try {
            if (!TextUtils.isEmpty(str)) {
                imageView.setImageBitmap(g.a(str, i2, i3));
            }
            if (jSONObject != null) {
                imageView.setOnClickListener(new e$2(this, jSONObject.optInt("type"), jSONObject.optString("action"), i));
            }
        } catch (Throwable th) {
            Logger.d("BaseInAppWrapper", "native updateImage throwable=" + th);
        }
    }

    public void a(TextView textView) {
        String string = textView.getText().toString();
        int iB = p.b(string);
        if (iB <= 1) {
            this.a.a(this.d, this.f, this.b);
            return;
        }
        textView.setText(string.replace("" + iB, "" + (iB - 1)));
    }

    public View a(String str) {
        int identifier = this.d.getResources().getIdentifier(str, "layout", this.d.getPackageName());
        if (identifier <= 0) {
            tk5.a("\"", str, ".xml\" not found,please check res-layout file!!");
            return null;
        }
        View viewInflate = LayoutInflater.from(this.d).inflate(identifier, (ViewGroup) null);
        if (viewInflate != null) {
            return viewInflate;
        }
        tk5.a("\"", str, ".xml\" not found,please check res-layout file!!");
        return null;
    }
}
