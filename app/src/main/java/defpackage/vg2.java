package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobInfo$Builder;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vg2 implements nh5 {
    public final Context a;
    public final v91 b;
    public final bd4 c;

    public vg2(Context context, v91 v91Var, bd4 bd4Var) {
        this.a = context;
        this.b = v91Var;
        this.c = bd4Var;
    }

    @Override // defpackage.nh5
    public void a(q35 q35Var, int i) {
        b(q35Var, i, false);
    }

    @Override // defpackage.nh5
    public void b(q35 q35Var, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.a.getSystemService("jobscheduler");
        int iC = c(q35Var);
        if (!z && d(jobScheduler, iC, i)) {
            bo2.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", q35Var);
            return;
        }
        long jG = this.b.G(q35Var);
        JobInfo$Builder jobInfo$BuilderC = this.c.c(new JobInfo$Builder(iC, componentName), q35Var.d(), jG, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", q35Var.b());
        persistableBundle.putInt("priority", ox3.a(q35Var.d()));
        if (q35Var.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(q35Var.c(), 0));
        }
        jobInfo$BuilderC.setExtras(persistableBundle);
        bo2.b("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", q35Var, Integer.valueOf(iC), Long.valueOf(this.c.g(q35Var.d(), jG, i)), Long.valueOf(jG), Integer.valueOf(i));
        jobScheduler.schedule(jobInfo$BuilderC.build());
    }

    public int c(q35 q35Var) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(q35Var.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(ox3.a(q35Var.d())).array());
        if (q35Var.c() != null) {
            adler32.update(q35Var.c());
        }
        return (int) adler32.getValue();
    }

    public final boolean d(JobScheduler jobScheduler, int i, int i2) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i3 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i) {
                if (i3 >= i2) {
                    return true;
                }
            }
        }
        return false;
    }
}
