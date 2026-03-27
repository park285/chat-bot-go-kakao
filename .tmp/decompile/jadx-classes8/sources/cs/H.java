package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TchChatLogMetaEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001BA\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0014\u0010\u0017R\u001a\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcs/H;", "", "", "chatLogId", "", "type", "serviceId", "messageId", "", "needRefresh", "value", "<init>", "(JLjava/lang/String;Ljava/lang/String;JZLjava/lang/String;)V", "a", "J", "()J", "b", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "c", "d", "Z", "()Z", "f", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long chatLogId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String serviceId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long messageId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean needRefresh;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String value;

    public H(long j, String str, String str2, long j2, boolean z, String str3) {
        Intrinsics.j(str, "type");
        Intrinsics.j(str2, "serviceId");
        Intrinsics.j(str3, "value");
        this.chatLogId = j;
        this.type = str;
        this.serviceId = str2;
        this.messageId = j2;
        this.needRefresh = z;
        this.value = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getChatLogId() {
        return this.chatLogId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getNeedRefresh() {
        return this.needRefresh;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getServiceId() {
        return this.serviceId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getValue() {
        return this.value;
    }
}
