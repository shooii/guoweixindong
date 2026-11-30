package cn.jpush.android.ab;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jpush.android.api.JPushInterface$ErrorCode;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.service.TagAliasReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static volatile c a;
    private static final Object b = new Object();
    private ConcurrentHashMap<Long, c$a> c = new ConcurrentHashMap<>();

    private boolean b(Context context, c$a c_a) {
        Context context2;
        String strA;
        String str;
        Logger.d("TagAliasNewProtoRetryHelper", "action - onSendAgain, tagAliasCacheNode:" + c_a);
        if (c_a == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "onSendAgain - tagAliasCacheNode was null");
            return false;
        }
        int i = c_a.a;
        if (i == 1) {
            context2 = context;
            strA = b.a(context2, c_a.d, c_a.c, c_a.b, c_a.g, c_a.h);
        } else {
            context2 = context;
            if (i == 2) {
                strA = b.a(context2, c_a.f, c_a.c, i);
            } else if (i == 3) {
                strA = b.a(context2, (Map<String, Object>) null, c_a.c, c_a.b);
            } else {
                if (i != 4) {
                    Logger.d("TagAliasNewProtoRetryHelper", "unsupport proto type");
                    return false;
                }
                strA = "PROTO_TYPE_PUSH_STATUS";
            }
        }
        if (strA == null) {
            return false;
        }
        if (c_a.i > 200) {
            this.c.remove(Long.valueOf(c_a.c));
            b.a(context2, c_a.a, JPushInterface$ErrorCode.ERROR_CODE_TOO_BUSY, c_a.c, c_a.b);
            str = "same tag/alias request times greate than 200";
        } else {
            int i2 = c_a.a;
            if (i2 == 3) {
                b.a(context2, c_a.c, strA, c_a.b);
            } else {
                long j = c_a.c;
                if (i2 == 4) {
                    b.a(context2, j, c_a.b);
                } else {
                    b.a(context2, i2, j, strA);
                }
            }
            c_a.i++;
            this.c.put(Long.valueOf(c_a.c), c_a);
            str = "send request success";
        }
        Logger.d("TagAliasNewProtoRetryHelper", str);
        return true;
    }

    public Intent a(Context context, long j, int i, JSONObject jSONObject, Intent intent) {
        String str;
        String str2;
        Logger.d("TagAliasNewProtoRetryHelper", "action - onTagAliasResponse, seqID:" + j + ",errorCode:" + i + ",intent:" + intent);
        c$a c_a = this.c.get(Long.valueOf(j));
        StringBuilder sb = new StringBuilder("tagAliasCacheNode:");
        sb.append(c_a);
        Logger.d("TagAliasNewProtoRetryHelper", sb.toString());
        this.c.remove(Long.valueOf(j));
        if (jSONObject == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "responseJson was null");
            return intent;
        }
        if (c_a == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "tagAliasCacheNode was null");
            return intent;
        }
        if (!a(context, i, c_a)) {
            if (i != 0) {
                if (i == 100) {
                    long jOptLong = jSONObject.optLong("wait", -1L);
                    Logger.ww("TagAliasNewProtoRetryHelper", "set tag/alias action will freeze " + jOptLong + " seconds");
                    if (jOptLong > 0) {
                        cn.jpush.android.cache.a.a(context, jOptLong);
                    }
                }
                int iA = a(c_a.a, i);
                intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, iA);
                Logger.d("TagAliasNewProtoRetryHelper", "mapped errorCode:" + iA);
                return intent;
            }
            c_a.i = 0;
            if (c_a.b == 5) {
                c_a.g = jSONObject.optInt("total", -1);
                c_a.h = jSONObject.optInt("curr", -1);
                a(jSONObject, c_a);
            }
            if (a(context, c_a)) {
                c_a.h++;
                Logger.d("TagAliasNewProtoRetryHelper", "load next page, currpage:" + c_a.h + ",totalPage:" + c_a.g);
                if (a(context, c_a.a, c_a.c, c_a.b)) {
                    return null;
                }
                str2 = b(context, c_a) ? "get next page request was sended" : "retry action was sended";
            }
            int i2 = c_a.b;
            if (i2 == 5) {
                int i3 = c_a.a;
                if (i3 == 1) {
                    if (c_a.d.size() > 0) {
                        intent.putStringArrayListExtra("tags", c_a.d);
                        return intent;
                    }
                } else if (i3 == 2 && (str = c_a.f) != null) {
                    intent.putExtra("alias", str);
                    return intent;
                }
            } else if (i2 == 6) {
                if (c_a.a == 1) {
                    intent.putExtra("validated", jSONObject.optBoolean("validated", false));
                    return intent;
                }
                Logger.w("TagAliasNewProtoRetryHelper", "unsupport  proto type");
            }
            return intent;
        }
        Logger.d("TagAliasNewProtoRetryHelper", str2);
        return null;
    }

    public Intent a(Context context, long j, int i, Intent intent) {
        Logger.d("TagAliasNewProtoRetryHelper", "action - onProsResponse, seqID:" + j + ",errorCode:" + i + ",intent:" + intent);
        c$a c_a = this.c.get(Long.valueOf(j));
        StringBuilder sb = new StringBuilder("tagAliasCacheNode:");
        sb.append(c_a);
        Logger.d("TagAliasNewProtoRetryHelper", sb.toString());
        this.c.remove(Long.valueOf(j));
        if (c_a == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "tagAliasCacheNode was null");
            return intent;
        }
        if (a(context, i, c_a)) {
            Logger.d("TagAliasNewProtoRetryHelper", "retry action was sended");
            return null;
        }
        if (i != 0) {
            int iA = a(c_a.a, i);
            intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, iA);
            Logger.d("TagAliasNewProtoRetryHelper", "mapped errorCode:" + iA);
        }
        return intent;
    }

    public int a(int i, int i2) {
        if (i != 0) {
            if (i2 == 17) {
                try {
                    return JPushInterface$ErrorCode.ERROR_CODE_ALIAS_LIMIT;
                } catch (Throwable unused) {
                    return JPushInterface$ErrorCode.ERROR_CODE_INVALIDREQ;
                }
            }
            if (i2 == 100) {
                return JPushInterface$ErrorCode.ERROR_CODE_SERVER_UNAVAILABLE;
            }
            if (i2 == 1013) {
                return JPushInterface$ErrorCode.ERROR_CODE_APPKEY_NOT_AUTH_TO_SET_PROPERTY;
            }
            if (i2 == 1014) {
                return JPushInterface$ErrorCode.ERROR_CODE_PROPERTY_ERROR;
            }
            switch (i2) {
                case 1:
                case 2:
                    return JPushInterface$ErrorCode.ERROR_CODE_TOO_BUSY;
                case 3:
                    return JPushInterface$ErrorCode.ERROR_CODE_BLACKLIST;
                case 4:
                    return JPushInterface$ErrorCode.ERROR_CODE_INVALIDUSER;
                case 5:
                    return JPushInterface$ErrorCode.ERROR_CODE_INVALIDREQ;
                case 6:
                    return JPushInterface$ErrorCode.ERROR_CODE_INTERNEL_SERVER_ERROR;
                case 7:
                case 8:
                    return JPushInterface$ErrorCode.ERROR_CODE_GET_FAILED;
                case 9:
                    return JPushInterface$ErrorCode.ERROR_CODE_TOO_MANY_TAGS;
            }
        }
        return i2;
    }

    public c$a a(long j) {
        Logger.d("TagAliasNewProtoRetryHelper", "action - onTagAliasTimeOut :" + j);
        c$a c_aRemove = this.c.remove(Long.valueOf(j));
        Logger.d("TagAliasNewProtoRetryHelper", "onTagAliasTimeOut,removed cachenode:" + c_aRemove);
        return c_aRemove;
    }

    public c$a a(Context context, long j, int i) {
        Logger.d("TagAliasNewProtoRetryHelper", "action - onPushStatusResponse, seqID:" + j + ",errorCode:" + i);
        c$a c_a = this.c.get(Long.valueOf(j));
        StringBuilder sb = new StringBuilder("tagAliasCacheNode:");
        sb.append(c_a);
        Logger.d("TagAliasNewProtoRetryHelper", sb.toString());
        this.c.remove(Long.valueOf(j));
        if (c_a == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "tagAliasCacheNode was null");
            return c_a;
        }
        if (!a(context, i, c_a)) {
            return c_a;
        }
        Logger.d("TagAliasNewProtoRetryHelper", "retry action was sended");
        return null;
    }

    private c$a a(JSONObject jSONObject, c$a c_a) {
        Logger.d("TagAliasNewProtoRetryHelper", "action - onUpdateCacheNode,responseJson:" + jSONObject + ",tagAliasCacheNode:" + c_a);
        if (c_a == null) {
            Logger.w("TagAliasNewProtoRetryHelper", "tagAliasCacheNode was null");
            return null;
        }
        if (TextUtils.equals(jSONObject.optString("op"), "get")) {
            if (c_a.a == 1) {
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("tags");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            arrayList.add(jSONArrayOptJSONArray.getString(i));
                        }
                        if (arrayList.size() > 0) {
                            c_a.d.addAll(arrayList);
                            return c_a;
                        }
                    }
                } catch (Throwable th) {
                    Logger.e("TagAliasNewProtoRetryHelper", "parse tag list failed - error:" + th);
                    return c_a;
                }
            } else {
                String strOptString = jSONObject.optString("alias");
                if (strOptString != null) {
                    c_a.f = strOptString;
                }
            }
        }
        return c_a;
    }

    public static c a() {
        if (a == null) {
            synchronized (b) {
                try {
                    if (a == null) {
                        a = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public void a(int i, int i2, long j, ArrayList<String> arrayList, String str, Map<String, Object> map) {
        c$a c_a = new c$a(this, i, i2, j, arrayList, map, str);
        Logger.d("TagAliasNewProtoRetryHelper", "action - createNewCacheNode, tagAliasCacheNode:" + c_a);
        this.c.put(Long.valueOf(j), c_a);
    }

    public void a(Context context) {
        try {
            ConcurrentHashMap<Long, c$a> concurrentHashMap = this.c;
            if (concurrentHashMap == null || concurrentHashMap.size() <= 0) {
                return;
            }
            Iterator<Map$Entry<Long, c$a>> it = this.c.entrySet().iterator();
            while (it.hasNext()) {
                b(context, it.next().getValue());
            }
        } catch (Throwable unused) {
        }
    }

    public boolean a(int i) {
        ConcurrentHashMap<Long, c$a> concurrentHashMap = this.c;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return true;
        }
        Iterator<Map$Entry<Long, c$a>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            c$a value = it.next().getValue();
            if (value != null && value.a == i) {
                return false;
            }
        }
        return true;
    }

    public boolean a(Context context, int i, long j, int i2) {
        if ((i != 1 && i != 2 && i != 3 && i != 4) || !cn.jpush.android.cache.a.j(context)) {
            return false;
        }
        Logger.w("TagAliasNewProtoRetryHelper", "tag/alias action was freezed");
        b.a(context, i, JPushInterface$ErrorCode.ERROR_CODE_SERVER_UNAVAILABLE, j, i2);
        return true;
    }

    private boolean a(Context context, int i, c$a c_a) {
        int i2;
        Logger.d("TagAliasNewProtoRetryHelper", "action - CheckAndSendAgain, errorCode:" + i + ",tagAliasCacheNode:" + c_a);
        if (i != 1 || (i2 = c_a.i) != 0) {
            return false;
        }
        c_a.i = i2 + 1;
        if (a(context, c_a.a, c_a.c, c_a.b)) {
            return true;
        }
        return b(context, c_a);
    }

    private boolean a(Context context, c$a c_a) {
        String str;
        if (c_a == null) {
            str = "tagAlias cache was null";
        } else {
            Logger.d("TagAliasNewProtoRetryHelper", "action - onTagAliasResponse, tagAliasCacheNode:" + c_a);
            if (c_a.h < c_a.g) {
                return true;
            }
            str = "all tags info was loaded";
        }
        Logger.d("TagAliasNewProtoRetryHelper", str);
        return false;
    }
}
