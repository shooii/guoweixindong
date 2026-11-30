package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ImagePreviewActivity$b implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ ImagePreviewActivity a;

    public ImagePreviewActivity$b(ImagePreviewActivity imagePreviewActivity) {
        this.a = imagePreviewActivity;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        ImagePreviewActivity.I0(this.a, true);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        ImagePreviewActivity.I0(this.a, false);
        ImagePreviewActivity.F0(this.a).seekTo(seekBar.getProgress());
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
    }
}
