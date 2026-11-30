package cn.jiguang.v;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import cn.jiguang.android.IDataShare;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$b {
    private static volatile f$b b;
    private final ConcurrentHashMap<String, LinkedBlockingQueue<f$b$a>> a = new ConcurrentHashMap<>();

    private f$b() {
    }

    private f$b$a b(String str) {
        try {
            LinkedBlockingQueue<f$b$a> linkedBlockingQueue = this.a.get(str);
            if (linkedBlockingQueue == null) {
                return null;
            }
            return linkedBlockingQueue.poll();
        } catch (Exception e) {
            cn.jiguang.w.f.i("MessageQueueManager", "从队列获取消息失败: " + e.getMessage());
            return null;
        }
    }

    public synchronized Bundle a(Context context, Uri uri, String str) {
        if (context == null || str == null) {
            cn.jiguang.w.f.i("MessageQueueManager", "callMessage: context或toProcess为空");
            return null;
        }
        try {
            f$b$a f_b_aB = b(str);
            Bundle bundleCall = null;
            while (f_b_aB != null) {
                try {
                    cn.jiguang.w.f.c("MessageQueueManager", "sendByProvider, uri=" + f.a(f_b_aB.c()) + "," + uri + ", componentCls=" + f_b_aB.a() + ", action=" + f_b_aB.b());
                    bundleCall = context.getContentResolver().call(uri, f_b_aB.a(), f_b_aB.b(), f_b_aB.c());
                    f_b_aB = b(str);
                } catch (Exception e) {
                    cn.jiguang.w.f.i("MessageQueueManager", "发送消息失败: " + e.getMessage());
                    a(f_b_aB, str);
                    throw e;
                }
            }
            return bundleCall;
        } catch (Exception e2) {
            cn.jiguang.w.f.l("MessageQueueManager", "callMessage发生异常: " + e2.getMessage());
            return null;
        }
    }

    public static f$b a() {
        if (b == null) {
            synchronized (f$b.class) {
                try {
                    if (b == null) {
                        b = new f$b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    private LinkedBlockingQueue<f$b$a> a(String str) {
        LinkedBlockingQueue<f$b$a> linkedBlockingQueue;
        LinkedBlockingQueue<f$b$a> linkedBlockingQueue2 = this.a.get(str);
        if (linkedBlockingQueue2 != null) {
            return linkedBlockingQueue2;
        }
        synchronized (this.a) {
            try {
                linkedBlockingQueue = this.a.get(str);
                if (linkedBlockingQueue == null) {
                    linkedBlockingQueue = new LinkedBlockingQueue<>(1000);
                    this.a.put(str, linkedBlockingQueue);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return linkedBlockingQueue;
    }

    public synchronized void a(IDataShare iDataShare, String str) {
        if (iDataShare == null || str == null) {
            cn.jiguang.w.f.i("MessageQueueManager", "sendMessage: aidl或toProcess为空");
            return;
        }
        f$b$a f_b_aB = b(str);
        while (f_b_aB != null) {
            try {
                cn.jiguang.w.f.c("MessageQueueManager", "sendByAidl queue, " + f.a(f_b_aB.c()) + "," + f_b_aB.a() + "," + f_b_aB.b());
                iDataShare.onAction(f_b_aB.a(), f_b_aB.b(), f_b_aB.c());
                f_b_aB = b(str);
            } catch (RemoteException e) {
                cn.jiguang.w.f.i("MessageQueueManager", "sendMessage RemoteException: " + e.getMessage());
                a(f_b_aB, str);
                throw e;
            }
        }
    }

    private void a(f$b$a f_b_a, String str) {
        try {
            LinkedBlockingQueue<f$b$a> linkedBlockingQueueA = a(str);
            if (linkedBlockingQueueA != null) {
                LinkedBlockingQueue<f$b$a> linkedBlockingQueue = new LinkedBlockingQueue<>(1000);
                do {
                    linkedBlockingQueue.offer(f_b_a);
                    f_b_a = linkedBlockingQueueA.poll();
                } while (f_b_a != null);
                this.a.put(str, linkedBlockingQueue);
            }
        } catch (Exception e) {
            cn.jiguang.w.f.l("MessageQueueManager", "重新入队失败: " + e.getMessage());
        }
    }

    public synchronized boolean a(Context context, String str, String str2, Bundle bundle, String str3) {
        try {
            cn.jiguang.w.f.c("MessageQueueManager", "开始添加消息到队列 - componentCls: " + str + ", action: " + str2 + ", toProcess: " + str3);
            if (!a(bundle, str3)) {
                return false;
            }
            f$b$a f_b_a = new f$b$a(context, str, str2, bundle, str3);
            LinkedBlockingQueue<f$b$a> linkedBlockingQueueA = a(str3);
            boolean zOffer = linkedBlockingQueueA.offer(f_b_a);
            if (!zOffer) {
                cn.jiguang.w.f.i("MessageQueueManager", "消息添加到队列失败 - 队列可能已满:" + linkedBlockingQueueA.size());
            }
            return zOffer;
        } catch (Exception e) {
            cn.jiguang.w.f.i("MessageQueueManager", "添加消息到队列失败: " + e.getMessage());
            return false;
        }
        throw th;
    }

    public boolean a(Bundle bundle, String str) {
        if (bundle == null || str == null) {
            return false;
        }
        if (bundle.containsKey("jpush_JMessenger_message_id")) {
            return true;
        }
        cn.jiguang.w.f.i("MessageQueueManager", "消息缺少ID，不是要处理的信息，不添加到队列");
        return false;
    }
}
