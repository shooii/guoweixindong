package androidx.appcompat.app;

import android.os.Message;
import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AlertController$a implements View$OnClickListener {
    public final /* synthetic */ AlertController a;

    public AlertController$a(AlertController alertController) {
        this.a = alertController;
    }

    @Override // android.view.View$OnClickListener
    public void onClick(View view) {
        Message messageObtain;
        Message message;
        Message message2;
        Message message3;
        AlertController alertController = this.a;
        if (view == alertController.o && (message3 = alertController.q) != null) {
            messageObtain = Message.obtain(message3);
        } else if (view != alertController.s || (message2 = alertController.u) == null) {
            messageObtain = (view != alertController.w || (message = alertController.y) == null) ? null : Message.obtain(message);
        } else {
            messageObtain = Message.obtain(message2);
        }
        if (messageObtain != null) {
            messageObtain.sendToTarget();
        }
        AlertController alertController2 = this.a;
        alertController2.R.obtainMessage(1, alertController2.b).sendToTarget();
    }
}
