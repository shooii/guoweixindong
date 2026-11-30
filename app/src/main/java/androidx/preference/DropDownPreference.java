package androidx.preference;

import android.R$layout;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.AdapterView$OnItemSelectedListener;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import defpackage.g04;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DropDownPreference extends ListPreference {
    public final Context O;
    public final ArrayAdapter P;
    public Spinner Q;
    public final AdapterView$OnItemSelectedListener R;

    public DropDownPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.R = new DropDownPreference$a(this);
        this.O = context;
        this.P = P();
        Q();
    }

    public ArrayAdapter P() {
        return new ArrayAdapter(this.O, R$layout.simple_spinner_dropdown_item);
    }

    public final void Q() {
        this.P.clear();
        if (L() != null) {
            for (CharSequence charSequence : L()) {
                this.P.add(charSequence.toString());
            }
        }
    }

    @Override // androidx.preference.Preference
    public void w() {
        super.w();
        ArrayAdapter arrayAdapter = this.P;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    public void y() {
        this.Q.performClick();
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g04.c);
    }
}
