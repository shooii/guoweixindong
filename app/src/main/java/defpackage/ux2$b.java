package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.MessageModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ux2$b extends RecyclerView$f0 {
    public TextView u;
    public TextView v;
    public ImageView w;
    public final /* synthetic */ ux2 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux2$b(ux2 ux2Var, View view) {
        super(view);
        this.x = ux2Var;
        this.u = (TextView) view.findViewById(R$id.w7);
        this.v = (TextView) view.findViewById(R$id.x7);
        ImageView imageView = (ImageView) view.findViewById(R$id.u7);
        this.w = imageView;
        imageView.setOnClickListener(new vx2(this));
    }

    public static /* synthetic */ void N(ux2$b ux2_b, View view) {
        ux2_b.O(view);
    }

    private /* synthetic */ void O(View view) {
        MessageModel messageModel;
        int iK = k();
        if (iK == -1 || (messageModel = (MessageModel) ux2.z(this.x).get(iK)) == null) {
            return;
        }
        ux2.A(this.x, messageModel.getFileUrl());
    }
}
