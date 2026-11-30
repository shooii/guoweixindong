package androidx.profileinstaller;

import android.content.Context;
import android.os.Build$VERSION;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a {
    public static boolean a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = a(file2) && z;
        }
        return z;
    }

    public static void b(Context context, ProfileInstallReceiver$a profileInstallReceiver$a) {
        if (a(Build$VERSION.SDK_INT >= 34 ? a$b.a(context).getCacheDir() : a$a.a(a$b.a(context)))) {
            profileInstallReceiver$a.a(14, null);
        } else {
            profileInstallReceiver$a.a(15, null);
        }
    }
}
