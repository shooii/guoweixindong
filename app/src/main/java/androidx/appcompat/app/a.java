package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.widget.ListView;
import com.bluetrum.utils.BluetoothUtils;
import defpackage.k04;
import defpackage.tb;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends tb implements DialogInterface {
    public final AlertController f;

    public a(Context context, int i) {
        super(context, m(context, i));
        this.f = new AlertController(getContext(), this, getWindow());
    }

    public static int m(Context context, int i) {
        if (((i >>> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) >= 1) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(k04.l, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView l() {
        return this.f.d();
    }

    @Override // defpackage.tb, defpackage.gh0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent$Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.f.f(i, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent$Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (this.f.g(i, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // defpackage.tb, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f.p(charSequence);
    }
}
