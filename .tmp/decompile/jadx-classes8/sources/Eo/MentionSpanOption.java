package Eo;

import com.kakao.talk.chatbot.AiChatBotCommandAttachment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2730t;

/* JADX INFO: renamed from: Eo.n, reason: from toString */
/* JADX INFO: compiled from: MentionSpanOption.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, d2 = {"LEo/n;", "", "", "clickable", "Lhp/t;", "chat", "myMentionHighlight", "isMosaic", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "aiChatBotCommandAttachment", "<init>", "(ZLhp/t;ZZLcom/kakao/talk/chatbot/AiChatBotCommandAttachment;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "c", "()Z", "b", "Lhp/t;", "()Lhp/t;", "d", "e", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "()Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MentionSpanOption {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean clickable;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final C2730t chat;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean myMentionHighlight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isMosaic;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final AiChatBotCommandAttachment aiChatBotCommandAttachment;

    public MentionSpanOption(boolean z, C2730t c2730t, boolean z2, boolean z3, AiChatBotCommandAttachment aiChatBotCommandAttachment) {
        this.clickable = z;
        this.chat = c2730t;
        this.myMentionHighlight = z2;
        this.isMosaic = z3;
        this.aiChatBotCommandAttachment = aiChatBotCommandAttachment;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AiChatBotCommandAttachment getAiChatBotCommandAttachment() {
        return this.aiChatBotCommandAttachment;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final C2730t getChat() {
        return this.chat;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getClickable() {
        return this.clickable;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getMyMentionHighlight() {
        return this.myMentionHighlight;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsMosaic() {
        return this.isMosaic;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MentionSpanOption)) {
            return false;
        }
        MentionSpanOption mentionSpanOption = (MentionSpanOption) other;
        return this.clickable == mentionSpanOption.clickable && Intrinsics.e(this.chat, mentionSpanOption.chat) && this.myMentionHighlight == mentionSpanOption.myMentionHighlight && this.isMosaic == mentionSpanOption.isMosaic && Intrinsics.e(this.aiChatBotCommandAttachment, mentionSpanOption.aiChatBotCommandAttachment);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.clickable) * 31;
        C2730t c2730t = this.chat;
        int iHashCode2 = (((((iHashCode + (c2730t == null ? 0 : c2730t.hashCode())) * 31) + Boolean.hashCode(this.myMentionHighlight)) * 31) + Boolean.hashCode(this.isMosaic)) * 31;
        AiChatBotCommandAttachment aiChatBotCommandAttachment = this.aiChatBotCommandAttachment;
        return iHashCode2 + (aiChatBotCommandAttachment != null ? aiChatBotCommandAttachment.hashCode() : 0);
    }

    public String toString() {
        return "MentionSpanOption(clickable=" + this.clickable + ", chat=" + this.chat + ", myMentionHighlight=" + this.myMentionHighlight + ", isMosaic=" + this.isMosaic + ", aiChatBotCommandAttachment=" + this.aiChatBotCommandAttachment + ")";
    }

    public /* synthetic */ MentionSpanOption(boolean z, C2730t c2730t, boolean z2, boolean z3, AiChatBotCommandAttachment aiChatBotCommandAttachment, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, c2730t, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? null : aiChatBotCommandAttachment);
    }
}
