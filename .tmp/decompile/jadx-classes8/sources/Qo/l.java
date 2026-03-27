package Qo;

import Dr.a;
import Ro.m;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import es.C2212j1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.EnumC1925a;

/* JADX INFO: compiled from: ChatBotWelcomeMessageViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LQo/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Les/j1;", "binding", "<init>", "(Les/j1;)V", "LRo/m;", "welcomeMessage", "", "p0", "(LRo/m;)V", "C", "Les/j1;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l extends RecyclerView.F {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final C2212j1 binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(C2212j1 c2212j1) {
        super(c2212j1.getRoot());
        Intrinsics.j(c2212j1, "binding");
        this.binding = c2212j1;
    }

    public static final void q0(m mVar, l lVar, View view) {
        EnumC1925a.A071.action(10).h();
        Uri uri = Uri.parse(mVar.getBotInfoUrl());
        Intrinsics.i(uri, "parse(...)");
        Context context = lVar.binding.getRoot().getContext();
        Intrinsics.i(context, "getContext(...)");
        Dr.c.b(uri, context, null, false, a.b.a, 2, null);
    }

    public final void p0(final m welcomeMessage) {
        Intrinsics.j(welcomeMessage, "welcomeMessage");
        this.binding.d.setText(welcomeMessage.getBannerTitle());
        this.binding.c.setText(welcomeMessage.getBannerSubtitle());
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: Qo.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l.q0(welcomeMessage, this, view);
            }
        });
    }
}
