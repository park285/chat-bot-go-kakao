package as;

import kotlin.Metadata;

/* JADX INFO: renamed from: as.c0, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ChatLogDao.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\f¨\u0006\u0016"}, d2 = {"Las/c0;", "", "", "mx", "", "cnt", "<init>", "(JI)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MaxChatLogIdAndCount {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long mx;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int cnt;

    public MaxChatLogIdAndCount(long j, int i) {
        this.mx = j;
        this.cnt = i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCnt() {
        return this.cnt;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getMx() {
        return this.mx;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaxChatLogIdAndCount)) {
            return false;
        }
        MaxChatLogIdAndCount maxChatLogIdAndCount = (MaxChatLogIdAndCount) other;
        return this.mx == maxChatLogIdAndCount.mx && this.cnt == maxChatLogIdAndCount.cnt;
    }

    public int hashCode() {
        return (Long.hashCode(this.mx) * 31) + Integer.hashCode(this.cnt);
    }

    public String toString() {
        return "MaxChatLogIdAndCount(mx=" + this.mx + ", cnt=" + this.cnt + ")";
    }
}
