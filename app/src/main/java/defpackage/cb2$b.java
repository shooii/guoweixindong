package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class cb2$b extends RecyclerView$f0 {
    public LinearLayout u;
    public LinearLayout v;
    public TextView w;
    public TextView x;
    public TextView y;
    public final /* synthetic */ cb2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb2$b(cb2 cb2Var, View view) {
        super(view);
        this.z = cb2Var;
        this.u = (LinearLayout) view.findViewById(R$id.G3);
        this.v = (LinearLayout) view.findViewById(R$id.H3);
        this.w = (TextView) view.findViewById(R$id.A0);
        this.x = (TextView) view.findViewById(R$id.x0);
        this.y = (TextView) view.findViewById(R$id.z0);
        this.v.setOnClickListener(new db2(this));
        view.setOnTouchListener(new eb2(this));
    }

    public static /* synthetic */ void N(cb2$b cb2_b, View view) {
        cb2_b.P(view);
    }

    public static /* synthetic */ boolean O(cb2$b cb2_b, View view, MotionEvent motionEvent) {
        return cb2_b.Q(view, motionEvent);
    }

    private /* synthetic */ void P(View view) {
        int iK;
        if (cb2.A(this.z) == null || (iK = k()) == -1) {
            return;
        }
        this.u.animate().translationX(0.0f).setDuration(100L).start();
        cb2.A(this.z).a(iK, (InterpretationModel) cb2.z(this.z).get(iK));
    }

    private /* synthetic */ boolean Q(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            cb2.C(this.z, motionEvent.getRawX());
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                cb2 cb2Var = this.z;
                cb2.D(cb2Var, this, cb2.B(cb2Var) - motionEvent.getRawX());
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        if (Math.abs(cb2.B(this.z) - motionEvent.getRawX()) < this.v.getWidth() / 5) {
            if (cb2.A(this.z) == null || this.v.getTranslationX() != 0.0f) {
                this.v.animate().translationX(0.0f).setDuration(200L).start();
                this.u.animate().translationX(0.0f).setDuration(200L).start();
            } else {
                int iK = k();
                if (iK != -1) {
                    cb2.A(this.z).b(iK, (InterpretationModel) cb2.z(this.z).get(iK));
                }
            }
        }
        return true;
    }
}
