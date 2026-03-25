package eA;

import kotlin.Metadata;

/* JADX INFO: compiled from: VideoTranscoderEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0013\u0010\u000eR\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0015¨\u0006\u0017"}, d2 = {"LeA/O;", "LUp/a;", "", "type", "", "sendingLogId", "progress", "<init>", "(IJI)V", "", "toString", "()Ljava/lang/String;", "a", "I", "()I", "b", "J", "d", "()J", "c", "", "()Ljava/lang/Object;", "any", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class O extends Up.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long sendingLogId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int progress;

    public O(int i, long j, int i2) {
        this.type = i;
        this.sendingLogId = j;
        this.progress = i2;
    }

    @Override // Up.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getType() {
        return this.type;
    }

    public Object b() {
        return Long.valueOf(this.sendingLogId);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getSendingLogId() {
        return this.sendingLogId;
    }

    public String toString() {
        return O.class.getSimpleName() + "." + getType() + " " + b();
    }
}
