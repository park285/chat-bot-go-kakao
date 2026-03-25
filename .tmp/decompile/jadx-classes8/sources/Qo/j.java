package Qo;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import es.C2141f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ry0.EnumC1925a;
import ry0.InterfaceC0881b;

/* JADX INFO: compiled from: ChatBotViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"LQo/j;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Les/f1;", "binding", "LPo/b;", "clickHandler", "<init>", "(Les/f1;LPo/b;)V", "LRo/l;", "chatBot", "", "q0", "(LRo/l;)V", "C", "Les/f1;", "D", "LPo/b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class j extends RecyclerView.F {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final C2141f1 binding;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final InterfaceC0881b clickHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(C2141f1 c2141f1, InterfaceC0881b interfaceC0881b) {
        super(c2141f1.getRoot());
        Intrinsics.j(c2141f1, "binding");
        Intrinsics.j(interfaceC0881b, "clickHandler");
        this.binding = c2141f1;
        this.clickHandler = interfaceC0881b;
    }

    public static final void u0(Ro.l lVar, j jVar, View view) {
        if (s50.b.d(0L, Integer.valueOf(lVar.hashCode()), 1, (Object) null)) {
            if (lVar.getAlreadyAdded()) {
                jVar.clickHandler.b(lVar);
            } else {
                jVar.clickHandler.c(lVar, false);
            }
        }
    }

    public static final Unit v0(Ro.l lVar, j jVar, View view) {
        Intrinsics.j(view, "it");
        EnumC1925a.A071.action(1).e("pfid", String.valueOf(lVar.getProfileId())).h();
        jVar.clickHandler.a(lVar.getProfileId());
        return Unit.a;
    }

    public final void q0(final Ro.l chatBot) {
        Intrinsics.j(chatBot, "chatBot");
        this.binding.e.setOnClickListener(new View.OnClickListener() { // from class: Qo.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.u0(chatBot, this, view);
            }
        });
        ConstraintLayout root = this.binding.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        s50.h.m(root, 0L, new Function1() { // from class: Qo.i
            public final Object invoke(Object obj) {
                return j.v0(chatBot, this, (View) obj);
            }
        }, 1, (Object) null);
        P40.a aVar = P40.a.a;
        ConstraintLayout root2 = this.binding.getRoot();
        Intrinsics.i(root2, "getRoot(...)");
        P40.a.p(aVar, root2, (String) null, 2, (Object) null);
        this.binding.getRoot().setContentDescription(chatBot.getName() + ", " + chatBot.getComment());
        this.binding.c.setText(chatBot.getName());
        this.binding.b.setText(chatBot.getComment());
        this.binding.d.load(chatBot.getProfileImageUrl());
        String string = chatBot.getAlreadyAdded() ? this.binding.e.getContext().getString(2132017770) : this.binding.e.getContext().getString(2132017766);
        Intrinsics.g(string);
        this.binding.e.setText(string);
        this.binding.e.setContentDescription(chatBot.getName() + " " + string);
    }
}
