package Pm;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkAttachment;
import com.kakao.talk.db.model.chatlog.C1899a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.AbstractC0820f;

/* JADX INFO: compiled from: HiddenViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0011R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, d2 = {"LPm/k;", "LOm/f;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "attachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "X", "(Landroid/view/ViewGroup;)V", "n", "W", "", "x", "()Z", "w", "Landroid/widget/LinearLayout;", "j", "Landroid/widget/LinearLayout;", "descriptionLayout", "k", "approvalLayout", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k extends AbstractC0820f {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public LinearLayout descriptionLayout;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public LinearLayout approvalLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, AlimtalkAttachment alimtalkAttachment) {
        super(context, alimtalkAttachment);
        Intrinsics.j(context, "context");
        Intrinsics.j(alimtalkAttachment, "attachment");
    }

    private final void X(ViewGroup layout) {
        this.descriptionLayout = (LinearLayout) layout.findViewById(2131363200);
        this.approvalLayout = (LinearLayout) layout.findViewById(2131362092);
    }

    @Override // ry0.AbstractC0820f
    public void W(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        X(layout);
        LinearLayout linearLayout = this.approvalLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.descriptionLayout;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        if (getChatLog() instanceof C1899a) {
            com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
            Intrinsics.h(chatLog, "null cannot be cast to non-null type com.kakao.talk.db.model.chatlog.AlimtalkChatLog");
            ((C1899a) chatLog).A2(true);
        }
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
