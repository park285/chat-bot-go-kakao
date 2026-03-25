package Pm;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkAttachment;
import com.kakao.talk.db.model.chatlog.C1899a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ry0.AbstractC0820f;

/* JADX INFO: compiled from: HiddenApprovalViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\fR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"LPm/j;", "LOm/f;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "attachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "n", "(Landroid/view/ViewGroup;)V", "W", "", "x", "()Z", "w", "Z", "Landroid/widget/LinearLayout;", "j", "Landroid/widget/LinearLayout;", "descriptionLayout", "k", "approvalLayout", "LKm/b;", "l", "Lkotlin/Lazy;", "b0", "()LKm/b;", "delegator", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j extends AbstractC0820f {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public LinearLayout descriptionLayout;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public LinearLayout approvalLayout;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy delegator;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(final Context context, AlimtalkAttachment alimtalkAttachment) {
        super(context, alimtalkAttachment);
        Intrinsics.j(context, "context");
        Intrinsics.j(alimtalkAttachment, "attachment");
        this.delegator = LazyKt__LazyJVMKt.b(new Function0() { // from class: Pm.i
            public final Object invoke() {
                return j.a0(context);
            }
        });
    }

    public static final Km.b a0(Context context) {
        return new Km.b(context);
    }

    public static final void c0(j jVar, View view) {
        Km.b.c(jVar.b0(), jVar.s().getId(), null, 2, null);
    }

    @Override // ry0.AbstractC0820f
    public void W(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        Z(layout);
        LinearLayout linearLayout = this.descriptionLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.approvalLayout;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        LinearLayout linearLayout3 = this.approvalLayout;
        if (linearLayout3 != null) {
            linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: Pm.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    j.c0(this.C, view);
                }
            });
        }
        if (getChatLog() instanceof C1899a) {
            com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
            Intrinsics.h(chatLog, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.AlimtalkChatLog");
            ((C1899a) chatLog).A2(true);
        }
    }

    public final void Z(ViewGroup layout) {
        this.descriptionLayout = (LinearLayout) layout.findViewById(2131363200);
        this.approvalLayout = (LinearLayout) layout.findViewById(2131362092);
    }

    public final Km.b b0() {
        return (Km.b) this.delegator.getValue();
    }

    @Override // ry0.AbstractC0820f
    public void n(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        getInflater().inflate(2131558849, layout, true);
    }

    @Override // ry0.AbstractC0820f
    public boolean w() {
        return false;
    }

    @Override // ry0.AbstractC0820f
    public boolean x() {
        return true;
    }
}
