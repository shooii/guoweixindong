package defpackage;

import android.R$attr;
import android.content.Context;
import android.content.DialogInterface$OnClickListener;
import android.content.DialogInterface$OnKeyListener;
import android.content.res.ColorStateList;
import android.content.res.Resources$Theme;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import android.widget.ListAdapter;
import androidx.appcompat.app.a;
import androidx.appcompat.app.a$a;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class js2 extends a$a {
    public static final int e = i04.a;
    public static final int f = m24.a;
    public static final int g = i04.q;
    public Drawable c;
    public final Rect d;

    public js2(Context context, int i) {
        super(g(context), i(context, i));
        Context context2 = getContext();
        Resources$Theme theme = context2.getTheme();
        int i2 = e;
        int i3 = f;
        this.d = qs2.a(context2, i2, i3);
        int iB = ps2.b(context2, i04.k, getClass().getCanonicalName());
        ts2 ts2Var = new ts2(context2, (AttributeSet) null, i2, i3);
        ts2Var.E(context2);
        ts2Var.O(ColorStateList.valueOf(iB));
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(R$attr.dialogCornerRadius, typedValue, true);
        float dimension = typedValue.getDimension(getContext().getResources().getDisplayMetrics());
        if (typedValue.type == 5 && dimension >= BitmapDescriptorFactory.HUE_RED) {
            ts2Var.M(dimension);
        }
        this.c = ts2Var;
    }

    public static Context g(Context context) {
        int iH = h(context);
        Context contextC = ws2.c(context, null, e, f);
        return iH == 0 ? contextC : new ok0(contextC, iH);
    }

    public static int h(Context context) {
        TypedValue typedValueA = ks2.a(context, g);
        if (typedValueA == null) {
            return 0;
        }
        return typedValueA.data;
    }

    public static int i(Context context, int i) {
        return i == 0 ? h(context) : i;
    }

    @Override // androidx.appcompat.app.a$a
    public /* bridge */ /* synthetic */ a$a a(ListAdapter listAdapter, DialogInterface$OnClickListener dialogInterface$OnClickListener) {
        return j(listAdapter, dialogInterface$OnClickListener);
    }

    @Override // androidx.appcompat.app.a$a
    public /* bridge */ /* synthetic */ a$a b(boolean z) {
        return k(z);
    }

    @Override // androidx.appcompat.app.a$a
    public /* bridge */ /* synthetic */ a$a c(View view) {
        return l(view);
    }

    @Override // androidx.appcompat.app.a$a
    public a create() {
        a aVarCreate = super.create();
        Window window = aVarCreate.getWindow();
        View decorView = window.getDecorView();
        ts2 ts2Var = this.c;
        if (ts2Var instanceof ts2) {
            ts2Var.N(va5.t(decorView));
        }
        window.setBackgroundDrawable(qs2.b(this.c, this.d));
        decorView.setOnTouchListener(new r92(aVarCreate, this.d));
        return aVarCreate;
    }

    @Override // androidx.appcompat.app.a$a
    public /* bridge */ /* synthetic */ a$a d(Drawable drawable) {
        return m(drawable);
    }

    @Override // androidx.appcompat.app.a$a
    public /* bridge */ /* synthetic */ a$a e(DialogInterface$OnKeyListener dialogInterface$OnKeyListener) {
        return o(dialogInterface$OnKeyListener);
    }

    @Override // androidx.appcompat.app.a$a
    public /* bridge */ /* synthetic */ a$a f(ListAdapter listAdapter, int i, DialogInterface$OnClickListener dialogInterface$OnClickListener) {
        return q(listAdapter, i, dialogInterface$OnClickListener);
    }

    public js2 j(ListAdapter listAdapter, DialogInterface$OnClickListener dialogInterface$OnClickListener) {
        return (js2) super.a(listAdapter, dialogInterface$OnClickListener);
    }

    public js2 k(boolean z) {
        return (js2) super.b(z);
    }

    public js2 l(View view) {
        return (js2) super.c(view);
    }

    public js2 m(Drawable drawable) {
        return (js2) super.d(drawable);
    }

    public js2 n(int i, DialogInterface$OnClickListener dialogInterface$OnClickListener) {
        return (js2) super.setNegativeButton(i, dialogInterface$OnClickListener);
    }

    public js2 o(DialogInterface$OnKeyListener dialogInterface$OnKeyListener) {
        return (js2) super.e(dialogInterface$OnKeyListener);
    }

    public js2 p(int i, DialogInterface$OnClickListener dialogInterface$OnClickListener) {
        return (js2) super.setPositiveButton(i, dialogInterface$OnClickListener);
    }

    public js2 q(ListAdapter listAdapter, int i, DialogInterface$OnClickListener dialogInterface$OnClickListener) {
        return (js2) super.f(listAdapter, i, dialogInterface$OnClickListener);
    }

    public js2 r(CharSequence charSequence) {
        return (js2) super.setTitle(charSequence);
    }

    public js2 s(View view) {
        return (js2) super.setView(view);
    }

    @Override // androidx.appcompat.app.a$a
    public /* bridge */ /* synthetic */ a$a setNegativeButton(int i, DialogInterface$OnClickListener dialogInterface$OnClickListener) {
        return n(i, dialogInterface$OnClickListener);
    }

    @Override // androidx.appcompat.app.a$a
    public /* bridge */ /* synthetic */ a$a setPositiveButton(int i, DialogInterface$OnClickListener dialogInterface$OnClickListener) {
        return p(i, dialogInterface$OnClickListener);
    }

    @Override // androidx.appcompat.app.a$a
    public /* bridge */ /* synthetic */ a$a setTitle(CharSequence charSequence) {
        return r(charSequence);
    }

    @Override // androidx.appcompat.app.a$a
    public /* bridge */ /* synthetic */ a$a setView(View view) {
        return s(view);
    }

    public js2(Context context) {
        this(context, 0);
    }
}
