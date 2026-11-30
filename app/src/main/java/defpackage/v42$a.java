package defpackage;

import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class v42$a implements v42$b {
    @Override // defpackage.v42$b
    public HttpURLConnection a(URL url) {
        return (HttpURLConnection) url.openConnection();
    }
}
