package cs;

import Op.c;
import com.kakao.talk.util.DataBaseResourceCrypto;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cs.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatLogEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b%\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001\u0017B\u00ad\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b\u001b\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b$\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b'\u0010\u001aR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b\u0017\u0010*R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u0018\u001a\u0004\b#\u0010\u001aR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u0018\u001a\u0004\b%\u0010\u001aR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\u0018\u001a\u0004\b\"\u0010\u001aR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b+\u0010\u001aR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b,\u0010!R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b-\u0010*R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b.\u0010*¨\u00060"}, d2 = {"Lcs/c;", "", "", "id", "chatLogId", "", "type", "chatId", "threadId", "scope", "userId", "", "message", "attachment", "createdAt", "deletedAt", "clientMessageId", "prevId", "referer", "supplement", "v", "<init>", "(Ljava/lang/Long;JLjava/lang/Integer;JLjava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/Long;", "g", "()Ljava/lang/Long;", "b", "J", "c", "()J", "Ljava/lang/Integer;", "n", "()Ljava/lang/Integer;", "d", "e", "m", "f", "k", "o", "h", "Ljava/lang/String;", "()Ljava/lang/String;", "i", "j", "l", "p", "q", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1916c {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long chatLogId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Integer type;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long chatId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Long threadId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Integer scope;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Long userId;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String message;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final String attachment;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Long createdAt;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Long deletedAt;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Long clientMessageId;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Long prevId;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Integer referer;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final String supplement;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final String v;

    /* JADX INFO: renamed from: cs.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ChatLogEntity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0014R\u0014\u0010\u001a\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0014R\u0014\u0010\u001c\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u0014R\u0014\u0010\u001d\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u0014R\u0014\u0010\u001e\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u0014R\u0014\u0010\u001f\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u0014R\u0014\u0010 \u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u0014R\u0014\u0010!\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u0014R\u0014\u0010\"\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u0014R\u0014\u0010#\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u0014R\u0014\u0010$\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u0014R\u0014\u0010%\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u0014R\u0014\u0010&\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u0014R\u0014\u0010'\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u0014R\u0014\u0010(\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u0014¨\u0006)"}, d2 = {"Lcs/c$a;", "", "<init>", "()V", "", "value", "c", "(Ljava/lang/Long;)J", "", "d", "(Ljava/lang/Long;)I", "b", "(Ljava/lang/Integer;)I", "Lcom/kakao/talk/db/model/chatlog/c;", "chatLog", "Lcs/c;", "a", "(Lcom/kakao/talk/db/model/chatlog/c;)Lcs/c;", "", "TABLE_NAME", "Ljava/lang/String;", "IDX_1", "IDX_2", "IDX_4", "IDX_6", "IDX_7", "COL_ID", "COL_TYPE", "COL_CHAT_ID", "COL_THREAD_ID", "COL_SCOPE", "COL_USER_ID", "COL_MESSAGE", "COL_ATTACHMENT", "COL_CREATED_AT", "COL_DELETED_AT", "COL_CLIENT_MESSAGE_ID", "COL_PREV_ID", "COL_REFERER", "COL_SUPPLEMENT", "COL_VFIELD", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1916c a(com.kakao.talk.db.model.chatlog.c chatLog) {
            String strP;
            Intrinsics.j(chatLog, "chatLog");
            String strP2 = chatLog.p();
            String attachment = chatLog.getAttachment();
            String supplement = chatLog.getSupplement();
            try {
                DataBaseResourceCrypto dataBaseResourceCryptoA = DataBaseResourceCrypto.a.a(chatLog.getUserId());
                strP = dataBaseResourceCryptoA.c(strP2);
                if (attachment != null) {
                    attachment = dataBaseResourceCryptoA.c(attachment);
                }
                if (supplement != null) {
                    supplement = dataBaseResourceCryptoA.c(supplement);
                }
                chatLog.v.b0(dataBaseResourceCryptoA.d());
            } catch (Exception unused) {
                chatLog.v();
                c.Companion companion = Op.c.INSTANCE;
                strP = chatLog.p();
                attachment = chatLog.getAttachment();
                supplement = chatLog.getSupplement();
                chatLog.v.b0(0);
            }
            return new C1916c(null, chatLog.getId(), Integer.valueOf(chatLog.getType()), chatLog.getChatRoomId(), chatLog.s1(), Integer.valueOf(chatLog.getScope()), Long.valueOf(chatLog.getUserId()), strP, attachment, Long.valueOf(chatLog.getCreatedAt()), Long.valueOf(chatLog.getDeletedAt()), Long.valueOf(chatLog.getClientMessageId()), Long.valueOf(chatLog.getPrevId()), Integer.valueOf(chatLog.getReferer()), supplement, chatLog.v.toString());
        }

        public final int b(Integer value) {
            if (value != null) {
                return value.intValue();
            }
            return 0;
        }

        public final long c(Long value) {
            if (value != null) {
                return value.longValue();
            }
            return 0L;
        }

        public final int d(Long value) {
            if (value != null) {
                return (int) value.longValue();
            }
            return 0;
        }

        public Companion() {
        }
    }

    public C1916c(Long l, long j, Integer num, long j2, Long l2, Integer num2, Long l3, String str, String str2, Long l4, Long l5, Long l6, Long l7, Integer num3, String str3, String str4) {
        this.id = l;
        this.chatLogId = j;
        this.type = num;
        this.chatId = j2;
        this.threadId = l2;
        this.scope = num2;
        this.userId = l3;
        this.message = str;
        this.attachment = str2;
        this.createdAt = l4;
        this.deletedAt = l5;
        this.clientMessageId = l6;
        this.prevId = l7;
        this.referer = num3;
        this.supplement = str3;
        this.v = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAttachment() {
        return this.attachment;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getChatLogId() {
        return this.chatLogId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Long getClientMessageId() {
        return this.clientMessageId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Long getDeletedAt() {
        return this.deletedAt;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Long getPrevId() {
        return this.prevId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Integer getReferer() {
        return this.referer;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Integer getScope() {
        return this.scope;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getSupplement() {
        return this.supplement;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Long getThreadId() {
        return this.threadId;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Long getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getV() {
        return this.v;
    }
}
