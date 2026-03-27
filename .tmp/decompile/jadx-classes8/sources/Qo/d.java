package Qo;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import es.C2177h1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChatBotSectionViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LQo/d;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Les/h1;", "binding", "<init>", "(Les/h1;)V", "LRo/j;", "chatBotSection", "", "n0", "(LRo/j;)V", "C", "Les/h1;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class d extends RecyclerView.F {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final C2177h1 binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(C2177h1 c2177h1) {
        super(c2177h1.getRoot());
        Intrinsics.j(c2177h1, "binding");
        this.binding = c2177h1;
    }

    public final void n0(Ro.j chatBotSection) {
        Intrinsics.j(chatBotSection, "chatBotSection");
        this.binding.c.setText(chatBotSection.getSectionTitle());
        View view = this.binding.b;
        Intrinsics.i(view, "divider");
        view.setVisibility(chatBotSection.getUseDivider() ? 0 : 8);
    }
}
