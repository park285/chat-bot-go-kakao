package Ao;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ao.a, reason: from toString */
/* JADX INFO: compiled from: ChatMessages.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"LAo/a;", "", "", "message", "LAo/l;", "mention", "<init>", "(Ljava/lang/CharSequence;LAo/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/CharSequence;", "b", "()Ljava/lang/CharSequence;", "LAo/l;", "()LAo/l;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatMessageChunk {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final CharSequence message;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final MentionAt mention;

    public ChatMessageChunk(CharSequence charSequence, MentionAt mentionAt) {
        Intrinsics.j(charSequence, "message");
        this.message = charSequence;
        this.mention = mentionAt;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final MentionAt getMention() {
        return this.mention;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CharSequence getMessage() {
        return this.message;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatMessageChunk)) {
            return false;
        }
        ChatMessageChunk chatMessageChunk = (ChatMessageChunk) other;
        return Intrinsics.e(this.message, chatMessageChunk.message) && Intrinsics.e(this.mention, chatMessageChunk.mention);
    }

    public int hashCode() {
        int iHashCode = this.message.hashCode() * 31;
        MentionAt mentionAt = this.mention;
        return iHashCode + (mentionAt == null ? 0 : mentionAt.hashCode());
    }

    public String toString() {
        CharSequence charSequence = this.message;
        return "ChatMessageChunk(message=" + ((Object) charSequence) + ", mention=" + this.mention + ")";
    }

    public /* synthetic */ ChatMessageChunk(CharSequence charSequence, MentionAt mentionAt, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, (i & 2) != 0 ? null : mentionAt);
    }
}
