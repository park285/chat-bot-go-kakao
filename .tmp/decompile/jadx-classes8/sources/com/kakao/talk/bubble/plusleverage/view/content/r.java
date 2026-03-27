package com.kakao.talk.bubble.plusleverage.view.content;

import Ry0.C2534m;
import S2.S;
import an.C1582d;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.v;
import cn.EnumC1821a;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import com.kakao.talk.bubble.plusleverage.model.content.PlusFeedContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusQuizContent;
import com.kakao.talk.db.model.chatlog.tchmeta.TchQuizMeta;
import com.kakao.talk.widget.SimpleAnimationListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;
import ry0.InterfaceC2891b;
import ry0.InterfaceC2892c;
import ry0.M;
import ry0.O;
import ry0.X;

/* JADX INFO: compiled from: PlusQuizViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 K2\u00020\u00012\u00020\u0002:\u0001LB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u0004\u0018\u00010\u00012\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0013\u0010\u001b\u001a\u00020\u0011*\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\u000b2\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u001aH\u0016¢\u0006\u0004\b$\u0010\u001cJ\u0017\u0010%\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u001aH\u0016¢\u0006\u0004\b%\u0010\u001cJ\u0017\u0010&\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u001aH\u0016¢\u0006\u0004\b&\u0010\u001cJ!\u0010*\u001a\u00020\u00112\u0006\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010\u0018J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J)\u00103\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b5\u0010\u0016R\u0014\u0010\n\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0018\u0010>\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010:R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001d\u0010G\u001a\u0004\u0018\u00010\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001d\u0010J\u001a\u0004\u0018\u00010\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010D\u001a\u0004\bI\u0010F¨\u0006M"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/r;", "Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "Lkn/c;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)V", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;", "content", "", "isCorrect", "M1", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;Z)Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "", "selected", "", "D1", "(Ljava/lang/Integer;)V", "animation", "K1", "(Z)V", "F1", "()V", "G1", "Landroid/view/ViewGroup;", "W1", "(Landroid/view/ViewGroup;)V", "Q1", "(Landroid/content/Context;)Z", "", "pollType", "U1", "(Ljava/lang/String;)V", "layout", "y", "H1", "p1", "Lkn/b;", "childViewItem", "container", "I1", "(Lkn/b;Landroid/view/ViewGroup;)V", "L1", "", "meta", "X1", "(Ljava/lang/Object;)V", "", "startDelay", "B1", "(ZZJ)V", "E1", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusQuizContent;", "v", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusQuizContent;", "w", "Landroid/view/ViewGroup;", "parentContainer", "x", "quizHeadContainer", "quizFeedbackContainer", "Lcom/kakao/talk/bubble/plusleverage/view/content/q;", "z", "Lcom/kakao/talk/bubble/plusleverage/view/content/q;", "quizHeadViewItem", "A", "Lkotlin/Lazy;", "N1", "()Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "quizCorrectViewItem", "B", "O1", "quizIncorrectViewItem", "C", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class r extends n implements InterfaceC2892c {
    public static final int D = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Lazy quizCorrectViewItem;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Lazy quizIncorrectViewItem;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final PlusQuizContent content;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public ViewGroup parentContainer;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public ViewGroup quizHeadContainer;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public ViewGroup quizFeedbackContainer;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final q quizHeadViewItem;

    /* JADX INFO: compiled from: PlusQuizViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.plusleverage.view.content.PlusQuizViewItem$addFeedbackLayout$1", f = "PlusQuizViewItem.kt", l = {192}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class b extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ long D;
        public final /* synthetic */ boolean E;
        public final /* synthetic */ r F;
        public final /* synthetic */ boolean G;

        /* JADX INFO: compiled from: View.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "run", "()V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension
        public static final class a implements Runnable {
            public final /* synthetic */ View C;
            public final /* synthetic */ boolean D;
            public final /* synthetic */ ViewGroup E;
            public final /* synthetic */ r F;

            public a(View view, boolean z, ViewGroup viewGroup, r rVar) {
                this.C = view;
                this.D = z;
                this.E = viewGroup;
                this.F = rVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.C;
                if (this.D) {
                    ViewGroup viewGroup = this.E;
                    ConstraintLayout.b layoutParams = viewGroup.getLayoutParams();
                    if (layoutParams == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.b bVar = layoutParams;
                    bVar.j = 2131366086;
                    bVar.l = -1;
                    viewGroup.setLayoutParams(bVar);
                    com.kakao.talk.db.model.chatlog.c chatLog = this.F.getChatLog();
                    if (chatLog != null) {
                        long id = chatLog.getId();
                        Tp.a aVar = Tp.a.a;
                        Long lValueOf = Long.valueOf(id);
                        int measuredHeight = view.getMeasuredHeight();
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                        aVar.b(new eA.M(3, lValueOf, Integer.valueOf(measuredHeight + (marginLayoutParams != null ? marginLayoutParams.topMargin : 0))));
                    }
                    this.F.W1(this.E);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, boolean z, r rVar, boolean z2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.D = j;
            this.E = z;
            this.F = rVar;
            this.G = z2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.D, this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                long j = this.D;
                this.C = 1;
                if (X.b(j, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            n nVarN1 = this.E ? this.F.N1() : this.F.O1();
            if (nVarN1 == null) {
                return Unit.a;
            }
            if (nVarN1 instanceof InterfaceC2891b) {
                InterfaceC2891b interfaceC2891b = (InterfaceC2891b) nVarN1;
                if (!interfaceC2891b.getIsBuild()) {
                    this.F.K1(this.G);
                    r rVar = this.F;
                    String pollType = nVarN1.getPollType();
                    Intrinsics.g(pollType);
                    rVar.U1(pollType);
                    ViewGroup viewGroup = this.F.quizFeedbackContainer;
                    if (viewGroup != null) {
                        r rVar2 = this.F;
                        boolean z = this.G;
                        s50.h.o(viewGroup);
                        rVar2.I1(interfaceC2891b, viewGroup);
                        ViewGroup viewGroup2 = rVar2.quizHeadContainer;
                        if (viewGroup2 != null) {
                            viewGroup2.bringToFront();
                        }
                        S.a(viewGroup, new a(viewGroup, z, viewGroup, rVar2));
                    }
                    return Unit.a;
                }
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PlusQuizViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.plusleverage.view.content.PlusQuizViewItem$fetchInteractiveData$2", f = "PlusQuizViewItem.kt", l = {145, 162}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class c extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public Object C;
        public Object D;
        public int E;
        public final /* synthetic */ long F;
        public final /* synthetic */ r G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j, r rVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.F = j;
            this.G = rVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.F, this.G, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x00c4  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00d5  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 224
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.bubble.plusleverage.view.content.r.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PlusQuizViewItem.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/content/r$d", "Lcom/kakao/talk/widget/SimpleAnimationListener;", "Landroid/view/animation/Animation;", "animation", "", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends SimpleAnimationListener {
        public d() {
        }

        public void onAnimationEnd(Animation animation) {
            Intrinsics.j(animation, "animation");
            com.kakao.talk.db.model.chatlog.c chatLog = r.this.getChatLog();
            if (chatLog != null) {
                Tp.a.a.b(new eA.M(3, Long.valueOf(chatLog.getId())));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Context context, PlusLeverageAttachment plusLeverageAttachment) {
        super(context, plusLeverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(plusLeverageAttachment, "leverageAttachment");
        PlusContent content = plusLeverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.plusleverage.model.content.PlusQuizContent");
        this.content = (PlusQuizContent) content;
        q qVar = new q(context, plusLeverageAttachment);
        qVar.b1("quiz");
        this.quizHeadViewItem = qVar;
        this.quizCorrectViewItem = LazyKt__LazyJVMKt.b(new Function0() { // from class: jn.J
            public final Object invoke() {
                return com.kakao.talk.bubble.plusleverage.view.content.r.S1(this.C);
            }
        });
        this.quizIncorrectViewItem = LazyKt__LazyJVMKt.b(new Function0() { // from class: jn.K
            public final Object invoke() {
                return com.kakao.talk.bubble.plusleverage.view.content.r.T1(this.C);
            }
        });
    }

    public static /* synthetic */ void C1(r rVar, boolean z, boolean z2, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        rVar.B1(z, z2, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit J1(InterfaceC2891b interfaceC2891b, ViewGroup viewGroup) {
        ((n) interfaceC2891b).y(viewGroup);
        return Unit.a;
    }

    public static /* synthetic */ boolean R1(r rVar, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = null;
        }
        return rVar.Q1(context);
    }

    public static final n S1(r rVar) {
        return rVar.M1(rVar.content.getCorrectItem(), true);
    }

    public static final n T1(r rVar) {
        return rVar.M1(rVar.content.getIncorrectItem(), false);
    }

    public static final void V1(com.kakao.talk.db.model.chatlog.q qVar) {
        com.kakao.talk.db.model.chatlog.d.a.k2(qVar);
    }

    public final void B1(boolean isCorrect, boolean animation, long startDelay) {
        ry0.i.d(P1(getContext()), (CoroutineContext) null, (O) null, new b(startDelay, isCorrect, this, animation, null), 3, (Object) null);
    }

    public final void D1(Integer selected) {
        if (selected != null) {
            C1(this, selected.intValue() == this.content.getAnswer(), false, 0L, 4, null);
        }
    }

    public final void E1(boolean isCorrect) {
        if (isCorrect) {
            F1();
        } else {
            G1();
        }
    }

    public final void F1() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), 2130772091);
        i50.h.a.a(10L);
        ViewGroup viewGroup = this.parentContainer;
        if (viewGroup != null) {
            viewGroup.startAnimation(animationLoadAnimation);
        }
    }

    public final void G1() {
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(AnimationUtils.loadAnimation(getContext(), 2130772090));
        animationSet.addAnimation(AnimationUtils.loadAnimation(getContext(), 2130772091));
        i50.h.a.b(250L, 30);
        ViewGroup viewGroup = this.parentContainer;
        if (viewGroup != null) {
            viewGroup.startAnimation(animationSet);
        }
    }

    public void H1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        this.parentContainer = layout;
        layout.setBackground(null);
        layout.addView(getInflater().inflate(2131558943, layout, false));
        ViewGroup viewGroup = (ViewGroup) layout.findViewById(2131366085);
        if (viewGroup == null) {
            return;
        }
        View viewInflate = getInflater().inflate(2131558942, viewGroup, false);
        Intrinsics.h(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        this.quizHeadContainer = viewGroup2;
        viewGroup2.setId(2131366086);
        viewGroup.addView(viewInflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void I1(final InterfaceC2891b childViewItem, final ViewGroup container) {
        Op.c cVarV;
        Intrinsics.j(childViewItem, "childViewItem");
        if (container != null && (childViewItem instanceof n)) {
            com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
            boolean zF = chatLog != null ? chatLog.f() : false;
            com.kakao.talk.db.model.chatlog.c chatLog2 = getChatLog();
            if (chatLog2 == null || (cVarV = chatLog2.v()) == null) {
                cVarV = Op.c.UNDEFINED;
            }
            n nVar = (n) childViewItem;
            nVar.U0(J(), getChatLog(), zF, cVarV);
            nVar.a1(getOnLongClickListener());
            childViewItem.b(new Function0() { // from class: jn.M
                public final Object invoke() {
                    return com.kakao.talk.bubble.plusleverage.view.content.r.J1(childViewItem, container);
                }
            });
            ((n) childViewItem).p1(container);
        }
    }

    public final void K1(boolean animation) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (this.quizFeedbackContainer != null || (viewGroup = this.parentContainer) == null || (viewGroup2 = (ViewGroup) viewGroup.findViewById(2131366085)) == null) {
            return;
        }
        View viewInflate = getInflater().inflate(2131558942, viewGroup2, false);
        Intrinsics.h(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        this.quizFeedbackContainer = (ViewGroup) viewInflate;
        ConstraintLayout.b layoutParams = viewInflate.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.b bVar = layoutParams;
        s50.h.k(viewInflate, (Integer) null, (Integer) null, Integer.valueOf((int) (6 * Resources.getSystem().getDisplayMetrics().density)), (Integer) null, 11, (Object) null);
        if (animation) {
            bVar.l = 2131366086;
        } else {
            bVar.j = 2131366086;
        }
        viewInflate.setLayoutParams(bVar);
        viewGroup2.addView(viewInflate);
        ViewGroup viewGroup3 = this.quizFeedbackContainer;
        if (viewGroup3 != null) {
            s50.h.e(viewGroup3);
        }
    }

    public void L1() {
        com.kakao.talk.db.model.chatlog.c chatLog;
        if (this.quizHeadContainer == null || (chatLog = getChatLog()) == null) {
            return;
        }
        long id = chatLog.getId();
        TchQuizMeta tchQuizMetaB = xT.b.b(id);
        if (tchQuizMetaB != null) {
            X1(tchQuizMetaB);
        } else if (q0()) {
            X1(new TchQuizMeta());
        } else {
            ry0.i.d(P1(getContext()), a(), (O) null, new c(id, this, null), 2, (Object) null);
        }
    }

    public final n M1(PlusFeedContent content, boolean isCorrect) {
        if (content == null) {
            return null;
        }
        n nVarB = EnumC1821a.INSTANCE.b(getContext(), C2534m.k("Feed", getLeverageInfo(), content));
        nVarB.b1(isCorrect ? "feedback_correct" : "feedback_incorrect");
        return nVarB;
    }

    public final n N1() {
        return (n) this.quizCorrectViewItem.getValue();
    }

    public final n O1() {
        return (n) this.quizIncorrectViewItem.getValue();
    }

    public v P1(Context context) {
        return InterfaceC2892c.a.b(this, context);
    }

    public final boolean Q1(Context context) {
        return context == null ? App.I.a().getResources().getConfiguration().orientation == 2 : context.getResources().getConfiguration().orientation == 2;
    }

    public final void U1(String pollType) {
        try {
            com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
            final com.kakao.talk.db.model.chatlog.q qVar = chatLog instanceof com.kakao.talk.db.model.chatlog.q ? (com.kakao.talk.db.model.chatlog.q) chatLog : null;
            if (qVar != null) {
                JSONObject jSONObjectK = qVar.v.k();
                if (jSONObjectK.has("sendQuizFeedbackLog") && jSONObjectK.getBoolean("sendQuizFeedbackLog")) {
                    return;
                }
                jSONObjectK.put("sendQuizFeedbackLog", true);
                qVar.v.B0(jSONObjectK.toString());
                C1582d.a.g(J(), qVar.getId(), I().getValue(), getLeverageInfo(), pollType, new Runnable() { // from class: jn.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.kakao.talk.bubble.plusleverage.view.content.r.V1(qVar);
                    }
                });
            }
        } catch (Exception unused) {
        }
    }

    public final void W1(ViewGroup viewGroup) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(viewGroup.getContext(), 2130772089);
        animationLoadAnimation.setDuration(R1(this, null, 1, null) ? 10L : animationLoadAnimation.getDuration());
        animationLoadAnimation.setAnimationListener(new d());
        viewGroup.startAnimation(animationLoadAnimation);
    }

    public void X1(Object meta) {
        Intrinsics.j(meta, "meta");
        TchQuizMeta tchQuizMeta = (TchQuizMeta) meta;
        q qVar = this.quizHeadViewItem;
        ViewGroup viewGroup = this.quizHeadContainer;
        Intrinsics.g(viewGroup);
        qVar.N1(viewGroup, tchQuizMeta);
        D1(tchQuizMeta.getSelected());
    }

    @Override // ry0.InterfaceC2890a
    public CoroutineContext a() {
        return InterfaceC2892c.a.a(this);
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void p1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        I1(this.quizHeadViewItem, this.quizHeadContainer);
        L1();
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void y(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        b1("quiz");
        ((LinearLayout) layout.findViewById(2131362947)).getLayoutParams().width = getContext().getResources().getConfiguration().orientation == 1 ? -1 : r50.i.a.i(getContext()) - ((int) (53 * Resources.getSystem().getDisplayMetrics().density));
        H1(layout);
    }
}
