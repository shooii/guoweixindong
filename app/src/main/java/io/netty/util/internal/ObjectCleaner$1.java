package io.netty.util.internal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ObjectCleaner$1 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        boolean z = false;
        while (true) {
            if (ObjectCleaner.access$000().isEmpty()) {
                ObjectCleaner.access$300().set(false);
                if (ObjectCleaner.access$000().isEmpty() || !ObjectCleaner.access$300().compareAndSet(false, true)) {
                    break;
                }
            } else {
                try {
                    ObjectCleaner$AutomaticCleanerReference objectCleaner$AutomaticCleanerReference = (ObjectCleaner$AutomaticCleanerReference) ObjectCleaner.access$200().remove(ObjectCleaner.access$100());
                    if (objectCleaner$AutomaticCleanerReference != null) {
                        try {
                            objectCleaner$AutomaticCleanerReference.cleanup();
                        } catch (Throwable unused) {
                        }
                        ObjectCleaner.access$000().remove(objectCleaner$AutomaticCleanerReference);
                    }
                } catch (InterruptedException unused2) {
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }
}
