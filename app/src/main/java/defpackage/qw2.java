package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.model.LevelUsageModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class qw2 extends RecyclerView$h {
    public Context d;
    public List e = new ArrayList();

    public qw2(Context context) {
        this.d = context;
    }

    public static /* bridge */ /* synthetic */ List A(qw2 qw2Var) {
        return qw2Var.e;
    }

    public static void D(Context context, View view, LevelUsageModel levelUsageModel) {
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.m1, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R$id.v6);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.n9);
        String startTime = levelUsageModel.getStartTime() == null ? "" : levelUsageModel.getStartTime();
        if (startTime.length() > 10) {
            startTime = startTime.substring(0, 10);
        }
        String endTime = levelUsageModel.getEndTime() == null ? "" : levelUsageModel.getEndTime();
        if (endTime.length() > 10) {
            endTime = endTime.substring(0, 10);
        }
        textView.setText(startTime + " ~ " + endTime);
        String levelEndTime = levelUsageModel.getLevelEndTime() != null ? levelUsageModel.getLevelEndTime() : "";
        if (levelEndTime.length() > 10) {
            levelEndTime = levelEndTime.substring(0, 10);
        }
        textView2.setText(levelEndTime);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -2, true);
        popupWindow.setClippingEnabled(true);
        popupWindow.setOverlapAnchor(false);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[1];
        int i2 = (int) (Resources.getSystem().getDisplayMetrics().density * 20.0f);
        int i3 = context.getResources().getDisplayMetrics().widthPixels;
        viewInflate.measure(0, 0);
        viewInflate.getMeasuredWidth();
        popupWindow.showAtLocation(view, 0, i2, (i - viewInflate.getMeasuredHeight()) - ((int) (Resources.getSystem().getDisplayMetrics().density * 5.0f)));
    }

    public static /* bridge */ /* synthetic */ Context z(qw2 qw2Var) {
        return qw2Var.d;
    }

    public void B(qw2$a qw2_a, int i) {
        if (i < 0 || i >= this.e.size()) {
            return;
        }
        LevelUsageModel levelUsageModel = (LevelUsageModel) this.e.get(i);
        qw2_a.v.setText(levelUsageModel.getLevelName());
        qw2_a.w.setText(String.valueOf(levelUsageModel.getRemainderChat()));
        qw2_a.x.setText(String.valueOf(levelUsageModel.getRemainderAi() / 60));
        qw2_a.y.setText(String.valueOf(levelUsageModel.getRemainderAt() / 60));
    }

    public qw2$a C(ViewGroup viewGroup, int i) {
        return new qw2$a(this, LayoutInflater.from(this.d).inflate(R$layout.j1, viewGroup, false));
    }

    public int g() {
        return this.e.size();
    }

    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        B((qw2$a) recyclerView$f0, i);
    }

    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return C(viewGroup, i);
    }
}
