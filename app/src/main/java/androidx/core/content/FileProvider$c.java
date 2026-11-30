package androidx.core.content;

import android.net.Uri;
import android.net.Uri$Builder;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class FileProvider$c implements FileProvider$b {
    public final String a;
    public final HashMap b = new HashMap();

    public FileProvider$c(String str) {
        this.a = str;
    }

    @Override // androidx.core.content.FileProvider$b
    public Uri a(File file) {
        try {
            String canonicalPath = file.getCanonicalPath();
            Map$Entry map$Entry = null;
            for (Map$Entry map$Entry2 : this.b.entrySet()) {
                String path = ((File) map$Entry2.getValue()).getPath();
                if (d(canonicalPath, path) && (map$Entry == null || path.length() > ((File) map$Entry.getValue()).getPath().length())) {
                    map$Entry = map$Entry2;
                }
            }
            if (map$Entry == null) {
                b.a("Failed to find configured root that contains ", canonicalPath);
                return null;
            }
            String path2 = ((File) map$Entry.getValue()).getPath();
            return new Uri$Builder().scheme("content").authority(this.a).encodedPath(Uri.encode((String) map$Entry.getKey()) + '/' + Uri.encode(path2.endsWith("/") ? canonicalPath.substring(path2.length()) : canonicalPath.substring(path2.length() + 1), "/")).build();
        } catch (IOException unused) {
            b.a("Failed to resolve canonical path for ", file);
            return null;
        }
    }

    @Override // androidx.core.content.FileProvider$b
    public File b(Uri uri) {
        String encodedPath = uri.getEncodedPath();
        int iIndexOf = encodedPath.indexOf(47, 1);
        String strDecode = Uri.decode(encodedPath.substring(1, iIndexOf));
        String strDecode2 = Uri.decode(encodedPath.substring(iIndexOf + 1));
        File file = (File) this.b.get(strDecode);
        if (file == null) {
            b.a("Unable to find configured root for ", uri);
            return null;
        }
        File file2 = new File(file, strDecode2);
        try {
            File canonicalFile = file2.getCanonicalFile();
            if (d(canonicalFile.getPath(), file.getPath())) {
                return canonicalFile;
            }
            throw new SecurityException("Resolved path jumped beyond configured root");
        } catch (IOException unused) {
            b.a("Failed to resolve canonical path for ", file2);
            return null;
        }
    }

    public void c(String str, File file) {
        if (TextUtils.isEmpty(str)) {
            xm5.a("Name must not be empty");
            return;
        }
        try {
            this.b.put(str, file.getCanonicalFile());
        } catch (IOException e) {
            cm4.a("Failed to resolve canonical path for ", file, e);
        }
    }

    public final boolean d(String str, String str2) {
        String strA = FileProvider.a(str);
        String strA2 = FileProvider.a(str2);
        if (strA.equals(strA2)) {
            return true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(strA2);
        sb.append('/');
        return strA.startsWith(sb.toString());
    }
}
