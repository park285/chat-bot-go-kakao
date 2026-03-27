package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2554o;

/* JADX INFO: compiled from: UrlLogEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001\u0013Bw\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\u001b\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b\"\u0010$R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b%\u0010\u0016R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b!\u0010\u001a¨\u0006'"}, d2 = {"Lcs/I;", "", "", "chatLogId", "chatId", "", "type", "", "url", "title", "description", "imageUrl", "createdAt", "", "suspected", "userId", "scrapStatus", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Integer;)V", "a", "Ljava/lang/Long;", "b", "()Ljava/lang/Long;", "c", "Ljava/lang/Integer;", "i", "()Ljava/lang/Integer;", "d", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "e", "h", "f", "g", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "k", "l", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class I {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Long chatLogId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Long chatId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Integer type;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String url;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String title;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String description;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final String imageUrl;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Integer createdAt;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Boolean suspected;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Long userId;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Integer scrapStatus;

    /* JADX INFO: renamed from: cs.I$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: UrlLogEntity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcs/I$a;", "", "<init>", "()V", "Lgs/o;", "Lcs/I;", "a", "(Lgs/o;)Lcs/I;", "", "TABLE_NAME", "Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final I a(C2554o c2554o) {
            Intrinsics.j(c2554o, "<this>");
            long chatLogId = c2554o.getChatLogId();
            long chatRoomId = c2554o.getChatRoomId();
            int type = c2554o.getType();
            String title = c2554o.getTitle();
            String description = c2554o.getDescription();
            String url = c2554o.getUrl();
            String imageUrl = c2554o.getImageUrl();
            int createdAt = c2554o.getCreatedAt();
            boolean isSuspected = c2554o.getIsSuspected();
            int scrapStatus = c2554o.getScrapStatus();
            return new I(Long.valueOf(chatLogId), Long.valueOf(chatRoomId), Integer.valueOf(type), url, title, description, imageUrl, Integer.valueOf(createdAt), Boolean.valueOf(isSuspected), Long.valueOf(c2554o.getUserId()), Integer.valueOf(scrapStatus));
        }

        public Companion() {
        }
    }

    public I(Long l, Long l2, Integer num, String str, String str2, String str3, String str4, Integer num2, Boolean bool, Long l3, Integer num3) {
        this.chatLogId = l;
        this.chatId = l2;
        this.type = num;
        this.url = str;
        this.title = str2;
        this.description = str3;
        this.imageUrl = str4;
        this.createdAt = num2;
        this.suspected = bool;
        this.userId = l3;
        this.scrapStatus = num3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Long getChatLogId() {
        return this.chatLogId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getScrapStatus() {
        return this.scrapStatus;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Boolean getSuspected() {
        return this.suspected;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }
}
