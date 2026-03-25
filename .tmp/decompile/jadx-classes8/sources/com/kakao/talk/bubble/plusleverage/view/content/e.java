package com.kakao.talk.bubble.plusleverage.view.content;

import an.C1582d;
import android.content.Context;
import android.view.ViewGroup;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2730t;

/* JADX INFO: compiled from: PlusCarouselCardViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\r\b'\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\fJ\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u000e\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R$\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b\u0011\u0010\u0016¨\u0006."}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/e;", "Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "leverageInfo", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;)V", "Landroid/view/ViewGroup;", "layout", "", "t1", "(Landroid/view/ViewGroup;)V", "", "aspectRatio", "", "showFixedAmount", "isFixedRatio", "w1", "(FZZ)V", "q1", "u1", "()Z", "", "clickUrl", "clickPosition", "E0", "(Ljava/lang/String;Ljava/lang/String;)V", "value", "v", "F", "r1", "()F", "", "w", "I", "s1", "()I", "v1", "(I)V", "cardPosition", "x", "Z", "y", "z", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class e extends n {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public float aspectRatio;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public int cardPosition;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public boolean showFixedAmount;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public boolean isFixedRatio;
    public static final int A = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, PlusLeverageInfo plusLeverageInfo) {
        super(context, plusLeverageInfo);
        Intrinsics.j(context, "context");
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void E0(String clickUrl, String clickPosition) {
        C1582d c1582d = C1582d.a;
        C2730t c2730tJ = J();
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        c1582d.e(c2730tJ, chatLog != null ? chatLog.getId() : 0L, I().getValue(), getIsMineChatLog(), getLeverageInfo(), clickUrl, clickPosition, this.cardPosition, getPollType());
    }

    public final void q1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        p1(layout);
    }

    /* JADX INFO: renamed from: r1, reason: from getter */
    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    /* JADX INFO: renamed from: s1, reason: from getter */
    public final int getCardPosition() {
        return this.cardPosition;
    }

    public final void t1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        y(layout);
    }

    /* JADX INFO: renamed from: u1, reason: from getter */
    public final boolean getShowFixedAmount() {
        return this.showFixedAmount;
    }

    public final void v1(int i) {
        this.cardPosition = i;
    }

    public final void w1(float aspectRatio, boolean showFixedAmount, boolean isFixedRatio) {
        this.aspectRatio = aspectRatio;
        this.showFixedAmount = showFixedAmount;
        this.isFixedRatio = isFixedRatio;
    }
}
