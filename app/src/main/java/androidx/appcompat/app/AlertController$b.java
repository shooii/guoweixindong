package androidx.appcompat.app;

import android.R$id;
import android.content.Context;
import android.content.DialogInterface$OnCancelListener;
import android.content.DialogInterface$OnClickListener;
import android.content.DialogInterface$OnDismissListener;
import android.content.DialogInterface$OnKeyListener;
import android.content.DialogInterface$OnMultiChoiceClickListener;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView$OnItemSelectedListener;
import android.widget.ListAdapter;
import android.widget.SimpleCursorAdapter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AlertController$b {
    public int A;
    public int B;
    public int C;
    public int D;
    public boolean[] F;
    public boolean G;
    public boolean H;
    public DialogInterface$OnMultiChoiceClickListener J;
    public Cursor K;
    public String L;
    public String M;
    public AdapterView$OnItemSelectedListener N;
    public final Context a;
    public final LayoutInflater b;
    public Drawable d;
    public CharSequence f;
    public View g;
    public CharSequence h;
    public CharSequence i;
    public Drawable j;
    public DialogInterface$OnClickListener k;
    public CharSequence l;
    public Drawable m;
    public DialogInterface$OnClickListener n;
    public CharSequence o;
    public Drawable p;
    public DialogInterface$OnClickListener q;
    public DialogInterface$OnCancelListener s;
    public DialogInterface$OnDismissListener t;
    public DialogInterface$OnKeyListener u;
    public CharSequence[] v;
    public ListAdapter w;
    public DialogInterface$OnClickListener x;
    public int y;
    public View z;
    public int c = 0;
    public int e = 0;
    public boolean E = false;
    public int I = -1;
    public boolean O = true;
    public boolean r = true;

    public AlertController$b(Context context) {
        this.a = context;
        this.b = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public void a(AlertController alertController) {
        AlertController alertController2;
        View view = this.g;
        if (view != null) {
            alertController.k(view);
        } else {
            CharSequence charSequence = this.f;
            if (charSequence != null) {
                alertController.p(charSequence);
            }
            Drawable drawable = this.d;
            if (drawable != null) {
                alertController.m(drawable);
            }
            int i = this.c;
            if (i != 0) {
                alertController.l(i);
            }
            int i2 = this.e;
            if (i2 != 0) {
                alertController.l(alertController.c(i2));
            }
        }
        CharSequence charSequence2 = this.h;
        if (charSequence2 != null) {
            alertController.n(charSequence2);
        }
        CharSequence charSequence3 = this.i;
        if (charSequence3 == null && this.j == null) {
            alertController2 = alertController;
        } else {
            alertController.j(-1, charSequence3, this.k, null, this.j);
            alertController2 = alertController;
        }
        CharSequence charSequence4 = this.l;
        if (charSequence4 != null || this.m != null) {
            alertController2.j(-2, charSequence4, this.n, null, this.m);
        }
        CharSequence charSequence5 = this.o;
        if (charSequence5 != null || this.p != null) {
            alertController2.j(-3, charSequence5, this.q, null, this.p);
        }
        if (this.v != null || this.K != null || this.w != null) {
            b(alertController2);
        }
        View view2 = this.z;
        if (view2 != null) {
            if (this.E) {
                alertController2.s(view2, this.A, this.B, this.C, this.D);
                return;
            } else {
                alertController2.r(view2);
                return;
            }
        }
        int i3 = this.y;
        if (i3 != 0) {
            alertController2.q(i3);
        }
    }

    public final void b(AlertController alertController) {
        AlertController$b alertController$b;
        AlertController alertController2;
        ListAdapter alertController$d;
        AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) this.b.inflate(alertController.L, (ViewGroup) null);
        if (!this.G) {
            alertController$b = this;
            alertController2 = alertController;
            int i = alertController$b.H ? alertController2.N : alertController2.O;
            if (alertController$b.K != null) {
                alertController$d = new SimpleCursorAdapter(alertController$b.a, i, alertController$b.K, new String[]{alertController$b.L}, new int[]{R$id.text1});
            } else {
                alertController$d = alertController$b.w;
                if (alertController$d == null) {
                    alertController$d = new AlertController$d(alertController$b.a, i, R$id.text1, alertController$b.v);
                }
            }
        } else if (this.K == null) {
            alertController$b = this;
            alertController$d = new AlertController$b$a(alertController$b, this.a, alertController.M, R$id.text1, this.v, alertController$RecycleListView);
            alertController$RecycleListView = alertController$RecycleListView;
            alertController2 = alertController;
        } else {
            alertController$b = this;
            alertController2 = alertController;
            alertController$d = new AlertController$b$b(alertController$b, alertController$b.a, alertController$b.K, false, alertController$RecycleListView, alertController2);
        }
        alertController2.H = alertController$d;
        alertController2.I = alertController$b.I;
        if (alertController$b.x != null) {
            alertController$RecycleListView.setOnItemClickListener(new AlertController$b$c(alertController$b, alertController2));
        } else if (alertController$b.J != null) {
            alertController$RecycleListView.setOnItemClickListener(new AlertController$b$d(alertController$b, alertController$RecycleListView, alertController2));
        }
        AdapterView$OnItemSelectedListener adapterView$OnItemSelectedListener = alertController$b.N;
        if (adapterView$OnItemSelectedListener != null) {
            alertController$RecycleListView.setOnItemSelectedListener(adapterView$OnItemSelectedListener);
        }
        if (alertController$b.H) {
            alertController$RecycleListView.setChoiceMode(1);
        } else if (alertController$b.G) {
            alertController$RecycleListView.setChoiceMode(2);
        }
        alertController2.g = alertController$RecycleListView;
    }
}
