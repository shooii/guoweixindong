package androidx.media3.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import defpackage.lu3;
import defpackage.q14;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c$g extends RecyclerView$f0 {
    public final TextView u;
    public final TextView v;
    public final ImageView w;
    public final /* synthetic */ c x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c$g(c cVar, View view) {
        super(view);
        this.x = cVar;
        this.u = (TextView) view.findViewById(q14.v);
        this.v = (TextView) view.findViewById(q14.P);
        this.w = (ImageView) view.findViewById(q14.t);
        view.setOnClickListener(new lu3(this));
    }

    public static /* synthetic */ void N(c$g c_g, View view) {
        c.M(c_g.x, c_g.k());
    }

    public static /* synthetic */ TextView O(c$g c_g) {
        return c_g.u;
    }

    public static /* synthetic */ TextView P(c$g c_g) {
        return c_g.v;
    }

    public static /* synthetic */ ImageView Q(c$g c_g) {
        return c_g.w;
    }
}
