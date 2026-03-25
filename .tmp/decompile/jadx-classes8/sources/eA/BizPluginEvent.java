package eA;

import kotlin.Metadata;

/* JADX INFO: renamed from: eA.e, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: BizPluginEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\rB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B'\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0006\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\r\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0018"}, d2 = {"LeA/e;", "LUp/a;", "", "type", "", "any", "<init>", "(ILjava/lang/Object;)V", "", "executionId", "(ILjava/lang/Object;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "c", "setExecutionId", "(Ljava/lang/String;)V", "b", "I", "()I", "Ljava/lang/Object;", "()Ljava/lang/Object;", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BizPluginEvent extends Up.a {
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String executionId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Object any;

    public BizPluginEvent(int i, Object obj) {
        this.type = i;
        this.any = obj;
    }

    @Override // Up.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public Object getAny() {
        return this.any;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getExecutionId() {
        return this.executionId;
    }

    public String toString() {
        return "BizPluginEvent(eventType=" + getType() + ", any=" + getAny() + ", executionId=" + this.executionId + ")";
    }

    public BizPluginEvent(int i, Object obj, String str) {
        this.type = i;
        this.any = obj;
        this.executionId = str;
    }
}
