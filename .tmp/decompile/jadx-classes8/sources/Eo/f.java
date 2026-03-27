package Eo;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import com.kakao.talk.widget.chip.type.UserChip;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatMessageEditMemberChip.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LEo/f;", "Landroid/text/style/CharacterStyle;", "Lcom/kakao/talk/widget/chip/type/UserChip;", "", "userId", "", "hasDummyBackground", "<init>", "(JZ)V", "Landroid/text/TextPaint;", "tp", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "C", "J", "getUserId", "()J", "D", "Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f extends CharacterStyle implements UserChip {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final long userId;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final boolean hasDummyBackground;

    public f(long j, boolean z) {
        this.userId = j;
        this.hasDummyBackground = z;
    }

    public long getUserId() {
        return this.userId;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint tp2) {
        Intrinsics.j(tp2, "tp");
        tp2.setColor(tp2.linkColor);
        if (this.hasDummyBackground) {
            tp2.bgColor = 16777215;
        }
    }
}
