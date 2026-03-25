package Bo;

import com.kakao.talk.widget.chip.type.AnimatedEmojiSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Bo.h, reason: from toString */
/* JADX INFO: compiled from: EmojiUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\r¨\u0006\u0018"}, d2 = {"LBo/h;", "", "Lcom/kakao/talk/widget/chip/type/AnimatedEmojiSpan;", "span", "", "spanStart", "spanEnd", "<init>", "(Lcom/kakao/talk/widget/chip/type/AnimatedEmojiSpan;II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/widget/chip/type/AnimatedEmojiSpan;", "()Lcom/kakao/talk/widget/chip/type/AnimatedEmojiSpan;", "b", "I", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SpanAndPositionData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final AnimatedEmojiSpan span;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int spanStart;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int spanEnd;

    public SpanAndPositionData(AnimatedEmojiSpan animatedEmojiSpan, int i, int i2) {
        Intrinsics.j(animatedEmojiSpan, "span");
        this.span = animatedEmojiSpan;
        this.spanStart = i;
        this.spanEnd = i2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AnimatedEmojiSpan getSpan() {
        return this.span;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getSpanEnd() {
        return this.spanEnd;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getSpanStart() {
        return this.spanStart;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpanAndPositionData)) {
            return false;
        }
        SpanAndPositionData spanAndPositionData = (SpanAndPositionData) other;
        return Intrinsics.e(this.span, spanAndPositionData.span) && this.spanStart == spanAndPositionData.spanStart && this.spanEnd == spanAndPositionData.spanEnd;
    }

    public int hashCode() {
        return (((this.span.hashCode() * 31) + Integer.hashCode(this.spanStart)) * 31) + Integer.hashCode(this.spanEnd);
    }

    public String toString() {
        return "SpanAndPositionData(span=" + this.span + ", spanStart=" + this.spanStart + ", spanEnd=" + this.spanEnd + ")";
    }
}
