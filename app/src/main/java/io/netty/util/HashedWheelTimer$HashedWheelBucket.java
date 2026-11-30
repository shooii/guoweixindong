package io.netty.util;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HashedWheelTimer$HashedWheelBucket {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private HashedWheelTimer$HashedWheelTimeout head;
    private HashedWheelTimer$HashedWheelTimeout tail;

    private HashedWheelTimer$HashedWheelBucket() {
    }

    private HashedWheelTimer$HashedWheelTimeout pollTimeout() {
        HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout = this.head;
        if (hashedWheelTimer$HashedWheelTimeout == null) {
            return null;
        }
        HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout2 = hashedWheelTimer$HashedWheelTimeout.next;
        if (hashedWheelTimer$HashedWheelTimeout2 == null) {
            this.head = null;
            this.tail = null;
        } else {
            this.head = hashedWheelTimer$HashedWheelTimeout2;
            hashedWheelTimer$HashedWheelTimeout2.prev = null;
        }
        hashedWheelTimer$HashedWheelTimeout.next = null;
        hashedWheelTimer$HashedWheelTimeout.prev = null;
        hashedWheelTimer$HashedWheelTimeout.bucket = null;
        return hashedWheelTimer$HashedWheelTimeout;
    }

    public void addTimeout(HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout) {
        hashedWheelTimer$HashedWheelTimeout.bucket = this;
        if (this.head == null) {
            this.tail = hashedWheelTimer$HashedWheelTimeout;
            this.head = hashedWheelTimer$HashedWheelTimeout;
        } else {
            HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout2 = this.tail;
            hashedWheelTimer$HashedWheelTimeout2.next = hashedWheelTimer$HashedWheelTimeout;
            hashedWheelTimer$HashedWheelTimeout.prev = hashedWheelTimer$HashedWheelTimeout2;
            this.tail = hashedWheelTimer$HashedWheelTimeout;
        }
    }

    public void clearTimeouts(Set<Timeout> set) {
        while (true) {
            HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeoutPollTimeout = pollTimeout();
            if (hashedWheelTimer$HashedWheelTimeoutPollTimeout == null) {
                return;
            }
            if (!hashedWheelTimer$HashedWheelTimeoutPollTimeout.isExpired() && !hashedWheelTimer$HashedWheelTimeoutPollTimeout.isCancelled()) {
                set.add(hashedWheelTimer$HashedWheelTimeoutPollTimeout);
            }
        }
    }

    public void expireTimeouts(long j) {
        HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeoutRemove = this.head;
        while (hashedWheelTimer$HashedWheelTimeoutRemove != null) {
            HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeoutRemove2 = hashedWheelTimer$HashedWheelTimeoutRemove.next;
            if (hashedWheelTimer$HashedWheelTimeoutRemove.remainingRounds <= 0) {
                hashedWheelTimer$HashedWheelTimeoutRemove2 = remove(hashedWheelTimer$HashedWheelTimeoutRemove);
                if (HashedWheelTimer$HashedWheelTimeout.access$800(hashedWheelTimer$HashedWheelTimeoutRemove) > j) {
                    throw new IllegalStateException(String.format("timeout.deadline (%d) > deadline (%d)", Long.valueOf(HashedWheelTimer$HashedWheelTimeout.access$800(hashedWheelTimer$HashedWheelTimeoutRemove)), Long.valueOf(j)));
                }
                hashedWheelTimer$HashedWheelTimeoutRemove.expire();
            } else if (hashedWheelTimer$HashedWheelTimeoutRemove.isCancelled()) {
                hashedWheelTimer$HashedWheelTimeoutRemove = remove(hashedWheelTimer$HashedWheelTimeoutRemove);
            } else {
                hashedWheelTimer$HashedWheelTimeoutRemove.remainingRounds--;
            }
            hashedWheelTimer$HashedWheelTimeoutRemove = hashedWheelTimer$HashedWheelTimeoutRemove2;
        }
    }

    public HashedWheelTimer$HashedWheelTimeout remove(HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout) {
        HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout2 = hashedWheelTimer$HashedWheelTimeout.next;
        HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout3 = hashedWheelTimer$HashedWheelTimeout.prev;
        if (hashedWheelTimer$HashedWheelTimeout3 != null) {
            hashedWheelTimer$HashedWheelTimeout3.next = hashedWheelTimer$HashedWheelTimeout2;
        }
        HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout4 = hashedWheelTimer$HashedWheelTimeout.next;
        if (hashedWheelTimer$HashedWheelTimeout4 != null) {
            hashedWheelTimer$HashedWheelTimeout4.prev = hashedWheelTimer$HashedWheelTimeout3;
        }
        HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout5 = this.head;
        HashedWheelTimer$HashedWheelTimeout hashedWheelTimer$HashedWheelTimeout6 = this.tail;
        if (hashedWheelTimer$HashedWheelTimeout == hashedWheelTimer$HashedWheelTimeout5) {
            if (hashedWheelTimer$HashedWheelTimeout == hashedWheelTimer$HashedWheelTimeout6) {
                this.tail = null;
                this.head = null;
            } else {
                this.head = hashedWheelTimer$HashedWheelTimeout2;
            }
        } else if (hashedWheelTimer$HashedWheelTimeout == hashedWheelTimer$HashedWheelTimeout6) {
            this.tail = hashedWheelTimer$HashedWheelTimeout.prev;
        }
        hashedWheelTimer$HashedWheelTimeout.prev = null;
        hashedWheelTimer$HashedWheelTimeout.next = null;
        hashedWheelTimer$HashedWheelTimeout.bucket = null;
        HashedWheelTimer.access$1100(HashedWheelTimer$HashedWheelTimeout.access$1300(hashedWheelTimer$HashedWheelTimeout)).decrementAndGet();
        return hashedWheelTimer$HashedWheelTimeout2;
    }

    public /* synthetic */ HashedWheelTimer$HashedWheelBucket(HashedWheelTimer$1 hashedWheelTimer$1) {
        this();
    }
}
