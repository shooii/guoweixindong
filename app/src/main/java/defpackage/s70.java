package defpackage;

import android.content.DialogInterface;
import android.content.DialogInterface$OnClickListener;
import com.journeyapps.barcodescanner.b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class s70 implements DialogInterface$OnClickListener {
    public final /* synthetic */ b a;

    public /* synthetic */ s70(b bVar) {
        this.a = bVar;
    }

    @Override // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        b.a(this.a, dialogInterface, i);
    }
}
