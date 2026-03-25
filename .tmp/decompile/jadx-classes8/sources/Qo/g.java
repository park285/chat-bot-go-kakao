package Qo;

import Dr.a;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import es.C2195i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C0710j;
import sP.v;

/* JADX INFO: compiled from: ChatBotServiceInfoViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LQo/g;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Les/i1;", "binding", "<init>", "(Les/i1;)V", "LRo/k;", "serviceInfo", "", "q0", "(LRo/k;)V", "C", "Les/i1;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class g extends RecyclerView.F {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final C2195i1 binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(C2195i1 c2195i1) {
        super(c2195i1.getRoot());
        Intrinsics.j(c2195i1, "binding");
        this.binding = c2195i1;
    }

    public static final Unit u0(Ro.k kVar, View view) {
        Intrinsics.j(view, "it");
        kVar.a().invoke();
        return Unit.a;
    }

    public static final Unit v0(g gVar, View view) {
        Intrinsics.j(view, "it");
        Uri uri = Uri.parse(v.a.y(C0710j.H1, new Object[]{"/chatbot/proposition"}));
        Context context = gVar.binding.getRoot().getContext();
        Intrinsics.i(context, "getContext(...)");
        Dr.c.b(uri, context, null, true, a.b.a, 2, null);
        return Unit.a;
    }

    public final void q0(final Ro.k serviceInfo) {
        Intrinsics.j(serviceInfo, "serviceInfo");
        this.binding.d.setText(serviceInfo.getServiceInfoText());
        MaterialButton materialButton = this.binding.d;
        Intrinsics.i(materialButton, "serviceInformation");
        s50.h.m(materialButton, 0L, new Function1() { // from class: Qo.e
            public final Object invoke(Object obj) {
                return g.u0(serviceInfo, (View) obj);
            }
        }, 1, (Object) null);
        this.binding.c.setText(serviceInfo.getPartnershipInquiryText());
        MaterialButton materialButton2 = this.binding.c;
        Intrinsics.i(materialButton2, "partnershipInquiry");
        s50.h.m(materialButton2, 0L, new Function1() { // from class: Qo.f
            public final Object invoke(Object obj) {
                return g.v0(this.C, (View) obj);
            }
        }, 1, (Object) null);
    }
}
