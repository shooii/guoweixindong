package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ImagePreviewActivity$a implements fu3.d {
    public final /* synthetic */ ImagePreviewActivity a;

    public ImagePreviewActivity$a(ImagePreviewActivity imagePreviewActivity) {
        this.a = imagePreviewActivity;
    }

    public void F(int i) {
        if (i == 3) {
            ImagePreviewActivity.E0(this.a).setVisibility(8);
            long duration = ImagePreviewActivity.F0(this.a).getDuration();
            ImagePreviewActivity.H0(this.a).setText("00:00 / " + ImagePreviewActivity.J0(this.a, duration));
        }
    }
}
