package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import net.bitdynamic.bitdynamicapp.R$color;
import net.bitdynamic.bitdynamicapp.model.VoiceModel;
import net.bitdynamic.bitdynamicapp.view.VoicePlayActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class id5$a extends sm0 {
    public final /* synthetic */ VoiceModel d;
    public final /* synthetic */ id5 e;

    public id5$a(id5 id5Var, VoiceModel voiceModel) {
        this.e = id5Var;
        this.d = voiceModel;
    }

    public static /* synthetic */ void h(id5$a id5_a, VoiceModel voiceModel, hp3 hp3Var) {
        id5_a.i(voiceModel, hp3Var);
    }

    public /* bridge */ /* synthetic */ void b(Object obj, b35 b35Var) {
        j((Bitmap) obj, b35Var);
    }

    public final /* synthetic */ void i(VoiceModel voiceModel, hp3 hp3Var) {
        int color = this.e.v1().getColor(R$color.n);
        int iG = hp3Var.g(color);
        int iJ = hp3Var.j(color);
        Intent intent = new Intent((Context) this.e.v1(), (Class<?>) VoicePlayActivity.class);
        intent.putExtra("voiceModel", voiceModel);
        intent.putExtra("dominantColor", iG);
        intent.putExtra("vibrantColor", iJ);
        this.e.v1().startActivity(intent);
    }

    public void j(Bitmap bitmap, b35 b35Var) {
        hp3.b(bitmap).b(new hd5(this, this.d));
    }

    public void d(Drawable drawable) {
    }
}
