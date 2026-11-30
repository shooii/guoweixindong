package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ImagePreviewActivity$c implements Runnable {
    public final /* synthetic */ ImagePreviewActivity a;

    public ImagePreviewActivity$c(ImagePreviewActivity imagePreviewActivity) {
        this.a = imagePreviewActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (ImagePreviewActivity.F0(this.a) != null && ImagePreviewActivity.F0(this.a).isPlaying()) {
            long jV = ImagePreviewActivity.F0(this.a).V();
            long duration = ImagePreviewActivity.F0(this.a).getDuration();
            if (duration > 0) {
                ImagePreviewActivity.G0(this.a).setMax((int) duration);
                if (!ImagePreviewActivity.D0(this.a)) {
                    ImagePreviewActivity.G0(this.a).setProgress((int) jV);
                }
                ImagePreviewActivity.H0(this.a).setText(ImagePreviewActivity.J0(this.a, jV) + " / " + ImagePreviewActivity.J0(this.a, duration));
            }
        }
        ImagePreviewActivity.C0(this.a).postDelayed(this, 200L);
    }
}
