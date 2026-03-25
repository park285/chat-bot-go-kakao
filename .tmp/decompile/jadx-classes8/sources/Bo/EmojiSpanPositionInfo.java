package Bo;

import kotlin.Metadata;

/* JADX INFO: renamed from: Bo.f, reason: from toString */
/* JADX INFO: compiled from: EmojiUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, d2 = {"LBo/f;", "", "", "spanStartIndex", "spanLength", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EmojiSpanPositionInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int spanStartIndex;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int spanLength;

    public EmojiSpanPositionInfo(int i, int i2) {
        this.spanStartIndex = i;
        this.spanLength = i2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getSpanLength() {
        return this.spanLength;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getSpanStartIndex() {
        return this.spanStartIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmojiSpanPositionInfo)) {
            return false;
        }
        EmojiSpanPositionInfo emojiSpanPositionInfo = (EmojiSpanPositionInfo) other;
        return this.spanStartIndex == emojiSpanPositionInfo.spanStartIndex && this.spanLength == emojiSpanPositionInfo.spanLength;
    }

    public int hashCode() {
        return (Integer.hashCode(this.spanStartIndex) * 31) + Integer.hashCode(this.spanLength);
    }

    public String toString() {
        return "EmojiSpanPositionInfo(spanStartIndex=" + this.spanStartIndex + ", spanLength=" + this.spanLength + ")";
    }
}
