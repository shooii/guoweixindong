package cn.jiguang.c;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.ad.g;
import cn.jiguang.ad.j;
import cn.jiguang.api.JDispatchAction;
import cn.jiguang.av.t;
import cn.jiguang.internal.JConstants;
import cn.jiguang.v.l;
import cn.jiguang.w.f;
import com.amap.api.services.district.DistrictSearchQuery;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends JDispatchAction {
    private void a(Context context, ByteBuffer byteBuffer) {
        JSONObject jSONObjectA = a(byteBuffer);
        if (jSONObjectA == null) {
            return;
        }
        try {
            int iOptInt = jSONObjectA.optInt("cmd");
            JSONObject jSONObjectOptJSONObject = jSONObjectA.optJSONObject("content");
            f.c("JCoreDispatchAction", "deal command, cmd: " + iOptInt + ", content: " + (jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : ""));
            if (iOptInt == 75) {
                g.a().a(jSONObjectOptJSONObject);
            } else if (iOptInt == 84) {
                l.a(context, jSONObjectOptJSONObject);
            }
            Bundle bundle = new Bundle();
            bundle.putByteArray("RESPONSE_BODY", byteBuffer.array());
            cn.jiguang.i.a.a(context, "cmd", bundle);
        } catch (Throwable th) {
            f.i("JCoreDispatchAction", "deal command failed, " + th.getMessage());
        }
    }

    private void b(Context context, ByteBuffer byteBuffer) {
        try {
            if (byteBuffer != null) {
                short s = byteBuffer.getShort();
                f.d("JCoreDispatchAction", "setCountry code:" + ((int) s));
                if (s == 0) {
                    return;
                }
            } else {
                f.d("JCoreDispatchAction", "setCountry body null");
            }
        } catch (Throwable th) {
            f.d("JCoreDispatchAction", "setCountry fail:", th);
        }
        g.a().a(context, "tcp_a25", new Bundle());
    }

    @Override // cn.jiguang.api.JDispatchAction
    public void dispatchMessage(Context context, String str, int i, int i2, long j, long j2, ByteBuffer byteBuffer) {
        try {
            a(context, j2, i, byteBuffer);
        } catch (Throwable th) {
            f.i("JCoreDispatchAction", "dispatchMessage failed:" + th.getMessage());
        }
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getLogPriority(String str) {
        return (short) 0;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getLoginFlag(String str) {
        return (short) 0;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getRegFlag(String str) {
        return (short) 0;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getRegPriority(String str) {
        return (short) 3;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public String getReportVersionKey(String str) {
        return "core_sdk_ver";
    }

    @Override // cn.jiguang.api.JDispatchAction
    public String getSdkVersion(String str) {
        return cn.jiguang.a.a.c;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public short getUserCtrlProperty(String str) {
        return (short) 6;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public boolean isSupportedCMD(String str, int i) {
        return i == 0 || i == 1 || i == 19 || i == 25 || i == 26 || i == 30 || i == 32;
    }

    @Override // cn.jiguang.api.JDispatchAction
    public void onActionRun(Context context, String str, String str2, Bundle bundle) {
        if (bundle != null) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                cn.jiguang.f.b.a(str2, bundle);
                if (!str2.equals("asm") && !str2.equals("asmr")) {
                    if (str2.equals("lbsenable")) {
                        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.ap().a(Boolean.valueOf(bundle.getBoolean("enable")))});
                        return;
                    }
                    if (str2.equals("lbsforenry")) {
                        try {
                            long j = bundle.getLong("forenry");
                            f.c("JCoreDispatchAction", "setLbsPermissionDialogShieldDelay=" + j);
                            if (((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.am())).longValue() <= 0) {
                                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.am().a(Long.valueOf(System.currentTimeMillis()))});
                            }
                            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.ao().a(j > 0 ? Long.valueOf(j) : null)});
                            return;
                        } catch (Throwable th) {
                            f.l("JCoreDispatchAction", "onActionRun failed:" + th);
                            return;
                        }
                    }
                    if (!str2.equals("notification_state")) {
                        if (!str2.equals("old_cmd")) {
                            if (str2.equals("user_present")) {
                                return;
                            }
                            if (!str2.equals("set_wake_enable")) {
                                if (str2.equals("open_log")) {
                                    a(context, bundle);
                                    return;
                                } else if (DistrictSearchQuery.KEYWORDS_COUNTRY.equals(str2)) {
                                    JConstants.testCountry = bundle.getString(DistrictSearchQuery.KEYWORDS_COUNTRY);
                                    return;
                                } else {
                                    if ("save_exception_data".equals(str2)) {
                                        cn.jiguang.as.a.a().a(bundle);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                    cn.jiguang.i.a.a(context, str2, bundle);
                }
            } catch (Throwable th2) {
                f.i("JCoreDispatchAction", "onActionRun failed:" + th2.getMessage());
            }
        }
    }

    @Override // cn.jiguang.api.JDispatchAction
    public void handleMessage(Context context, String str, Object obj) {
    }

    private void a(Context context, long j, int i, ByteBuffer byteBuffer) {
        if (i == 19) {
            g.a().a(context, "tcp_a18", (Bundle) null);
            return;
        }
        if (i == 41) {
            b(context, byteBuffer);
            return;
        }
        if (i == 25) {
            a(context, byteBuffer);
            return;
        }
        if (i == 26 && byteBuffer != null) {
            short s = byteBuffer.getShort();
            if (s == 0) {
                j.a().a(context, j);
            } else {
                j.a().a(context, j, s);
            }
        }
    }

    private void a(Context context, Bundle bundle) {
        if (bundle != null) {
            try {
                JSONObject jSONObject = new JSONObject(t.b(bundle.getString("aes"), cn.jiguang.a.a.j));
                f.c("JCoreDispatchAction", "jsonObject=" + jSONObject);
                cn.jiguang.d.a.a(context, jSONObject);
                if (jSONObject.has("u_l")) {
                    f.c("JCoreDispatchAction", "startUpload");
                    cn.jiguang.w.b.b(context);
                }
                if (jSONObject.has("e_l")) {
                    f.c("JCoreDispatchAction", "set e_l");
                    cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.ay().a(Boolean.valueOf(jSONObject.optBoolean("e_l")))});
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static JSONObject a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteBuffer.array());
            byteBufferWrap.getLong();
            byte[] bArr = new byte[byteBufferWrap.getShort()];
            byteBufferWrap.get(bArr);
            String str = new String(bArr, "UTF-8");
            f.c("JCoreDispatchAction", "parseBundle2Json content: ".concat(str));
            return new JSONObject(str);
        } catch (Exception e) {
            f.i("JCoreDispatchAction", "parseBundle2Json exception:" + e.getMessage());
            return null;
        }
    }
}
