package androidx.preference;

import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView$OnItemSelectedListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DropDownPreference$a implements AdapterView$OnItemSelectedListener {
    public final /* synthetic */ DropDownPreference a;

    public DropDownPreference$a(DropDownPreference dropDownPreference) {
        this.a = dropDownPreference;
    }

    @Override // android.widget.AdapterView$OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        if (i >= 0) {
            String string = this.a.N()[i].toString();
            if (string.equals(this.a.getValue()) || !this.a.a(string)) {
                return;
            }
            this.a.setValue(string);
        }
    }

    @Override // android.widget.AdapterView$OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }
}
