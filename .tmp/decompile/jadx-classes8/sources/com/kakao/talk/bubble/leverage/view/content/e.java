package com.kakao.talk.bubble.leverage.view.content;

import an.C1580b;
import android.content.Context;
import android.view.ViewGroup;
import com.kakao.talk.bubble.leverage.model.LeverageInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2730t;

/* JADX INFO: compiled from: CarouselCardViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\f\b'\u0018\u0000 *2\u00020\u0001:\u0001+B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\fJ\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\"\u0010'\u001a\u00020 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/e;", "Lcom/kakao/talk/bubble/leverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "leverageInfo", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;)V", "Landroid/view/ViewGroup;", "layout", "", "Z0", "(Landroid/view/ViewGroup;)V", "", "aspectRatio", "", "showFixedAmount", "c1", "(FZ)V", "W0", "a1", "()Z", "", "clickUrl", "clickPosition", "p0", "(Ljava/lang/String;Ljava/lang/String;)V", "value", "s", "F", "X0", "()F", "", "t", "I", "Y0", "()I", "b1", "(I)V", "cardPosition", "u", "Z", "v", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class e extends n {
    public static final int w = 8;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public float aspectRatio;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public int cardPosition;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public boolean showFixedAmount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, LeverageInfo leverageInfo) {
        super(context, leverageInfo);
        Intrinsics.j(context, "context");
    }

    public final void W0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        V0(layout);
    }

    /* JADX INFO: renamed from: X0, reason: from getter */
    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    /* JADX INFO: renamed from: Y0, reason: from getter */
    public final int getCardPosition() {
        return this.cardPosition;
    }

    public final void Z0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        r(layout);
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public final boolean getShowFixedAmount() {
        return this.showFixedAmount;
    }

    public final void b1(int i) {
        this.cardPosition = i;
    }

    public final void c1(float aspectRatio, boolean showFixedAmount) {
        this.aspectRatio = aspectRatio;
        this.showFixedAmount = showFixedAmount;
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void p0(String clickUrl, String clickPosition) {
        C1580b c1580b = C1580b.a;
        C2730t c2730tC = C();
        com.kakao.talk.db.model.chatlog.c cVarA = getChatLog();
        c1580b.e(c2730tC, cVarA != null ? cVarA.getId() : 0L, B().getValue(), getIsMineChatLog(), getLeverageInfo(), clickUrl, clickPosition, this.cardPosition);
    }
}
