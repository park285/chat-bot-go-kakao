package Eo;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import com.kakao.talk.db.model.Friend;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: Eo.h, reason: from toString */
/* JADX INFO: compiled from: MentionItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\t¨\u0006\u001a"}, d2 = {"LEo/h;", "LEo/j;", "Lcom/kakao/talk/db/model/Friend;", "member", "", "keyword", "<init>", "(Lcom/kakao/talk/db/model/Friend;Ljava/lang/CharSequence;)V", "a", "()Ljava/lang/CharSequence;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/talk/db/model/Friend;", "c", "()Lcom/kakao/talk/db/model/Friend;", "b", "Ljava/lang/CharSequence;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class MemberMentionItem implements j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Friend member;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final CharSequence keyword;

    public MemberMentionItem(Friend friend, CharSequence charSequence) {
        Intrinsics.j(friend, "member");
        this.member = friend;
        this.keyword = charSequence;
    }

    @Override // Eo.j
    public CharSequence a() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) ("@" + this.member.b()));
        spannableStringBuilder.setSpan(new f(this.member.getId(), true), length, spannableStringBuilder.length(), 33);
        return new SpannedString(spannableStringBuilder);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CharSequence getKeyword() {
        return this.keyword;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Friend getMember() {
        return this.member;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MemberMentionItem)) {
            return false;
        }
        MemberMentionItem memberMentionItem = (MemberMentionItem) other;
        return Intrinsics.e(this.member, memberMentionItem.member) && Intrinsics.e(this.keyword, memberMentionItem.keyword);
    }

    public int hashCode() {
        int iHashCode = this.member.hashCode() * 31;
        CharSequence charSequence = this.keyword;
        return iHashCode + (charSequence == null ? 0 : charSequence.hashCode());
    }

    public String toString() {
        return "MemberMentionItem(member=" + this.member + ", keyword=" + ((Object) this.keyword) + ")";
    }
}
