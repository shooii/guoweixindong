package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MainActivity$e implements Callback {
    public final /* synthetic */ MainActivity a;

    public MainActivity$e(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        iOException.getMessage();
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) {
        response.code();
        if (response.code() == 200) {
            response.body().toString();
        }
    }
}
