package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationMainActivity$d implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ InterpretationMainActivity a;

    public InterpretationMainActivity$d(InterpretationMainActivity interpretationMainActivity) {
        this.a = interpretationMainActivity;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        InterpretationMainActivity.A1(this.a, i);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
