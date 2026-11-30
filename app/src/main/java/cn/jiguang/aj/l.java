package cn.jiguang.aj;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
final class l {
    private final k a;

    public l(k kVar) {
        this.a = kVar;
    }

    public List<cn.jiguang.ak.h> a(Map<Thread, StackTraceElement[]> map, List<Long> list) {
        Thread threadCurrentThread = Thread.currentThread();
        if (map.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!map.containsKey(threadCurrentThread)) {
            map.put(threadCurrentThread, threadCurrentThread.getStackTrace());
        }
        for (Map$Entry<Thread, StackTraceElement[]> map$Entry : map.entrySet()) {
            Thread key = map$Entry.getKey();
            arrayList.add(a(key == threadCurrentThread || (list != null && list.contains(Long.valueOf(key.getId()))), map$Entry.getValue(), map$Entry.getKey()));
        }
        return arrayList;
    }

    public List<cn.jiguang.ak.h> a(List<Long> list) {
        return a(Thread.getAllStackTraces(), list);
    }

    private cn.jiguang.ak.h a(boolean z, StackTraceElement[] stackTraceElementArr, Thread thread) {
        cn.jiguang.ak.h hVar = new cn.jiguang.ak.h();
        hVar.a(thread.getName());
        hVar.a(Integer.valueOf(thread.getPriority()));
        hVar.a(Long.valueOf(thread.getId()));
        hVar.c(Boolean.valueOf(thread.isDaemon()));
        hVar.b(thread.getState().name());
        hVar.a(Boolean.valueOf(z));
        hVar.b(Boolean.valueOf(cn.jiguang.ar.a.a(thread)));
        cn.jiguang.ak.g gVar = new cn.jiguang.ak.g(this.a.a(stackTraceElementArr));
        gVar.a(Boolean.TRUE);
        hVar.a(gVar);
        return hVar;
    }
}
