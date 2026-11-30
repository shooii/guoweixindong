package defpackage;

import android.text.TextUtils;
import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class m7 {
    public static /* synthetic */ void a(int i, InterpretationModel interpretationModel) {
        e(i, interpretationModel);
    }

    public static /* synthetic */ void b(int i, InterpretationModel interpretationModel) {
        f(i, interpretationModel);
    }

    public static void c(InterpretationModel interpretationModel) {
        new Thread(new j7(2, interpretationModel)).start();
        new Thread(new k7(2, interpretationModel)).start();
    }

    public static void d(AiMeetingModel aiMeetingModel) {
        new s42().d(2, TextUtils.isEmpty(aiMeetingModel.getLanguage()) ? ej2.b().getEnName() : aiMeetingModel.getLanguage(), aiMeetingModel.getContent(), new m7$a(aiMeetingModel));
    }

    public static void e(int i, InterpretationModel interpretationModel) {
        try {
            new s42().d(i, TextUtils.isEmpty(interpretationModel.getOriginLanguage()) ? ej2.i().getEnName() : interpretationModel.getOriginLanguage(), interpretationModel.getOriginText(), new m7$b(interpretationModel));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void f(int i, InterpretationModel interpretationModel) {
        try {
            new s42().d(i, TextUtils.isEmpty(interpretationModel.getTranslateLanguage()) ? ej2.j().getEnName() : interpretationModel.getTranslateLanguage(), interpretationModel.getTranslateText(), new m7$c(interpretationModel));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
