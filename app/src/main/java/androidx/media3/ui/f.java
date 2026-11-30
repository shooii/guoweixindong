package androidx.media3.ui;

import android.content.Context;
import android.text.Layout$Alignment;
import android.util.AttributeSet;
import android.util.Base64;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.d42;
import defpackage.f85;
import defpackage.i70;
import defpackage.ir4;
import defpackage.vl0;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f extends FrameLayout implements SubtitleView$a {
    public final a a;
    public final WebView b;
    public List c;
    public i70 d;
    public float e;
    public int f;
    public float g;

    public f(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = Collections.EMPTY_LIST;
        this.d = i70.g;
        this.e = 0.0533f;
        this.f = 0;
        this.g = 0.08f;
        a aVar = new a(context, attributeSet);
        this.a = aVar;
        f$a f_a = new f$a(this, context, attributeSet);
        this.b = f_a;
        f_a.setBackgroundColor(0);
        f_a.getSettings().setAllowContentAccess(false);
        addView(aVar);
        addView(f_a);
    }

    public static int b(int i) {
        if (i != 1) {
            return i != 2 ? 0 : -100;
        }
        return -50;
    }

    public static String c(Layout$Alignment layout$Alignment) {
        if (layout$Alignment == null) {
            return "center";
        }
        int i = f$b.a[layout$Alignment.ordinal()];
        if (i != 1) {
            return i != 2 ? "center" : "end";
        }
        return "start";
    }

    public static String d(i70 i70Var) {
        int i = i70Var.d;
        if (i == 1) {
            return f85.F("1px 1px 0 %1$s, 1px -1px 0 %1$s, -1px 1px 0 %1$s, -1px -1px 0 %1$s", d42.b(i70Var.e));
        }
        if (i == 2) {
            return f85.F("0.1em 0.12em 0.15em %s", d42.b(i70Var.e));
        }
        if (i != 3) {
            return i != 4 ? "unset" : f85.F("-0.05em -0.05em 0.15em %s", d42.b(i70Var.e));
        }
        return f85.F("0.06em 0.08em 0.15em %s", d42.b(i70Var.e));
    }

    public static String f(int i) {
        if (i != 1) {
            return i != 2 ? "horizontal-tb" : "vertical-lr";
        }
        return "vertical-rl";
    }

    public static String h(vl0 vl0Var) {
        float f = vl0Var.q;
        if (f == BitmapDescriptorFactory.HUE_RED) {
            return "";
        }
        int i = vl0Var.p;
        return f85.F("%s(%.2fdeg)", (i == 2 || i == 1) ? "skewY" : "skewX", Float.valueOf(f));
    }

    @Override // androidx.media3.ui.SubtitleView$a
    public void a(List list, i70 i70Var, float f, int i, float f2) {
        this.d = i70Var;
        this.e = f;
        this.f = i;
        this.g = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            vl0 vl0Var = (vl0) list.get(i2);
            if (vl0Var.d != null) {
                arrayList.add(vl0Var);
            } else {
                arrayList2.add(vl0Var);
            }
        }
        if (!this.c.isEmpty() || !arrayList2.isEmpty()) {
            this.c = arrayList2;
            i();
        }
        this.a.a(arrayList, i70Var, f, i, f2);
        invalidate();
    }

    public final String e(int i, float f) {
        float f2 = ir4.f(i, f, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        return f2 == -3.4028235E38f ? "unset" : f85.F("%.2fpx", Float.valueOf(f2 / getContext().getResources().getDisplayMetrics().density));
    }

    public void g() {
        this.b.destroy();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:28:0x0107  */
    /* JADX WARN: Code duplicated, block: B:31:0x0122  */
    /* JADX WARN: Code duplicated, block: B:32:0x0125  */
    /* JADX WARN: Code duplicated, block: B:35:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x013c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0146  */
    /* JADX WARN: Code duplicated, block: B:43:0x014c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0159  */
    /* JADX WARN: Code duplicated, block: B:54:0x0183  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x01db  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f7  */
    public final void i() {
        float f;
        String strF;
        int iB;
        boolean z;
        String str;
        float f2;
        String strF2;
        int i;
        int i2;
        String str2;
        String str3;
        Object obj;
        String str4;
        d$b d_bA;
        Layout$Alignment layout$Alignment;
        String str5;
        boolean z2;
        StringBuilder sb = new StringBuilder();
        float f3 = 1.2f;
        sb.append(f85.F("<body><div style='-webkit-user-select:none;position:fixed;top:0;bottom:0;left:0;right:0;color:%s;font-size:%s;line-height:%.2f;text-shadow:%s;'>", d42.b(this.d.a), e(this.f, this.e), Float.valueOf(1.2f), d(this.d)));
        HashMap map = new HashMap();
        map.put(d42.a("default_bg"), f85.F("background-color:%s;", d42.b(this.d.b)));
        int i3 = 0;
        while (i3 < this.c.size()) {
            vl0 vl0Var = (vl0) this.c.get(i3);
            float f4 = vl0Var.h;
            float f5 = f4 != -3.4028235E38f ? f4 * 100.0f : 50.0f;
            int iB2 = b(vl0Var.i);
            float f6 = vl0Var.e;
            float f7 = f3;
            if (f6 != -3.4028235E38f) {
                if (vl0Var.f != 1) {
                    String strF3 = f85.F("%.2f%%", Float.valueOf(f6 * 100.0f));
                    int i4 = vl0Var.p;
                    int i5 = vl0Var.g;
                    iB = i4 == 1 ? -b(i5) : b(i5);
                    f = -3.4028235E38f;
                    str = strF3;
                    z = false;
                } else {
                    f = -3.4028235E38f;
                    if (f6 >= BitmapDescriptorFactory.HUE_RED) {
                        strF = f85.F("%.2fem", Float.valueOf(f6 * f7));
                        z = false;
                        iB = 0;
                    } else {
                        strF = f85.F("%.2fem", Float.valueOf(((-f6) - 1.0f) * f7));
                        iB = 0;
                        z = true;
                    }
                }
                f2 = vl0Var.j;
                if (f2 != f) {
                    strF2 = f85.F("%.2f%%", Float.valueOf(f2 * 100.0f));
                } else {
                    strF2 = "fit-content";
                }
                String str6 = strF2;
                String strC = c(vl0Var.b);
                String strF4 = f(vl0Var.p);
                String strE = e(vl0Var.n, vl0Var.o);
                if (vl0Var.l) {
                    i = vl0Var.m;
                } else {
                    i = this.d.c;
                }
                String strB = d42.b(i);
                i2 = vl0Var.p;
                str2 = "right";
                if (i2 != 1) {
                    if (z) {
                        str2 = "left";
                    }
                    str3 = str2;
                    obj = "top";
                } else if (i2 != 2) {
                    obj = "left";
                    str3 = z ? "bottom" : "top";
                } else {
                    if (!z) {
                        str2 = "left";
                    }
                    str3 = str2;
                    obj = "top";
                }
                if (i2 != 2 || i2 == 1) {
                    str4 = "height";
                    int i6 = iB;
                    iB = iB2;
                    iB2 = i6;
                } else {
                    str4 = "width";
                }
                String str7 = str4;
                d_bA = d.a(vl0Var.a, getContext().getResources().getDisplayMetrics().density);
                for (String str8 : map.keySet()) {
                    str5 = (String) map.put(str8, (String) map.get(str8));
                    if (str5 != null || str5.equals(map.get(str8))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fw3.s(z2);
                }
                sb.append(f85.F("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i3), obj, Float.valueOf(f5), str3, str, str7, str6, strC, strF4, strE, strB, Integer.valueOf(iB2), Integer.valueOf(iB), h(vl0Var)));
                sb.append(f85.F("<span class='%s'>", "default_bg"));
                layout$Alignment = vl0Var.c;
                if (layout$Alignment != null) {
                    sb.append(f85.F("<span style='display:inline-block; text-align:%s;'>", c(layout$Alignment)));
                    sb.append(d_bA.a);
                    sb.append("</span>");
                } else {
                    sb.append(d_bA.a);
                }
                sb.append("</span></div>");
                i3++;
                f3 = f7;
            } else {
                f = -3.4028235E38f;
                strF = f85.F("%.2f%%", Float.valueOf((1.0f - this.g) * 100.0f));
                iB = -100;
                z = false;
            }
            str = strF;
            f2 = vl0Var.j;
            if (f2 != f) {
                strF2 = f85.F("%.2f%%", Float.valueOf(f2 * 100.0f));
            } else {
                strF2 = "fit-content";
            }
            String str9 = strF2;
            String strC2 = c(vl0Var.b);
            String strF5 = f(vl0Var.p);
            String strE2 = e(vl0Var.n, vl0Var.o);
            if (vl0Var.l) {
                i = vl0Var.m;
            } else {
                i = this.d.c;
            }
            String strB2 = d42.b(i);
            i2 = vl0Var.p;
            str2 = "right";
            if (i2 != 1) {
                if (z) {
                    str2 = "left";
                }
                str3 = str2;
                obj = "top";
            } else if (i2 != 2) {
                obj = "left";
                str3 = z ? "bottom" : "top";
            } else {
                if (!z) {
                    str2 = "left";
                }
                str3 = str2;
                obj = "top";
            }
            if (i2 != 2) {
                str4 = "height";
                int i7 = iB;
                iB = iB2;
                iB2 = i7;
            } else {
                str4 = "height";
                int i8 = iB;
                iB = iB2;
                iB2 = i8;
            }
            String str10 = str4;
            d_bA = d.a(vl0Var.a, getContext().getResources().getDisplayMetrics().density);
            while (r10.hasNext()) {
                str5 = (String) map.put(str8, (String) map.get(str8));
                if (str5 != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                fw3.s(z2);
            }
            sb.append(f85.F("<div style='position:absolute;z-index:%s;%s:%.2f%%;%s:%s;%s:%s;text-align:%s;writing-mode:%s;font-size:%s;background-color:%s;transform:translate(%s%%,%s%%)%s;'>", Integer.valueOf(i3), obj, Float.valueOf(f5), str3, str, str10, str9, strC2, strF5, strE2, strB2, Integer.valueOf(iB2), Integer.valueOf(iB), h(vl0Var)));
            sb.append(f85.F("<span class='%s'>", "default_bg"));
            layout$Alignment = vl0Var.c;
            if (layout$Alignment != null) {
                sb.append(f85.F("<span style='display:inline-block; text-align:%s;'>", c(layout$Alignment)));
                sb.append(d_bA.a);
                sb.append("</span>");
            } else {
                sb.append(d_bA.a);
            }
            sb.append("</span></div>");
            i3++;
            f3 = f7;
        }
        sb.append("</div></body></html>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("<html><head><style>");
        for (String str11 : map.keySet()) {
            sb2.append(str11);
            sb2.append("{");
            sb2.append((String) map.get(str11));
            sb2.append("}");
        }
        sb2.append("</style></head>");
        sb.insert(0, (CharSequence) sb2);
        this.b.loadData(Base64.encodeToString(sb.toString().getBytes(StandardCharsets.UTF_8), 1), "text/html", "base64");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.c.isEmpty()) {
            return;
        }
        i();
    }

    public f(Context context) {
        this(context, null);
    }
}
