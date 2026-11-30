package defpackage;

import android.R$attr;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ls2$b extends ArrayAdapter {
    public ColorStateList a;
    public ColorStateList b;
    public final /* synthetic */ ls2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls2$b(ls2 ls2Var, Context context, int i, String[] strArr) {
        super(context, i, strArr);
        this.c = ls2Var;
        f();
    }

    public final ColorStateList a() {
        if (!c() || !d()) {
            return null;
        }
        int[] iArr = {R$attr.state_hovered, -16842919};
        int[] iArr2 = {R$attr.state_selected, -16842919};
        return new ColorStateList(new int[][]{iArr2, iArr, new int[0]}, new int[]{ps2.d(ls2.d(this.c), ls2.e(this.c).getColorForState(iArr2, 0)), ps2.d(ls2.d(this.c), ls2.e(this.c).getColorForState(iArr, 0)), ls2.d(this.c)});
    }

    public final Drawable b() {
        if (!c()) {
            return null;
        }
        ColorDrawable colorDrawable = new ColorDrawable(ls2.d(this.c));
        if (this.b == null) {
            return colorDrawable;
        }
        n31.n(colorDrawable, this.a);
        return new RippleDrawable(this.b, colorDrawable, null);
    }

    public final boolean c() {
        return ls2.d(this.c) != 0;
    }

    public final boolean d() {
        return ls2.e(this.c) != null;
    }

    public final ColorStateList e() {
        if (!d()) {
            return null;
        }
        int[] iArr = {R$attr.state_pressed};
        return new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{ls2.e(this.c).getColorForState(iArr, 0), 0});
    }

    public void f() {
        this.b = e();
        this.a = a();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            va5.f0(textView, this.c.getText().toString().contentEquals(textView.getText()) ? b() : null);
        }
        return view2;
    }
}
