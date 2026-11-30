package cn.jiguang.commons.bean;

import java.io.File;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class AndroidAppProcess extends AndroidProcess {
    private static final boolean f = new File("/dev/cpuctl/tasks").exists();
    private static final Pattern g = Pattern.compile("^([A-Za-z]{1}[A-Za-z0-9_]*[\\.|:])*[A-Za-z][A-Za-z0-9_]*$");
    public final boolean d;
    public final int e;

    public AndroidAppProcess(int i) throws AndroidAppProcess$a {
        int iA;
        boolean z;
        super(i);
        String str = this.a;
        if (str == null || !g.matcher(str).matches() || !new File("/data/data", h()).exists()) {
            throw new AndroidAppProcess$a(i);
        }
        if (f) {
            Cgroup cgroupA = a();
            ControlGroup controlGroupC = cgroupA.c("cpuacct");
            ControlGroup controlGroupC2 = cgroupA.c("cpu");
            if (controlGroupC2 == null || controlGroupC == null || !controlGroupC.d.contains("pid_")) {
                throw new AndroidAppProcess$a(i);
            }
            z = !controlGroupC2.d.contains("bg_non_interactive");
            try {
                iA = Integer.parseInt(controlGroupC.d.split("/")[1].replace("uid_", ""));
            } catch (Throwable unused) {
                iA = g().a();
            }
        } else {
            Stat statF = f();
            Status statusG = g();
            boolean z2 = statF.f() == 0;
            iA = statusG.a();
            z = z2;
        }
        this.d = z;
        this.e = iA;
    }

    public String h() {
        return this.a.split(":")[0];
    }
}
