package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.AiChatModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class g4$a extends RecyclerView$f0 {
    public final /* synthetic */ g4 A;
    public TextView u;
    public TextView v;
    public ImageView w;
    public ImageView x;
    public LinearLayout y;
    public LinearLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4$a(g4 g4Var, View view) {
        super(view);
        this.A = g4Var;
        this.y = (LinearLayout) view.findViewById(R$id.K3);
        this.z = (LinearLayout) view.findViewById(R$id.D3);
        this.u = (TextView) view.findViewById(R$id.q0);
        this.v = (TextView) view.findViewById(R$id.g0);
        this.w = (ImageView) view.findViewById(R$id.I0);
        this.x = (ImageView) view.findViewById(R$id.T);
        this.w.setOnClickListener(new a4(this));
        this.y.setOnClickListener(new b4(this));
        this.x.setOnClickListener(new c4(this));
        this.z.setOnClickListener(new d4(this));
        this.y.setOnLongClickListener(new e4(this));
        this.z.setOnLongClickListener(new f4(this));
    }

    public static /* synthetic */ void N(g4$a g4_a, View view) {
        g4_a.Y(view);
    }

    public static /* synthetic */ boolean O(g4$a g4_a, View view) {
        return g4_a.Z(view);
    }

    public static /* synthetic */ void P(g4$a g4_a, View view) {
        g4_a.V(view);
    }

    public static /* synthetic */ void Q(g4$a g4_a, View view) {
        g4_a.X(view);
    }

    public static /* synthetic */ void R(g4$a g4_a, View view) {
        g4_a.W(view);
    }

    public static /* synthetic */ boolean S(g4$a g4_a, View view) {
        return g4_a.a0(view);
    }

    private /* synthetic */ void V(View view) {
        U();
    }

    public final void T() {
        int iK = k();
        if (iK != -1) {
            AiChatModel aiChatModel = (AiChatModel) g4.B(this.A).get(iK);
            boolean zContains = g4.z(this.A).contains(aiChatModel);
            g4 g4Var = this.A;
            if (zContains) {
                g4.z(g4Var).remove(aiChatModel);
            } else {
                g4.z(g4Var).add(aiChatModel);
            }
            this.A.l();
        }
    }

    public final void U() {
        int iK = k();
        if (iK != -1) {
            AiChatModel aiChatModel = (AiChatModel) g4.B(this.A).get(iK);
            boolean zContains = g4.D(this.A).contains(aiChatModel);
            g4 g4Var = this.A;
            if (zContains) {
                g4.D(g4Var).remove(aiChatModel);
            } else {
                g4.D(g4Var).add(aiChatModel);
            }
            this.A.l();
        }
    }

    public final /* synthetic */ void W(View view) {
        U();
    }

    public final /* synthetic */ void X(View view) {
        T();
    }

    public final /* synthetic */ void Y(View view) {
        T();
    }

    public final /* synthetic */ boolean Z(View view) {
        b0();
        return false;
    }

    public final /* synthetic */ boolean a0(View view) {
        b0();
        return false;
    }

    public final void b0() {
        int iK;
        if (g4.C(this.A) == null || (iK = k()) == -1) {
            return;
        }
        if (!g4.A(this.A)) {
            g4.D(this.A).clear();
            g4.z(this.A).clear();
        }
        AiChatModel aiChatModel = (AiChatModel) g4.B(this.A).get(iK);
        if (!g4.D(this.A).contains(aiChatModel)) {
            g4.D(this.A).add(aiChatModel);
        }
        if (!g4.z(this.A).contains(aiChatModel)) {
            g4.z(this.A).add(aiChatModel);
        }
        g4.C(this.A).a();
    }
}
