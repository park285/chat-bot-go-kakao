package ry0;

import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.db.model.chatlog.m;
import iq.EnumC2825b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: renamed from: hs.e, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ChatLogContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0001\u0018BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b \u0010$\u001a\u0004\b%\u0010\u0013R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010$\u001a\u0004\b'\u0010\u0013R\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010$\u001a\u0004\b\u001f\u0010\u0013R\u0011\u0010)\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010#R\u0011\u0010*\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b&\u0010\u0013¨\u0006,"}, d2 = {"Lhs/e;", "", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "", "contentUrl", "thumbnailUrl", "token", "", "size", "", "width", "height", "position", "<init>", "(Lcom/kakao/talk/db/model/chatlog/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JIII)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/db/model/chatlog/c;", "()Lcom/kakao/talk/db/model/chatlog/c;", "b", "Ljava/lang/String;", "c", "getThumbnailUrl", "d", "f", "e", "J", "()J", "I", "getWidth", "g", "getHeight", "h", "chatRoomId", "type", "i", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatLogContent {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int j = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final c chatLog;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String contentUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String thumbnailUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String token;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final long size;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final int width;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final int height;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final int position;

    /* JADX INFO: renamed from: hs.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatLogContent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lhs/e$a;", "", "<init>", "()V", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lhs/e;", "b", "(Lcom/kakao/talk/db/model/chatlog/c;)Lhs/e;", "Lcom/kakao/talk/db/model/chatlog/m;", "", "position", "a", "(Lcom/kakao/talk/db/model/chatlog/m;I)Lhs/e;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ChatLogContent a(m chatLog, int position) {
            Intrinsics.j(chatLog, "chatLog");
            return new ChatLogContent(chatLog, chatLog.E2(position), chatLog.K2(position), chatLog.L2(position), chatLog.A2(position), chatLog.M2(position), chatLog.D2(position), position);
        }

        public final ChatLogContent b(c chatLog) {
            Intrinsics.j(chatLog, "chatLog");
            String strH = chatLog.h();
            String str = strH == null ? "" : strH;
            String strV1 = chatLog.v1();
            String str2 = strV1 == null ? "" : strV1;
            String strJ = chatLog.j();
            long jT0 = chatLog.T0();
            JSONObject jSONObject = chatLog.get_attachmentJson();
            int iOptInt = jSONObject != null ? jSONObject.optInt("width") : 0;
            JSONObject jSONObject2 = chatLog.get_attachmentJson();
            return new ChatLogContent(chatLog, str, str2, strJ, jT0, iOptInt, jSONObject2 != null ? jSONObject2.optInt("height") : 0, 0, EnumC2825b.GCM_TAG_BITS_LENGTH, null);
        }

        public Companion() {
        }
    }

    public ChatLogContent(c cVar, String str, String str2, String str3, long j2, int i, int i2, int i3) {
        Intrinsics.j(cVar, "chatLog");
        Intrinsics.j(str, "contentUrl");
        Intrinsics.j(str2, "thumbnailUrl");
        Intrinsics.j(str3, "token");
        this.chatLog = cVar;
        this.contentUrl = str;
        this.thumbnailUrl = str2;
        this.token = str3;
        this.size = j2;
        this.width = i;
        this.height = i2;
        this.position = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final c getChatLog() {
        return this.chatLog;
    }

    public final long b() {
        return this.chatLog.getChatRoomId();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getContentUrl() {
        return this.contentUrl;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatLogContent)) {
            return false;
        }
        ChatLogContent chatLogContent = (ChatLogContent) other;
        return Intrinsics.e(this.chatLog, chatLogContent.chatLog) && Intrinsics.e(this.contentUrl, chatLogContent.contentUrl) && Intrinsics.e(this.thumbnailUrl, chatLogContent.thumbnailUrl) && Intrinsics.e(this.token, chatLogContent.token) && this.size == chatLogContent.size && this.width == chatLogContent.width && this.height == chatLogContent.height && this.position == chatLogContent.position;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    public final int g() {
        return this.chatLog.getType();
    }

    public int hashCode() {
        return (((((((((((((this.chatLog.hashCode() * 31) + this.contentUrl.hashCode()) * 31) + this.thumbnailUrl.hashCode()) * 31) + this.token.hashCode()) * 31) + Long.hashCode(this.size)) * 31) + Integer.hashCode(this.width)) * 31) + Integer.hashCode(this.height)) * 31) + Integer.hashCode(this.position);
    }

    public String toString() {
        return "ChatLogContent(chatLog=" + this.chatLog + ", contentUrl=" + this.contentUrl + ", thumbnailUrl=" + this.thumbnailUrl + ", token=" + this.token + ", size=" + this.size + ", width=" + this.width + ", height=" + this.height + ", position=" + this.position + ")";
    }

    public /* synthetic */ ChatLogContent(c cVar, String str, String str2, String str3, long j2, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(cVar, str, str2, str3, j2, i, i2, (i4 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? 0 : i3);
    }
}
