package defpackage;

import android.app.DatePickerDialog$OnDateSetListener;
import android.widget.DatePicker;
import net.bitdynamic.bitdynamicapp.view.WarrantyOrderActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class we5 implements DatePickerDialog$OnDateSetListener {
    public final /* synthetic */ WarrantyOrderActivity a;

    public /* synthetic */ we5(WarrantyOrderActivity warrantyOrderActivity) {
        this.a = warrantyOrderActivity;
    }

    @Override // android.app.DatePickerDialog$OnDateSetListener
    public final void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
        WarrantyOrderActivity.V0(this.a, datePicker, i, i2, i3);
    }
}
