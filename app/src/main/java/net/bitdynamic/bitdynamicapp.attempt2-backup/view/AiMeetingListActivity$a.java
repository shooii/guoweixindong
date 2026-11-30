package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import defpackage.e7;
import defpackage.f7;
import defpackage.i7$b;
import defpackage.xg4;
import java.io.File;
import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingListActivity$a implements i7$b {
    public final /* synthetic */ AiMeetingListActivity a;

    public AiMeetingListActivity$a(AiMeetingListActivity aiMeetingListActivity) {
        this.a = aiMeetingListActivity;
    }

    public static /* synthetic */ void c(AiMeetingListActivity$a aiMeetingListActivity$a, AiMeetingModel aiMeetingModel) {
        aiMeetingListActivity$a.e(aiMeetingModel);
    }

    public static /* synthetic */ void d(AiMeetingListActivity$a aiMeetingListActivity$a, AiMeetingModel aiMeetingModel) {
        aiMeetingListActivity$a.f(aiMeetingModel);
    }

    @Override // defpackage.i7$b
    public void a(int i, AiMeetingModel aiMeetingModel) {
        new Handler().postDelayed(new f7(this, aiMeetingModel), 20L);
    }

    @Override // defpackage.i7$b
    public void b(int i, AiMeetingModel aiMeetingModel) {
        new Thread(new e7(this, aiMeetingModel)).start();
    }

    public final /* synthetic */ void e(AiMeetingModel aiMeetingModel) {
        String fileName = aiMeetingModel.getFileName();
        AiMeetingListActivity.Q0(this.a).delete(aiMeetingModel);
        AiMeetingListActivity.T0(this.a);
        if (fileName == null || fileName.equals("")) {
            return;
        }
        File file = new File(this.a.getExternalCacheDir(), fileName);
        file.delete();
        file.getAbsolutePath();
    }

    public final /* synthetic */ void f(AiMeetingModel aiMeetingModel) {
        if (AiMeetingListActivity.R0(this.a)) {
            return;
        }
        xg4.f().A(aiMeetingModel);
        this.a.startActivity(new Intent((Context) this.a, (Class<?>) AiMeetingDetailActivity.class));
    }
}
