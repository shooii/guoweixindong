package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface$OnClickListener;
import android.content.DialogInterface$OnKeyListener;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ListAdapter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a {
    public final AlertController$b a;
    public final int b;

    public a$a(Context context, int i) {
        this.a = new AlertController$b(new ContextThemeWrapper(context, a.m(context, i)));
        this.b = i;
    }

    public a$a a(ListAdapter listAdapter, DialogInterface$OnClickListener dialogInterface$OnClickListener) {
        AlertController$b alertController$b = this.a;
        alertController$b.w = listAdapter;
        alertController$b.x = dialogInterface$OnClickListener;
        return this;
    }

    public a$a b(boolean z) {
        this.a.r = z;
        return this;
    }

    public a$a c(View view) {
        this.a.g = view;
        return this;
    }

    public a create() {
        a aVar = new a(this.a.a, this.b);
        this.a.a(aVar.f);
        aVar.setCancelable(this.a.r);
        if (this.a.r) {
            aVar.setCanceledOnTouchOutside(true);
        }
        aVar.setOnCancelListener(this.a.s);
        aVar.setOnDismissListener(this.a.t);
        DialogInterface$OnKeyListener dialogInterface$OnKeyListener = this.a.u;
        if (dialogInterface$OnKeyListener != null) {
            aVar.setOnKeyListener(dialogInterface$OnKeyListener);
        }
        return aVar;
    }

    public a$a d(Drawable drawable) {
        this.a.d = drawable;
        return this;
    }

    public a$a e(DialogInterface$OnKeyListener dialogInterface$OnKeyListener) {
        this.a.u = dialogInterface$OnKeyListener;
        return this;
    }

    public a$a f(ListAdapter listAdapter, int i, DialogInterface$OnClickListener dialogInterface$OnClickListener) {
        AlertController$b alertController$b = this.a;
        alertController$b.w = listAdapter;
        alertController$b.x = dialogInterface$OnClickListener;
        alertController$b.I = i;
        alertController$b.H = true;
        return this;
    }

    public Context getContext() {
        return this.a.a;
    }

    public a$a setNegativeButton(int i, DialogInterface$OnClickListener dialogInterface$OnClickListener) {
        AlertController$b alertController$b = this.a;
        alertController$b.l = alertController$b.a.getText(i);
        this.a.n = dialogInterface$OnClickListener;
        return this;
    }

    public a$a setPositiveButton(int i, DialogInterface$OnClickListener dialogInterface$OnClickListener) {
        AlertController$b alertController$b = this.a;
        alertController$b.i = alertController$b.a.getText(i);
        this.a.k = dialogInterface$OnClickListener;
        return this;
    }

    public a$a setTitle(CharSequence charSequence) {
        this.a.f = charSequence;
        return this;
    }

    public a$a setView(View view) {
        AlertController$b alertController$b = this.a;
        alertController$b.z = view;
        alertController$b.y = 0;
        alertController$b.E = false;
        return this;
    }

    public a$a(Context context) {
        this(context, a.m(context, 0));
    }
}
