package Ro;

import Ry0.w;
import com.kakao.talk.chat.emoji.EmojiInfo;
import com.kakao.talk.chat.mention.Mention;
import com.kakao.talk.chatbot.AiChatBotCommandAttachment;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: Ro.d, reason: from toString */
/* JADX INFO: compiled from: BotCommandLog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0015B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ<\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001e\u0010\u0018R\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u001f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b&\u0010#R\u0019\u0010+\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b\"\u0010)\u001a\u0004\b\u001d\u0010*¨\u0006,"}, d2 = {"LRo/d;", "", "", "id", "", "message", "attachment", "bookmarkAt", "<init>", "(JLjava/lang/String;Ljava/lang/String;J)V", "b", "(JLjava/lang/String;Ljava/lang/String;J)LRo/d;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "h", "()J", "Ljava/lang/String;", "j", "c", "e", "d", "f", "", "Lcom/kakao/talk/chat/emoji/EmojiInfo;", "Ljava/util/List;", "g", "()Ljava/util/List;", "emojiInfo", "Lcom/kakao/talk/chat/mention/Mention;", "i", "mentions", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "()Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "aiChatBotAttachment", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class BotCommandLog {
    public static final int i = 8;
    public static final Ry0.b j = w.b((Ry0.b) null, new Function1() { // from class: Ro.c
        public final Object invoke(Object obj) {
            return BotCommandLog.k((Ry0.e) obj);
        }
    }, 1, (Object) null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String message;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String attachment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long bookmarkAt;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<EmojiInfo> emojiInfo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final List<Mention> mentions;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final AiChatBotCommandAttachment aiChatBotAttachment;

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BotCommandLog(long r7, java.lang.String r9, java.lang.String r10, long r11) {
        /*
            r6 = this;
            r6.<init>()
            r6.id = r7
            r6.message = r9
            r6.attachment = r10
            r6.bookmarkAt = r11
            r7 = 0
            if (r10 == 0) goto L30
            kotlin.Result$Companion r8 = kotlin.Result.D     // Catch: java.lang.Throwable -> L1a
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L1a
            r8.<init>(r10)     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r8 = kotlin.Result.b(r8)     // Catch: java.lang.Throwable -> L1a
            goto L26
        L1a:
            r0 = move-exception
            r8 = r0
            kotlin.Result$Companion r9 = kotlin.Result.D
            java.lang.Object r8 = kotlin.ResultKt.a(r8)
            java.lang.Object r8 = kotlin.Result.b(r8)
        L26:
            boolean r9 = kotlin.Result.g(r8)
            if (r9 == 0) goto L2d
            r8 = r7
        L2d:
            org.json.JSONObject r8 = (org.json.JSONObject) r8
            goto L31
        L30:
            r8 = r7
        L31:
            java.lang.String r9 = ""
            if (r8 == 0) goto L4c
            java.lang.String r10 = "emojis"
            java.lang.String r10 = r8.optString(r10, r9)
            if (r10 == 0) goto L4c
            com.kakao.talk.chat.emoji.EmojiAttachment r10 = Ao.k.r(r10)
            if (r10 == 0) goto L48
            java.util.List r10 = r10.c()
            goto L49
        L48:
            r10 = r7
        L49:
            if (r10 == 0) goto L4c
            goto L5a
        L4c:
            com.kakao.talk.chat.emoji.EmojiAttachment r0 = new com.kakao.talk.chat.emoji.EmojiAttachment
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            java.util.List r10 = r0.c()
        L5a:
            r6.emojiInfo = r10
            if (r8 == 0) goto L9b
            java.lang.String r10 = "mentions"
            java.lang.String r10 = r8.optString(r10, r9)
            if (r10 == 0) goto L9b
            kotlin.Result$Companion r11 = kotlin.Result.D     // Catch: java.lang.Throwable -> L83
            Ry0.b r11 = Ro.BotCommandLog.j     // Catch: java.lang.Throwable -> L83
            r11.a()     // Catch: java.lang.Throwable -> L83
            Qy0.f r12 = new Qy0.f     // Catch: java.lang.Throwable -> L83
            com.kakao.talk.chat.mention.Mention$Companion r0 = com.kakao.talk.chat.mention.Mention.INSTANCE     // Catch: java.lang.Throwable -> L83
            kotlinx.serialization.KSerializer r0 = r0.serializer()     // Catch: java.lang.Throwable -> L83
            r12.<init>(r0)     // Catch: java.lang.Throwable -> L83
            java.lang.Object r10 = r11.c(r12, r10)     // Catch: java.lang.Throwable -> L83
            java.util.List r10 = (java.util.List) r10     // Catch: java.lang.Throwable -> L83
            java.lang.Object r10 = kotlin.Result.b(r10)     // Catch: java.lang.Throwable -> L83
            goto L8f
        L83:
            r0 = move-exception
            r10 = r0
            kotlin.Result$Companion r11 = kotlin.Result.D
            java.lang.Object r10 = kotlin.ResultKt.a(r10)
            java.lang.Object r10 = kotlin.Result.b(r10)
        L8f:
            boolean r11 = kotlin.Result.g(r10)
            if (r11 == 0) goto L96
            r10 = r7
        L96:
            java.util.List r10 = (java.util.List) r10
            if (r10 == 0) goto L9b
            goto L9f
        L9b:
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
        L9f:
            r6.mentions = r10
            if (r8 == 0) goto Lb1
            java.lang.String r10 = "bot_command"
            java.lang.String r8 = r8.optString(r10, r9)
            if (r8 == 0) goto Lb1
            com.kakao.talk.chatbot.AiChatBotCommandAttachment$Companion r7 = com.kakao.talk.chatbot.AiChatBotCommandAttachment.INSTANCE
            com.kakao.talk.chatbot.AiChatBotCommandAttachment r7 = r7.d(r8)
        Lb1:
            r6.aiChatBotAttachment = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Ro.BotCommandLog.<init>(long, java.lang.String, java.lang.String, long):void");
    }

    public static /* synthetic */ BotCommandLog c(BotCommandLog botCommandLog, long j2, String str, String str2, long j3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j2 = botCommandLog.id;
        }
        long j4 = j2;
        if ((i2 & 2) != 0) {
            str = botCommandLog.message;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            str2 = botCommandLog.attachment;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            j3 = botCommandLog.bookmarkAt;
        }
        return botCommandLog.b(j4, str3, str4, j3);
    }

    public static final Unit k(Ry0.e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.j(true);
        eVar.k(true);
        eVar.g(true);
        eVar.h(true);
        return Unit.a;
    }

    public final BotCommandLog b(long id, String message, String attachment, long bookmarkAt) {
        return new BotCommandLog(id, message, attachment, bookmarkAt);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final AiChatBotCommandAttachment getAiChatBotAttachment() {
        return this.aiChatBotAttachment;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getAttachment() {
        return this.attachment;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BotCommandLog)) {
            return false;
        }
        BotCommandLog botCommandLog = (BotCommandLog) other;
        return this.id == botCommandLog.id && Intrinsics.e(this.message, botCommandLog.message) && Intrinsics.e(this.attachment, botCommandLog.attachment) && this.bookmarkAt == botCommandLog.bookmarkAt;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getBookmarkAt() {
        return this.bookmarkAt;
    }

    public final List<EmojiInfo> g() {
        return this.emojiInfo;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.id) * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.attachment;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.bookmarkAt);
    }

    public final List<Mention> i() {
        return this.mentions;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public String toString() {
        return "BotCommandLog(id=" + this.id + ", message=" + this.message + ", attachment=" + this.attachment + ", bookmarkAt=" + this.bookmarkAt + ")";
    }

    public /* synthetic */ BotCommandLog(long j2, String str, String str2, long j3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, str, str2, (i2 & 8) != 0 ? 0L : j3);
    }
}
