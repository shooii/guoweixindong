package defpackage;

import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cl3$a implements Callback {
    public final /* synthetic */ wf4 a;
    public final /* synthetic */ cl3 b;

    public cl3$a(cl3 cl3Var, wf4 wf4Var) {
        this.b = cl3Var;
        this.a = wf4Var;
    }

    public void onFailure(Call call, IOException iOException) {
        this.a.y(iOException);
    }

    public void onResponse(Call call, Response response) {
        this.a.x(response);
    }
}
