package defpackage;

import android.view.View;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout$c;
import com.google.android.material.tabs.TabLayout$e;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.model.VoiceTypeModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class hj4$a implements TabLayout$c {
    public final /* synthetic */ hj4 a;

    public hj4$a(hj4 hj4Var) {
        this.a = hj4Var;
    }

    public static /* synthetic */ void d(TabLayout$e tabLayout$e) {
        if (fy1.A.size() > tabLayout$e.g()) {
            xg4.f().N(((VoiceTypeModel) fy1.A.get(tabLayout$e.g())).getVoiceTypeName());
        }
    }

    public void a(TabLayout$e tabLayout$e) {
        try {
            View viewE = tabLayout$e.e();
            if (viewE != null) {
                TextView textView = (TextView) viewE.findViewById(R$id.E0);
                View viewFindViewById = viewE.findViewById(R$id.D0);
                textView.setTextColor(this.a.m().getColor(R$color.t));
                viewFindViewById.setBackgroundResource(R$color.o);
                if (this.a.m() != null) {
                    this.a.m().runOnUiThread(new gj4(tabLayout$e));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void b(TabLayout$e tabLayout$e) {
        View viewE = tabLayout$e.e();
        if (viewE != null) {
            TextView textView = (TextView) viewE.findViewById(R$id.E0);
            View viewFindViewById = viewE.findViewById(R$id.D0);
            textView.setTextColor(this.a.m().getColor(R$color.s));
            viewFindViewById.setBackgroundResource(android.R$color.transparent);
        }
    }

    public void c(TabLayout$e tabLayout$e) {
    }
}
