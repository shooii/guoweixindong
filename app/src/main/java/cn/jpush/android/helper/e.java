package cn.jpush.android.helper;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.ad.j;
import cn.jpush.android.api.InAppSlotParams$SLOT_KEY;
import cn.jpush.android.api.JPushInterface$ErrorCode;
import cn.jpush.android.api.JPushMessage;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.local.JPushConstants;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    private static ConcurrentLinkedQueue<Long> a = new ConcurrentLinkedQueue<>();
    private static final Object c = new Object();
    private static e d;
    private ConcurrentHashMap<Long, e$a> b = new ConcurrentHashMap<>();

    public void a(Context context, Bundle bundle) {
        if (bundle == null) {
            Logger.ww("MobileNumberHelper", "[setMobileNum] bundle is bull");
            return;
        }
        int i = bundle.getInt(InAppSlotParams$SLOT_KEY.SEQ, 0);
        String string = bundle.getString("mobile");
        String strE = cn.jpush.android.cache.a.e(context);
        Logger.dd("MobileNumberHelper", "action:setMobileNum sequence:" + i + ",mobileNumber:" + string + ",lastMobileNumber:" + strE);
        if (strE != null && TextUtils.equals(string, strE)) {
            Logger.dd("MobileNumberHelper", "already set this mobile number");
            a(context, i, JPushInterface$ErrorCode.SUCCESS, string);
            return;
        }
        if (cn.jpush.android.cache.a.b(context) == 1) {
            a(context, i, JPushInterface$ErrorCode.PUSH_STOPED, string);
            return;
        }
        if (strE != null) {
            cn.jpush.android.cache.a.a(context, (String) null);
        }
        int iA = a(System.currentTimeMillis());
        if (iA != 0) {
            Logger.w("MobileNumberHelper", iA == 1 ? "set mobile number too soon,over 3 times in 10s" : "set mobile number failed,time shaft error，please try again");
            a(context, i, iA == 1 ? JPushInterface$ErrorCode.INVOKE_TOO_SOON : JPushInterface$ErrorCode.INCORRECT_TIME, string);
            return;
        }
        int iC = j.c(string);
        if (iC == 0) {
            byte[] bArrA = cn.jpush.android.z.b.a(string);
            long jA = g.a();
            this.b.put(Long.valueOf(jA), new e$a(this, i, string));
            JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, 26, 1, jA, 0L, bArrA);
            return;
        }
        Logger.dd("MobileNumberHelper", "Invalid mobile number: " + string + ", will not set mobile number this time.");
        a(context, i, iC, string);
    }

    public JPushMessage a(Context context, Intent intent) {
        JPushMessage jPushMessage;
        Object th;
        if (intent != null) {
            try {
                int intExtra = intent.getIntExtra(InAppSlotParams$SLOT_KEY.SEQ, -1);
                int intExtra2 = intent.getIntExtra(JThirdPlatFormInterface.KEY_CODE, -1);
                String stringExtra = intent.getStringExtra("mobile");
                jPushMessage = new JPushMessage();
                try {
                    jPushMessage.setSequence(intExtra);
                    jPushMessage.setErrorCode(intExtra2);
                    jPushMessage.setMobileNumber(stringExtra);
                    return jPushMessage;
                } catch (Throwable th2) {
                    th = th2;
                    Logger.w("MobileNumberHelper", "parese mobile number response to JPushMessage failed, error:" + th);
                    return jPushMessage;
                }
            } catch (Throwable th3) {
                jPushMessage = null;
                th = th3;
            }
        } else {
            return null;
        }
    }

    public static synchronized e a() {
        e eVar;
        e eVar2;
        eVar = d;
        if (eVar == null) {
            synchronized (c) {
                try {
                    eVar2 = d;
                    if (eVar2 == null) {
                        eVar2 = new e();
                        d = eVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            eVar = eVar2;
        }
        return eVar;
    }

    public void a(Context context, int i, int i2, String str) {
        try {
            Logger.d("MobileNumberHelper", "Action - onResult,sequence:" + i + ",code:" + i2 + ",mobileNumber:" + str);
            String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
            Intent intent = new Intent();
            if (TextUtils.isEmpty(messageReceiverClass)) {
                Logger.d("MobileNumberHelper", "not found messageReceiver");
            } else {
                intent = new Intent(context, Class.forName(messageReceiverClass));
                intent.setAction("mobile_result");
                intent.putExtra(InAppSlotParams$SLOT_KEY.SEQ, i);
                intent.putExtra(JThirdPlatFormInterface.KEY_CODE, i2);
                intent.putExtra("mobile", str);
            }
            b.a(context, intent);
        } catch (Throwable th) {
            Logger.ww("MobileNumberHelper", "onResult error:" + th);
        }
    }

    public void a(Context context, int i, String str) {
        Logger.dd("MobileNumberHelper", "action - setMobileNubmer, sequence:" + i + ",mobileNumber:" + str);
        Bundle bundle = new Bundle();
        bundle.putInt(InAppSlotParams$SLOT_KEY.SEQ, i);
        bundle.putString("mobile", str);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "set_mobile", bundle);
    }

    public void a(Context context, long j, int i) {
        if (this.b.size() != 0) {
            e$a e_aRemove = this.b.remove(Long.valueOf(j));
            Logger.d("MobileNumberHelper", "mobileBean:" + e_aRemove);
            if (e_aRemove == null) {
                Logger.d("MobileNumberHelper", "#unexcepted, do not find mobile number request cache");
                return;
            }
            if (i == 0) {
                cn.jpush.android.cache.a.a(context, e_aRemove.b);
            } else if (i == 11) {
                i = JPushInterface$ErrorCode.ERROR_CODE_INTERNEL_SERVER_ERROR;
            } else if (i == 10) {
                i = JPushInterface$ErrorCode.ERROR_CODE_INVALID_MOBILENUMBER;
            }
            a(context, e_aRemove.a, i, e_aRemove.b);
        }
    }

    private static int a(long j) {
        if (a.size() >= 3) {
            long jLongValue = j - a.element().longValue();
            if (jLongValue < 0) {
                a.clear();
                return 2;
            }
            if (jLongValue <= 10000) {
                return 1;
            }
            while (a.size() >= 3) {
                a.poll();
            }
        }
        a.offer(Long.valueOf(j));
        return 0;
    }
}
