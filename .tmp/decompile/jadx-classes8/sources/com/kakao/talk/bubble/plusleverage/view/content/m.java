package com.kakao.talk.bubble.plusleverage.view.content;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlusHiddenViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/m;", "Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "attachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "q1", "(Landroid/view/ViewGroup;)V", "y", "p1", "Landroid/widget/LinearLayout;", "v", "Landroid/widget/LinearLayout;", "descriptionLayout", "w", "approvalLayout", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m extends n {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public LinearLayout descriptionLayout;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public LinearLayout approvalLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, PlusLeverageAttachment plusLeverageAttachment) {
        super(context, plusLeverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(plusLeverageAttachment, "attachment");
    }

    private final void q1(ViewGroup layout) {
        this.descriptionLayout = (LinearLayout) layout.findViewById(2131363200);
        this.approvalLayout = (LinearLayout) layout.findViewById(2131362092);
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void p1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        q1(layout);
        LinearLayout linearLayout = this.approvalLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.descriptionLayout;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void y(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.y(layout);
        getInflater().inflate(2131558929, layout, true);
    }
}
