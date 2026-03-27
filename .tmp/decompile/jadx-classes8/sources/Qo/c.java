package Qo;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.kakao.talk.core.ui.widget.TdRoundButton;
import es.C2159g1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ry0.EnumC1925a;
import ry0.InterfaceC0881b;

/* JADX INFO: compiled from: ChatBotRecommendedViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"LQo/c;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Les/g1;", "binding", "LPo/b;", "clickHandler", "<init>", "(Les/g1;LPo/b;)V", "LRo/i;", "model", "", "q0", "(LRo/i;)V", "LRo/l;", "chatBot", "v0", "(LRo/l;)V", "C", "Les/g1;", "D", "LPo/b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c extends RecyclerView.F {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final C2159g1 binding;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final InterfaceC0881b clickHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(C2159g1 c2159g1, InterfaceC0881b interfaceC0881b) {
        super(c2159g1.getRoot());
        Intrinsics.j(c2159g1, "binding");
        Intrinsics.j(interfaceC0881b, "clickHandler");
        this.binding = c2159g1;
        this.clickHandler = interfaceC0881b;
    }

    public static final Unit u0(Ro.i iVar, c cVar, View view) {
        Intrinsics.j(view, "it");
        EnumC1925a.A071.action(1).e("pfid", String.valueOf(iVar.getChatBot().getProfileId())).h();
        cVar.clickHandler.a(iVar.getChatBot().getProfileId());
        return Unit.a;
    }

    public static final Unit w0(c cVar, Ro.l lVar, View view) {
        Intrinsics.j(view, "it");
        cVar.clickHandler.c(lVar, true);
        return Unit.a;
    }

    public final void q0(final Ro.i model) {
        Intrinsics.j(model, "model");
        ConstraintLayout root = this.binding.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        s50.h.m(root, 0L, new Function1() { // from class: Qo.a
            public final Object invoke(Object obj) {
                return c.u0(model, this, (View) obj);
            }
        }, 1, (Object) null);
        P40.a aVar = P40.a.a;
        ConstraintLayout root2 = this.binding.getRoot();
        Intrinsics.i(root2, "getRoot(...)");
        P40.a.p(aVar, root2, (String) null, 2, (Object) null);
        this.binding.getRoot().setContentDescription(model.getChatBot().getName() + ", " + model.getChatBot().getComment());
        this.binding.c.setText(model.getChatBot().getName());
        this.binding.b.setText(model.getChatBot().getComment());
        this.binding.d.load(model.getChatBot().getProfileImageUrl());
        v0(model.getChatBot());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void v0(final Ro.l chatBot) {
        Context context = this.binding.e.getContext();
        String string = chatBot.getAlreadyAdded() ? context.getString(2132017756) : context.getString(2132017766);
        Intrinsics.g(string);
        this.binding.e.setText(string);
        this.binding.e.setContentDescription(chatBot.getName() + " " + string);
        if (chatBot.getAlreadyAdded()) {
            this.binding.e.setEnabled(false);
            MaterialButton materialButton = this.binding.e;
            Intrinsics.g(context);
            materialButton.setTextColor(W40.d.e(context, 2131100109));
            return;
        }
        TdRoundButton tdRoundButton = this.binding.e;
        Intrinsics.g(context);
        tdRoundButton.setBackgroundColor(W40.d.e(context, 2131100157));
        MaterialButton materialButton2 = this.binding.e;
        Intrinsics.i(materialButton2, "chatBotActionButton");
        s50.h.m(materialButton2, 0L, new Function1() { // from class: Qo.b
            public final Object invoke(Object obj) {
                return c.w0(this.C, chatBot, (View) obj);
            }
        }, 1, (Object) null);
    }
}
