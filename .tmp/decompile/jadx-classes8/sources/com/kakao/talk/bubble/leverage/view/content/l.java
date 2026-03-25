package com.kakao.talk.bubble.leverage.view.content;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LeverageAlimTalkHiddenApprovalViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/l;", "Lcom/kakao/talk/bubble/leverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "attachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "Y0", "(Landroid/view/ViewGroup;)V", "r", "V0", "Landroid/widget/LinearLayout;", "s", "Landroid/widget/LinearLayout;", "descriptionLayout", "t", "approvalLayout", "LKm/b;", "u", "Lkotlin/Lazy;", "a1", "()LKm/b;", "delegator", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l extends n {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public LinearLayout descriptionLayout;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public LinearLayout approvalLayout;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Lazy delegator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(final Context context, LeverageAttachment leverageAttachment) {
        super(context, leverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageAttachment, "attachment");
        this.delegator = LazyKt__LazyJVMKt.b(new Function0() { // from class: Ym.e
            public final Object invoke() {
                return com.kakao.talk.bubble.leverage.view.content.l.Z0(context);
            }
        });
    }

    private final void Y0(ViewGroup layout) {
        this.descriptionLayout = (LinearLayout) layout.findViewById(2131363200);
        this.approvalLayout = (LinearLayout) layout.findViewById(2131362092);
    }

    public static final Km.b Z0(Context context) {
        return new Km.b(context);
    }

    public static final void b1(l lVar, View view) {
        Km.b.c(lVar.a1(), lVar.C().getId(), null, 2, null);
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void V0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        Y0(layout);
        LinearLayout linearLayout = this.descriptionLayout;
        if (linearLayout != null) {
            s50.h.e(linearLayout);
        }
        LinearLayout linearLayout2 = this.approvalLayout;
        if (linearLayout2 != null) {
            s50.h.o(linearLayout2);
        }
        LinearLayout linearLayout3 = this.approvalLayout;
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: Ym.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.kakao.talk.bubble.leverage.view.content.l.b1(this.C, view);
                }
            });
        }
    }

    public final Km.b a1() {
        return (Km.b) this.delegator.getValue();
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.r(layout);
        getInflater().inflate(2131558882, layout, true);
    }
}
