package defpackage;

import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vh4 extends rv {
    public static final Pattern g = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v1\\.exo$", 32);
    public static final Pattern h = Pattern.compile("^(.+)\\.(\\d+)\\.(\\d+)\\.v2\\.exo$", 32);
    public static final Pattern i = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)\\.v3\\.exo$", 32);

    public vh4(String str, long j, long j2, long j3, File file) {
        super(str, j, j2, j3, file);
    }

    public static vh4 e(File file, long j, long j2, uv uvVar) {
        String strI;
        String name = file.getName();
        if (!name.endsWith(".v3.exo")) {
            file = j(file, uvVar);
            if (file == null) {
                return null;
            }
            name = file.getName();
        }
        File file2 = file;
        Matcher matcher = i.matcher(name);
        if (!matcher.matches() || (strI = uvVar.i(Integer.parseInt((String) fw3.n(matcher.group(1))))) == null) {
            return null;
        }
        if (j == -1) {
            j = file2.length();
        }
        long j3 = j;
        if (j3 == 0) {
            return null;
        }
        return new vh4(strI, Long.parseLong((String) fw3.n(matcher.group(2))), j3, j2 == -9223372036854775807L ? Long.parseLong((String) fw3.n(matcher.group(3))) : j2, file2);
    }

    public static vh4 f(File file, long j, uv uvVar) {
        return e(file, j, -9223372036854775807L, uvVar);
    }

    public static vh4 g(String str, long j, long j2) {
        return new vh4(str, j, j2, -9223372036854775807L, null);
    }

    public static vh4 h(String str, long j) {
        return new vh4(str, j, -1L, -9223372036854775807L, null);
    }

    public static File i(File file, int i2, long j, long j2) {
        return new File(file, i2 + "." + j + "." + j2 + ".v3.exo");
    }

    public static File j(File file, uv uvVar) {
        String strQ1;
        String name = file.getName();
        Matcher matcher = h.matcher(name);
        if (matcher.matches()) {
            strQ1 = f85.q1((String) fw3.n(matcher.group(1)));
        } else {
            matcher = g.matcher(name);
            strQ1 = matcher.matches() ? (String) fw3.n(matcher.group(1)) : null;
        }
        if (strQ1 == null) {
            return null;
        }
        File fileI = i((File) fw3.n(file.getParentFile()), uvVar.e(strQ1), Long.parseLong((String) fw3.n(matcher.group(2))), Long.parseLong((String) fw3.n(matcher.group(3))));
        if (file.renameTo(fileI)) {
            return fileI;
        }
        return null;
    }

    public vh4 d(File file, long j) {
        fw3.s(this.d);
        return new vh4(this.a, this.b, this.c, j, file);
    }
}
