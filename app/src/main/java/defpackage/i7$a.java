package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class i7$a extends RecyclerView$f0 {
    public LinearLayout A;
    public final /* synthetic */ i7 B;
    public LinearLayout u;
    public LinearLayout v;
    public TextView w;
    public TextView x;
    public TextView y;
    public TextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7$a(i7 i7Var, View view) {
        super(view);
        this.B = i7Var;
        this.u = (LinearLayout) view.findViewById(R$id.G3);
        this.v = (LinearLayout) view.findViewById(R$id.H3);
        this.w = (TextView) view.findViewById(R$id.A0);
        this.x = (TextView) view.findViewById(R$id.x0);
        this.y = (TextView) view.findViewById(R$id.z0);
        this.z = (TextView) view.findViewById(R$id.y0);
        this.A = (LinearLayout) view.findViewById(R$id.a4);
        this.v.setOnClickListener(new g7(this));
        view.setOnTouchListener(new h7(this));
    }

    public static /* synthetic */ boolean N(i7$a i7_a, View view, MotionEvent motionEvent) {
        return i7_a.Q(view, motionEvent);
    }

    public static /* synthetic */ void O(i7$a i7_a, View view) {
        i7_a.P(view);
    }

    private /* synthetic */ void P(View view) {
        int iK;
        if (i7.A(this.B) == null || (iK = k()) == -1) {
            return;
        }
        this.u.animate().translationX(0.0f).setDuration(100L).start();
        i7.A(this.B).b(iK, (AiMeetingModel) i7.z(this.B).get(iK));
    }

    public final /* synthetic */ boolean Q(View view, MotionEvent motionEvent) {
        int iK;
        int action = motionEvent.getAction();
        if (action == 0) {
            i7.C(this.B, motionEvent.getRawX());
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                i7 i7Var = this.B;
                i7.D(i7Var, this, i7.B(i7Var) - motionEvent.getRawX());
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        if (Math.abs(i7.B(this.B) - motionEvent.getRawX()) < this.v.getWidth() / 5 && i7.A(this.B) != null && (iK = k()) != -1) {
            i7.A(this.B).a(iK, (AiMeetingModel) i7.z(this.B).get(iK));
        }
        return true;
    }
}
