package androidx.preference;

import android.widget.SeekBar;
import android.widget.SeekBar$OnSeekBarChangeListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SeekBarPreference$a implements SeekBar$OnSeekBarChangeListener {
    public final /* synthetic */ SeekBarPreference a;

    public SeekBarPreference$a(SeekBarPreference seekBarPreference) {
        this.a = seekBarPreference;
    }

    @Override // android.widget.SeekBar$OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            SeekBarPreference seekBarPreference = this.a;
            if (seekBarPreference.M || !seekBarPreference.H) {
                seekBarPreference.N(seekBar);
                return;
            }
        }
        SeekBarPreference seekBarPreference2 = this.a;
        seekBarPreference2.O(i + seekBarPreference2.E);
    }

    @Override // android.widget.SeekBar$OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.a.H = true;
    }

    @Override // android.widget.SeekBar$OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        this.a.H = false;
        int progress = seekBar.getProgress();
        SeekBarPreference seekBarPreference = this.a;
        if (progress + seekBarPreference.E != seekBarPreference.D) {
            seekBarPreference.N(seekBar);
        }
    }
}
