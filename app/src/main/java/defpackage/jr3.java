package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import android.widget.EditText;
import androidx.appcompat.app.a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class jr3 implements View$OnClickListener {
    public final /* synthetic */ as3 a;
    public final /* synthetic */ EditText b;
    public final /* synthetic */ a c;

    public /* synthetic */ jr3(as3 as3Var, EditText editText, a aVar) {
        this.a = as3Var;
        this.b = editText;
        this.c = aVar;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        as3.P1(this.a, this.b, this.c, view);
    }
}
