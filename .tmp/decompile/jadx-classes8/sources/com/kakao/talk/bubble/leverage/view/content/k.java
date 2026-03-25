package com.kakao.talk.bubble.leverage.view.content;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HiddenViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/k;", "Lcom/kakao/talk/bubble/leverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "attachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "W0", "(Landroid/view/ViewGroup;)V", "r", "V0", "Landroid/view/View;", "s", "Landroid/view/View;", "header", "Landroid/widget/LinearLayout;", "t", "Landroid/widget/LinearLayout;", "descriptionLayout", "u", "approvalLayout", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k extends n {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public View header;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public LinearLayout descriptionLayout;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public LinearLayout approvalLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, LeverageAttachment leverageAttachment) {
        super(context, leverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageAttachment, "attachment");
    }

    private final void W0(ViewGroup layout) {
        this.header = layout.findViewById(2131363090);
        this.descriptionLayout = (LinearLayout) layout.findViewById(2131363200);
        this.approvalLayout = (LinearLayout) layout.findViewById(2131362092);
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void V0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        W0(layout);
        View view = this.header;
        if (view != null) {
            s50.h.e(view);
        }
        LinearLayout linearLayout = this.approvalLayout;
        if (linearLayout != null) {
            s50.h.e(linearLayout);
        }
        LinearLayout linearLayout2 = this.descriptionLayout;
        if (linearLayout2 != null) {
            s50.h.o(linearLayout2);
        }
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.r(layout);
        getInflater().inflate(2131558882, layout, true);
    }
}
