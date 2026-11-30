package com.umeng.analytics.pro;

import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ReportPolicy;
import com.umeng.commonsdk.statistics.common.ReportPolicy$DebugPolicy;
import com.umeng.commonsdk.statistics.common.ReportPolicy$DefconPolicy;
import com.umeng.commonsdk.statistics.common.ReportPolicy$ReportAtLaunch;
import com.umeng.commonsdk.statistics.common.ReportPolicy$ReportByInterval;
import com.umeng.commonsdk.statistics.common.ReportPolicy$ReportDaily;
import com.umeng.commonsdk.statistics.common.ReportPolicy$ReportQuasiRealtime;
import com.umeng.commonsdk.statistics.common.ReportPolicy$ReportRealtime;
import com.umeng.commonsdk.statistics.common.ReportPolicy$ReportStrategy;
import com.umeng.commonsdk.statistics.common.ReportPolicy$ReportWifiOnly;
import com.umeng.commonsdk.statistics.common.ReportPolicy$SmartPolicy;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r$c {
    private ReportPolicy$ReportStrategy a = null;
    private int b = -1;
    private int c = -1;
    private int d = -1;
    private int e = -1;
    private ABTest f;

    public r$c() {
        this.f = null;
        this.f = ABTest.getService(r.g());
    }

    public int[] a(int i, int i2) {
        int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(r.g(), "report_policy", "-1")).intValue();
        int iIntValue2 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(r.g(), "report_interval", "-1")).intValue();
        if (iIntValue == -1 || !ReportPolicy.isValid(iIntValue)) {
            return new int[]{i, i2};
        }
        if (6 == iIntValue) {
            if (iIntValue2 == -1 || iIntValue2 < 90 || iIntValue2 > 86400) {
                iIntValue2 = 90;
            }
            return new int[]{iIntValue, iIntValue2 * 1000};
        }
        if (11 != iIntValue) {
            return new int[]{i, i2};
        }
        if (iIntValue2 == -1 || iIntValue2 < 15 || iIntValue2 > 3600) {
            iIntValue2 = 15;
        }
        return new int[]{iIntValue, iIntValue2 * 1000};
    }

    public void b() {
        Defcon service = Defcon.getService(r.g());
        if (service.isOpen()) {
            ReportPolicy$ReportStrategy reportPolicy$ReportStrategy = this.a;
            this.a = ((reportPolicy$ReportStrategy instanceof ReportPolicy$DefconPolicy) && reportPolicy$ReportStrategy.isValid()) ? this.a : new ReportPolicy$DefconPolicy(StatTracer.getInstance(r.g()), service);
        } else {
            int iA = 0;
            boolean z = Integer.valueOf(UMEnvelopeBuild.imprintProperty(r.g(), "integrated_test", "-1")).intValue() == 1;
            if (UMConfigure.isDebugLog() && z && !MLog.DEBUG) {
                UMLog.mutlInfo(m.K, 3, "\\|", null, null);
            }
            if (MLog.DEBUG && z) {
                this.a = new ReportPolicy$DebugPolicy(StatTracer.getInstance(r.g()));
            } else if (this.f.isInTest() && "RPT".equals(this.f.getTestName())) {
                if (this.f.getTestPolicy() == 6) {
                    if (Integer.valueOf(UMEnvelopeBuild.imprintProperty(r.g(), "test_report_interval", "-1")).intValue() != -1) {
                        iA = a(90000);
                    } else {
                        iA = this.c;
                        if (iA <= 0) {
                            iA = this.e;
                        }
                    }
                }
                this.a = b(this.f.getTestPolicy(), iA);
            } else {
                int i = this.d;
                int i2 = this.e;
                int i3 = this.b;
                if (i3 != -1) {
                    i2 = this.c;
                    i = i3;
                }
                this.a = b(i, i2);
            }
        }
        if (UMConfigure.isDebugLog()) {
            try {
                ReportPolicy$ReportStrategy reportPolicy$ReportStrategy2 = this.a;
                if (reportPolicy$ReportStrategy2 instanceof ReportPolicy$ReportAtLaunch) {
                    UMLog.mutlInfo(m.I, 3, "", null, null);
                    return;
                }
                if (reportPolicy$ReportStrategy2 instanceof ReportPolicy$ReportByInterval) {
                    UMLog.mutlInfo(m.J, 3, "", new String[]{"@"}, new String[]{String.valueOf(((ReportPolicy$ReportByInterval) reportPolicy$ReportStrategy2).getReportInterval() / 1000)});
                } else if (reportPolicy$ReportStrategy2 instanceof ReportPolicy$DebugPolicy) {
                    UMLog.mutlInfo(m.L, 3, "", null, null);
                } else if (reportPolicy$ReportStrategy2 instanceof ReportPolicy$ReportQuasiRealtime) {
                    UMLog.mutlInfo(m.M, 3, "", new String[]{"@"}, new String[]{String.valueOf(((ReportPolicy$ReportQuasiRealtime) reportPolicy$ReportStrategy2).getReportInterval() / 1000)});
                }
            } catch (Throwable unused) {
            }
        }
    }

    public ReportPolicy$ReportStrategy c() {
        b();
        return this.a;
    }

    public void a() {
        try {
            int[] iArrA = a(-1, -1);
            this.b = iArrA[0];
            this.c = iArrA[1];
        } catch (Throwable unused) {
        }
    }

    public int a(int i) {
        int iIntValue = Integer.valueOf(UMEnvelopeBuild.imprintProperty(r.g(), "test_report_interval", "-1")).intValue();
        return (iIntValue == -1 || iIntValue < 90 || iIntValue > 86400) ? i : iIntValue * 1000;
    }

    private ReportPolicy$ReportStrategy b(int i, int i2) {
        if (i == 0) {
            ReportPolicy$ReportStrategy reportPolicy$ReportStrategy = this.a;
            return reportPolicy$ReportStrategy instanceof ReportPolicy$ReportRealtime ? reportPolicy$ReportStrategy : new ReportPolicy$ReportRealtime();
        }
        if (i == 1) {
            ReportPolicy$ReportStrategy reportPolicy$ReportStrategy2 = this.a;
            return reportPolicy$ReportStrategy2 instanceof ReportPolicy$ReportAtLaunch ? reportPolicy$ReportStrategy2 : new ReportPolicy$ReportAtLaunch();
        }
        if (i == 4) {
            ReportPolicy$ReportStrategy reportPolicy$ReportStrategy3 = this.a;
            return reportPolicy$ReportStrategy3 instanceof ReportPolicy$ReportDaily ? reportPolicy$ReportStrategy3 : new ReportPolicy$ReportDaily(StatTracer.getInstance(r.g()));
        }
        if (i == 5) {
            ReportPolicy$ReportStrategy reportPolicy$ReportStrategy4 = this.a;
            return reportPolicy$ReportStrategy4 instanceof ReportPolicy$ReportWifiOnly ? reportPolicy$ReportStrategy4 : new ReportPolicy$ReportWifiOnly(r.g());
        }
        if (i == 6) {
            ReportPolicy$ReportStrategy reportPolicy$ReportStrategy5 = this.a;
            if (reportPolicy$ReportStrategy5 instanceof ReportPolicy$ReportByInterval) {
                ((ReportPolicy$ReportByInterval) reportPolicy$ReportStrategy5).setReportInterval(i2);
                return reportPolicy$ReportStrategy5;
            }
            return new ReportPolicy$ReportByInterval(StatTracer.getInstance(r.g()), i2);
        }
        if (i != 8) {
            ReportPolicy$ReportStrategy reportPolicy$ReportStrategy6 = this.a;
            if (i != 11) {
                return reportPolicy$ReportStrategy6 instanceof ReportPolicy$ReportAtLaunch ? reportPolicy$ReportStrategy6 : new ReportPolicy$ReportAtLaunch();
            }
            if (reportPolicy$ReportStrategy6 instanceof ReportPolicy$ReportQuasiRealtime) {
                ((ReportPolicy$ReportQuasiRealtime) reportPolicy$ReportStrategy6).setReportInterval(i2);
                return reportPolicy$ReportStrategy6;
            }
            ReportPolicy$ReportQuasiRealtime reportPolicy$ReportQuasiRealtime = new ReportPolicy$ReportQuasiRealtime();
            reportPolicy$ReportQuasiRealtime.setReportInterval(i2);
            return reportPolicy$ReportQuasiRealtime;
        }
        ReportPolicy$ReportStrategy reportPolicy$ReportStrategy7 = this.a;
        return reportPolicy$ReportStrategy7 instanceof ReportPolicy$SmartPolicy ? reportPolicy$ReportStrategy7 : new ReportPolicy$SmartPolicy(StatTracer.getInstance(r.g()));
    }
}
