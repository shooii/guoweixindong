package okhttp3.internal.io;

import defpackage.fi5;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class FileSystem$Companion$SystemFileSystem implements FileSystem {
    @Override // okhttp3.internal.io.FileSystem
    public Sink appendingSink(File file) throws FileNotFoundException {
        file.getClass();
        try {
            return Okio.appendingSink(file);
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            return Okio.appendingSink(file);
        }
    }

    @Override // okhttp3.internal.io.FileSystem
    public void delete(File file) throws IOException {
        file.getClass();
        if (file.delete() || !file.exists()) {
            return;
        }
        fi5.a("failed to delete ", file);
    }

    @Override // okhttp3.internal.io.FileSystem
    public void deleteContents(File file) throws IOException {
        file.getClass();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fi5.a("not a readable directory: ", file);
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                deleteContents(file2);
            }
            if (!file2.delete()) {
                fi5.a("failed to delete ", file2);
                return;
            }
        }
    }

    @Override // okhttp3.internal.io.FileSystem
    public boolean exists(File file) {
        file.getClass();
        return file.exists();
    }

    @Override // okhttp3.internal.io.FileSystem
    public void rename(File file, File file2) throws IOException {
        file.getClass();
        file2.getClass();
        delete(file2);
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException("failed to rename " + file + " to " + file2);
    }

    @Override // okhttp3.internal.io.FileSystem
    public Sink sink(File file) throws FileNotFoundException {
        file.getClass();
        try {
            return Okio.sink$default(file, false, 1, null);
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            return Okio.sink$default(file, false, 1, null);
        }
    }

    @Override // okhttp3.internal.io.FileSystem
    public long size(File file) {
        file.getClass();
        return file.length();
    }

    @Override // okhttp3.internal.io.FileSystem
    public Source source(File file) throws FileNotFoundException {
        file.getClass();
        return Okio.source(file);
    }

    public String toString() {
        return "FileSystem.SYSTEM";
    }
}
