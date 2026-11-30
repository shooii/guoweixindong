package androidx.camera.view;

import android.hardware.display.DisplayManager$DisplayListener;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PreviewView$b implements DisplayManager$DisplayListener {
    public final /* synthetic */ PreviewView a;

    public PreviewView$b(PreviewView previewView) {
        this.a = previewView;
    }

    @Override // android.hardware.display.DisplayManager$DisplayListener
    public void onDisplayChanged(int i) {
        Display defaultDisplay = this.a.getDefaultDisplay();
        if (defaultDisplay == null || defaultDisplay.getDisplayId() != i) {
            return;
        }
        this.a.d();
    }

    @Override // android.hardware.display.DisplayManager$DisplayListener
    public void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager$DisplayListener
    public void onDisplayRemoved(int i) {
    }
}
