package eu;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eu.d, reason: from toString */
/* JADX INFO: compiled from: ExpiringMediaAlarmItemUiState.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001c\u0010\u001fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b$\u0010)R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010!\u001a\u0004\b \u0010#¨\u0006*"}, d2 = {"Leu/d;", "", "", "alarmLogId", "alarmLogCreatedAt", "", "LYt/f;", "items", "Leu/c;", "text", "Leu/b;", "summary", "Leu/a;", "previewList", "<init>", "(JJLjava/util/List;Leu/c;Leu/b;Ljava/util/List;)V", "", "f", "()Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "c", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "d", "Leu/c;", "e", "()Leu/c;", "Leu/b;", "()Leu/b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ExpiringMediaAlarmItemUiState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long alarmLogId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long alarmLogCreatedAt;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final List<Yt.f> items;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Text text;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Summary summary;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Preview> previewList;

    /* JADX WARN: Multi-variable type inference failed */
    public ExpiringMediaAlarmItemUiState(long j, long j2, List<? extends Yt.f> list, Text text, Summary summary, List<Preview> list2) {
        Intrinsics.j(list, "items");
        Intrinsics.j(text, "text");
        Intrinsics.j(summary, "summary");
        Intrinsics.j(list2, "previewList");
        this.alarmLogId = j;
        this.alarmLogCreatedAt = j2;
        this.items = list;
        this.text = text;
        this.summary = summary;
        this.previewList = list2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getAlarmLogCreatedAt() {
        return this.alarmLogCreatedAt;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getAlarmLogId() {
        return this.alarmLogId;
    }

    public final List<Preview> c() {
        return this.previewList;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Summary getSummary() {
        return this.summary;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Text getText() {
        return this.text;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpiringMediaAlarmItemUiState)) {
            return false;
        }
        ExpiringMediaAlarmItemUiState expiringMediaAlarmItemUiState = (ExpiringMediaAlarmItemUiState) other;
        return this.alarmLogId == expiringMediaAlarmItemUiState.alarmLogId && this.alarmLogCreatedAt == expiringMediaAlarmItemUiState.alarmLogCreatedAt && Intrinsics.e(this.items, expiringMediaAlarmItemUiState.items) && Intrinsics.e(this.text, expiringMediaAlarmItemUiState.text) && Intrinsics.e(this.summary, expiringMediaAlarmItemUiState.summary) && Intrinsics.e(this.previewList, expiringMediaAlarmItemUiState.previewList);
    }

    public final boolean f() {
        com.kakao.talk.db.model.chatlog.c chatLog;
        Preview preview = (Preview) CollectionsKt.firstOrNull(this.previewList);
        return (preview == null || (chatLog = preview.getData().getChatLog()) == null || chatLog.c1() >= chatLog.b1()) ? false : true;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.alarmLogId) * 31) + Long.hashCode(this.alarmLogCreatedAt)) * 31) + this.items.hashCode()) * 31) + this.text.hashCode()) * 31) + this.summary.hashCode()) * 31) + this.previewList.hashCode();
    }

    public String toString() {
        return "ExpiringMediaAlarmItemUiState(alarmLogId=" + this.alarmLogId + ", alarmLogCreatedAt=" + this.alarmLogCreatedAt + ", items=" + this.items + ", text=" + this.text + ", summary=" + this.summary + ", previewList=" + this.previewList + ")";
    }
}
