package defpackage;

import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.model.VoiceTypeModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ce5 extends xt1 {
    public List l;

    public ce5(bt1 bt1Var) {
        super(bt1Var);
        this.l = new ArrayList();
    }

    public ws1 B(int i) {
        return be5.Y1((VoiceTypeModel) this.l.get(i));
    }

    public void T(List list) {
        this.l = list;
    }

    public int g() {
        return this.l.size();
    }
}
