package defpackage;

import android.content.Context;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class sv {
    public static uh4 a;

    public static synchronized uh4 c(File file, Context context) {
        uh4 uh4Var;
        uh4Var = a;
        if (uh4Var == null) {
            uh4 uh4Var2 = new uh4(file, new wj2(104857600L), new fm4(context));
            a = uh4Var2;
            uh4Var = uh4Var2;
        }
        return uh4Var;
    }

    public void a(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        b(file);
    }

    public final void b(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                b(file2);
            }
        }
        file.delete();
    }
}
