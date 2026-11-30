package defpackage;

import android.content.Intent;
import android.os.Environment;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import java.io.File;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.VideoTranslationModel;
import net.bitdynamic.bitdynamicapp.view.ImagePreviewActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class sa5$a extends RecyclerView$f0 {
    public TextView A;
    public final /* synthetic */ sa5 B;
    public LinearLayout u;
    public LinearLayout v;
    public LinearLayout w;
    public TextView x;
    public TextView y;
    public TextView z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa5$a(sa5 sa5Var, View view) {
        super(view);
        this.B = sa5Var;
        this.u = (LinearLayout) view.findViewById(R$id.G3);
        this.v = (LinearLayout) view.findViewById(R$id.H3);
        this.w = (LinearLayout) view.findViewById(R$id.W2);
        this.x = (TextView) view.findViewById(R$id.a0);
        this.y = (TextView) view.findViewById(R$id.X);
        this.z = (TextView) view.findViewById(R$id.Z);
        this.A = (TextView) view.findViewById(R$id.Y);
        this.u.setOnClickListener(new qa5(this));
        this.v.setOnClickListener(new ra5(this));
    }

    public static /* synthetic */ void N(sa5$a sa5_a, View view) {
        sa5_a.Q(view);
    }

    public static /* synthetic */ void O(sa5$a sa5_a, View view) {
        sa5_a.P(view);
    }

    private /* synthetic */ void P(View view) {
        int iK = k();
        if (iK != -1) {
            File file = new File(new File(sa5.z(this.B).getExternalFilesDir(Environment.DIRECTORY_MOVIES), "video_translation"), ((VideoTranslationModel) sa5.A(this.B).get(iK)).getName());
            if (!file.exists()) {
                r05.c(sa5.z(this.B), "video not exists");
                return;
            }
            Intent intent = new Intent(sa5.z(this.B), (Class<?>) ImagePreviewActivity.class);
            intent.putExtra("image_url", file.getAbsolutePath());
            intent.putExtra("view_type", 1);
            intent.putExtra("share", true);
            sa5.z(this.B).startActivity(intent);
        }
    }

    private /* synthetic */ void Q(View view) {
        sa5.B(this.B);
    }
}
