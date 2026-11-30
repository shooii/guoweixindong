package defpackage;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y00$b implements y00$e {
    public final mz a;
    public boolean b = false;

    public y00$b(mz mzVar) {
        this.a = mzVar;
    }

    @Override // defpackage.y00$e
    public yl2 a(TotalCaptureResult totalCaptureResult) {
        Integer num;
        int iIntValue;
        yl2 yl2VarP = vw1.p(Boolean.TRUE);
        if (totalCaptureResult != null && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) != null && ((iIntValue = num.intValue()) == 1 || iIntValue == 2)) {
            wn2.a("Camera2CapturePipeline", "TriggerAf? AF mode auto");
            Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
            if (num2 != null && num2.intValue() == 0) {
                wn2.a("Camera2CapturePipeline", "Trigger AF");
                this.b = true;
                this.a.K().W(null, false);
            }
        }
        return yl2VarP;
    }

    @Override // defpackage.y00$e
    public boolean b() {
        return true;
    }

    @Override // defpackage.y00$e
    public void c() {
        if (this.b) {
            wn2.a("Camera2CapturePipeline", "cancel TriggerAF");
            this.a.K().q(true, false);
        }
    }
}
