package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.AudioHistoryModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class cg$b extends RecyclerView$f0 {
    public TextView A;
    public TextView B;
    public TextView C;
    public final /* synthetic */ cg D;
    public LinearLayout u;
    public LinearLayout v;
    public LinearLayout w;
    public SeekBar x;
    public TextView y;
    public TextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg$b(cg cgVar, View view) {
        super(view);
        this.D = cgVar;
        this.u = (LinearLayout) view.findViewById(R$id.G3);
        this.v = (LinearLayout) view.findViewById(R$id.H3);
        this.w = (LinearLayout) view.findViewById(R$id.n4);
        SeekBar seekBar = (SeekBar) view.findViewById(R$id.W5);
        this.x = seekBar;
        seekBar.setEnabled(false);
        this.y = (TextView) view.findViewById(R$id.a0);
        this.z = (TextView) view.findViewById(R$id.X);
        this.A = (TextView) view.findViewById(R$id.Z);
        this.B = (TextView) view.findViewById(R$id.n8);
        this.C = (TextView) view.findViewById(R$id.q8);
        this.v.setOnClickListener(new dg(this));
        view.setOnTouchListener(new eg(this));
    }

    public static /* synthetic */ boolean N(cg$b cg_b, View view, MotionEvent motionEvent) {
        return cg_b.Q(view, motionEvent);
    }

    public static /* synthetic */ void O(cg$b cg_b, View view) {
        cg_b.P(view);
    }

    private /* synthetic */ void P(View view) {
        int iK;
        if (cg.A(this.D) == null || (iK = k()) == -1) {
            return;
        }
        this.u.animate().translationX(0.0f).setDuration(100L).start();
        cg.A(this.D).a(iK, (AudioHistoryModel) cg.z(this.D).get(iK));
    }

    private /* synthetic */ boolean Q(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            cg.C(this.D, motionEvent.getRawX());
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                cg cgVar = this.D;
                cg.D(cgVar, this, cg.B(cgVar) - motionEvent.getRawX());
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        if (Math.abs(cg.B(this.D) - motionEvent.getRawX()) < this.v.getWidth() / 5) {
            if (cg.A(this.D) == null || this.v.getTranslationX() != 0.0f) {
                this.v.animate().translationX(0.0f).setDuration(200L).start();
                this.u.animate().translationX(0.0f).setDuration(200L).start();
            } else {
                int iK = k();
                if (iK != -1) {
                    cg.A(this.D).b(iK, (AudioHistoryModel) cg.z(this.D).get(iK));
                }
            }
        }
        return true;
    }
}
