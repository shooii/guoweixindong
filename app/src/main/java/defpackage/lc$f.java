package defpackage;

import android.content.DialogInterface;
import android.content.DialogInterface$OnClickListener;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.a;
import androidx.appcompat.app.a$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lc$f implements lc$j, DialogInterface$OnClickListener {
    public a a;
    public ListAdapter b;
    public CharSequence c;
    public final /* synthetic */ lc d;

    public lc$f(lc lcVar) {
        this.d = lcVar;
    }

    @Override // defpackage.lc$j
    public boolean a() {
        a aVar = this.a;
        if (aVar != null) {
            return aVar.isShowing();
        }
        return false;
    }

    @Override // defpackage.lc$j
    public int b() {
        return 0;
    }

    @Override // defpackage.lc$j
    public void d(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.lc$j
    public void dismiss() {
        a aVar = this.a;
        if (aVar != null) {
            aVar.dismiss();
            this.a = null;
        }
    }

    @Override // defpackage.lc$j
    public CharSequence e() {
        return this.c;
    }

    @Override // defpackage.lc$j
    public Drawable f() {
        return null;
    }

    @Override // defpackage.lc$j
    public void g(CharSequence charSequence) {
        this.c = charSequence;
    }

    @Override // defpackage.lc$j
    public void h(int i) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.lc$j
    public void i(int i) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // defpackage.lc$j
    public void j(int i, int i2) {
        if (this.b == null) {
            return;
        }
        a$a a_a = new a$a(this.d.getPopupContext());
        CharSequence charSequence = this.c;
        if (charSequence != null) {
            a_a.setTitle(charSequence);
        }
        a aVarCreate = a_a.f(this.b, this.d.getSelectedItemPosition(), this).create();
        this.a = aVarCreate;
        ListView listViewL = aVarCreate.l();
        lc$d.d(listViewL, i);
        lc$d.c(listViewL, i2);
        this.a.show();
    }

    @Override // defpackage.lc$j
    public int k() {
        return 0;
    }

    @Override // defpackage.lc$j
    public void l(ListAdapter listAdapter) {
        this.b = listAdapter;
    }

    @Override // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.d.setSelection(i);
        if (this.d.getOnItemClickListener() != null) {
            this.d.performItemClick(null, i, this.b.getItemId(i));
        }
        dismiss();
    }

    @Override // defpackage.lc$j
    public void p(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }
}
