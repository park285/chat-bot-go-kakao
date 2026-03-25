package com.kakao.talk.bubble.plusleverage.view.content;

import an.C1582d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TextView;
import androidx.lifecycle.v;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusDate;
import com.kakao.talk.bubble.plusleverage.model.component.PlusHeader;
import com.kakao.talk.bubble.plusleverage.model.component.PlusLink;
import com.kakao.talk.bubble.plusleverage.model.component.PlusOption;
import com.kakao.talk.bubble.plusleverage.model.component.PlusQuiz;
import com.kakao.talk.bubble.plusleverage.model.component.PlusSocial;
import com.kakao.talk.bubble.plusleverage.model.component.PlusStyle;
import com.kakao.talk.bubble.plusleverage.model.component.PlusTextItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnail;
import com.kakao.talk.bubble.plusleverage.model.component.PlusThumbnailListItem;
import com.kakao.talk.bubble.plusleverage.model.content.PlusQuizContent;
import com.kakao.talk.db.model.chatlog.tchmeta.TchQuizMeta;
import com.kakao.talk.plusfriend.bubble.TchInteractiveBubbleHelper;
import in.w;
import in.y;
import iy0.s;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.z;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import ry0.InterfaceC2891b;
import ry0.M;
import ry0.O;

/* JADX INFO: compiled from: PlusQuizHeadViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 S2\u00020\u00012\u00020\u0002:\u0001TB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\rJ'\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\rJ\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\rJ!\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J'\u0010\"\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\"\u0010\u0015J\u001b\u0010$\u001a\u00020\u000b*\u00020#2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010%J#\u0010(\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0011*\u00020#2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J)\u0010.\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b0\u0010\rJ#\u00103\u001a\u0016\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020*\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020,H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b7\u0010\rJ\u0017\u00108\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b8\u0010\rJ\u001d\u0010:\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u00109\u001a\u00020#¢\u0006\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010E\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\"\u0010N\u001a\u00020,8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b7\u0010J\u001a\u0004\bK\u00106\"\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010Q¨\u0006U"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/q;", "Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "Lkn/b;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "G1", "(Landroid/view/ViewGroup;)V", "H1", "F1", "E1", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "buttonListItems", "D1", "(Landroid/view/ViewGroup;Ljava/util/List;)V", "X1", "a2", "W1", "U1", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusDate;", "date", "P1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusDate;)V", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;", "textItem", "S1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusTextItem;)V", "O1", "Lcom/kakao/talk/db/model/chatlog/tchmeta/TchQuizMeta;", "V1", "(Lcom/kakao/talk/db/model/chatlog/tchmeta/TchQuizMeta;Landroid/view/ViewGroup;)V", "", "totalSize", "I1", "(Lcom/kakao/talk/db/model/chatlog/tchmeta/TchQuizMeta;I)Ljava/util/List;", "", "totalCount", "", "isActive", "Z1", "(Landroid/view/ViewGroup;Ljava/lang/Long;Z)V", "Q1", "Lkotlin/Triple;", "", "K1", "()Lkotlin/Triple;", "z0", "()Z", "y", "p1", "info", "N1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/db/model/chatlog/tchmeta/TchQuizMeta;)V", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusQuizContent;", "v", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusQuizContent;", "quizContent", "Lin/y;", "w", "Lkotlin/Lazy;", "M1", "()Lin/y;", "thumbnailListLayout", "Lin/w;", "x", "Lin/w;", "optionItemLayout", "Z", "d", "c", "(Z)V", "isBuild", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz;", "J1", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz;", "quiz", "z", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class q extends n implements InterfaceC2891b {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final PlusQuizContent quizContent;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy thumbnailListLayout;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final w optionItemLayout;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public boolean isBuild;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int A = 8;

    /* JADX INFO: renamed from: com.kakao.talk.bubble.plusleverage.view.content.q$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PlusQuizHeadViewItem.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/q$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "count", "", "a", "(Landroid/content/Context;J)Ljava/lang/String;", "", "TEXT_MAX_LINE_NORMAL_TEXT", "I", "TEXT_MAX_LINE_FULL_TEXT", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(Context context, long count) {
            Intrinsics.j(context, "context");
            String string = context.getString(2132024279, PlusSocial.INSTANCE.a((int) count));
            Intrinsics.i(string, "getString(...)");
            return string;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: PlusQuizHeadViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.plusleverage.view.content.PlusQuizHeadViewItem$setOptionButtonClickListener$1$1", f = "PlusQuizHeadViewItem.kt", l = {408}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ int F;
        public final /* synthetic */ ViewGroup G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, ViewGroup viewGroup, Continuation<? super b> continuation) {
            super(2, continuation);
            this.F = i;
            this.G = viewGroup;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = q.this.new b(this.F, this.G, continuation);
            bVar.D = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object objD;
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                M m = (M) this.D;
                com.kakao.talk.db.model.chatlog.c chatLog = q.this.getChatLog();
                if (chatLog == null) {
                    return Unit.a;
                }
                long id = chatLog.getId();
                q.this.E0(null, C1582d.a.OptionListItem.value(this.F + 1));
                Triple tripleK1 = q.this.K1();
                if (tripleK1 == null) {
                    q qVar = q.this;
                    TchInteractiveBubbleHelper tchInteractiveBubbleHelper = TchInteractiveBubbleHelper.a;
                    Context context = qVar.getContext();
                    String string = qVar.getContext().getString(2132024275);
                    Intrinsics.i(string, "getString(...)");
                    TchInteractiveBubbleHelper.m(tchInteractiveBubbleHelper, context, (String) null, string, (Function1) null, 10, (Object) null);
                    return Unit.a;
                }
                long jLongValue = ((Number) tripleK1.c()).longValue();
                String str = (String) tripleK1.d();
                long jLongValue2 = ((Number) tripleK1.e()).longValue();
                TchInteractiveBubbleHelper.Quiz quiz = TchInteractiveBubbleHelper.Quiz.a;
                Context context2 = q.this.getContext();
                int i2 = this.F;
                boolean zQ0 = q.this.q0();
                this.D = m;
                this.C = 1;
                objD = quiz.d(context2, id, jLongValue, str, jLongValue2, i2, zQ0, this);
                if (objD == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                objD = obj;
            }
            TchQuizMeta tchQuizMeta = (TchQuizMeta) objD;
            if (tchQuizMeta == null) {
                return Unit.a;
            }
            q qVar2 = q.this;
            ViewGroup viewGroup = this.G;
            Integer selected = tchQuizMeta.getSelected();
            if (selected != null) {
                qVar2.optionItemLayout.g(selected.intValue());
            }
            qVar2.V1(tchQuizMeta, viewGroup);
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PlusQuizHeadViewItem.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.bubble.plusleverage.view.content.PlusQuizHeadViewItem$updateMetaViews$1", f = "PlusQuizHeadViewItem.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class c extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ TchQuizMeta F;
        public final /* synthetic */ ViewGroup G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(TchQuizMeta tchQuizMeta, ViewGroup viewGroup, Continuation<? super c> continuation) {
            super(2, continuation);
            this.F = tchQuizMeta;
            this.G = viewGroup;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = q.this.new c(this.F, this.G, continuation);
            cVar.D = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            q.this.optionItemLayout.o(this.F.getSelected(), this.F.getIsActive());
            if (this.F.getSelected() == null && this.F.getIsActive()) {
                q.this.Q1(this.G);
            } else {
                if (this.F.getSelected() != null) {
                    q qVar = q.this;
                    com.kakao.talk.db.model.chatlog.c chatLog = qVar.getChatLog();
                    Intrinsics.g(chatLog);
                    Integer selected = this.F.getSelected();
                    qVar.Y1(chatLog, z.d((selected != null && selected.intValue() == q.this.quizContent.getAnswer()) ? "CORRECT" : "INCORRECT"));
                }
                List<PlusOption> listF = q.this.J1().f();
                List<Integer> listI1 = q.this.I1(this.F, listF != null ? listF.size() : 1);
                if (listI1 != null) {
                    q.this.optionItemLayout.q(listI1);
                }
                q.this.optionItemLayout.k(q.this.getOnLongClickListener());
            }
            q.this.Z1(this.G, this.F.getTotalCount(), this.F.getIsActive());
            Long terminatedAt = this.F.getTerminatedAt();
            if (terminatedAt != null) {
                q.this.P1(this.G, new PlusDate(terminatedAt.longValue()));
            } else {
                q qVar2 = q.this;
                qVar2.P1(this.G, qVar2.J1().getDate());
            }
            List<PlusButtonListItem> listC = q.this.J1().c();
            List<PlusButtonListItem> listB = q.this.J1().b();
            TchQuizMeta tchQuizMeta = this.F;
            q qVar3 = q.this;
            ViewGroup viewGroup = this.G;
            if (listC != null && listB != null) {
                if (tchQuizMeta.getSelected() == null && tchQuizMeta.getIsActive()) {
                    qVar3.O1(viewGroup, listC);
                } else {
                    if (listC.size() != listB.size()) {
                        qVar3.D1(viewGroup, listB);
                    }
                    qVar3.O1(viewGroup, listB);
                }
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PlusQuizHeadViewItem.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/bubble/plusleverage/view/content/q$d", "Lin/y$b;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;", "thumbnail", "", "viewItem", "", "a", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusThumbnail;Ljava/lang/Object;)F", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements y.b {
        @Override // in.y.b
        public float a(PlusThumbnail thumbnail, Object viewItem) {
            Intrinsics.j(viewItem, "viewItem");
            return 2.0f;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, PlusLeverageAttachment plusLeverageAttachment) {
        super(context, plusLeverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(plusLeverageAttachment, "leverageAttachment");
        PlusContent content = plusLeverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.plusleverage.model.content.PlusQuizContent");
        PlusQuizContent plusQuizContent = (PlusQuizContent) content;
        this.quizContent = plusQuizContent;
        this.thumbnailListLayout = LazyKt__LazyJVMKt.b(new Function0() { // from class: jn.H
            public final Object invoke() {
                return com.kakao.talk.bubble.plusleverage.view.content.q.T1(this.C);
            }
        });
        this.optionItemLayout = new w(J1().getOptionLayout(), J1().f(), plusQuizContent.getAnswer());
    }

    private final void E1(ViewGroup layout) {
        View viewInflate = getInflater().inflate(2131558845, layout, false);
        Intrinsics.g(viewInflate);
        float f = 11;
        s50.h.k(viewInflate, Integer.valueOf((int) (Resources.getSystem().getDisplayMetrics().density * f)), Integer.valueOf((int) (f * Resources.getSystem().getDisplayMetrics().density)), (Integer) null, (Integer) null, 12, (Object) null);
        layout.addView(viewInflate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O1(ViewGroup layout, List<PlusButtonListItem> buttonListItems) {
        ViewGroup viewGroup;
        View viewFindViewById = layout.findViewById(2131362321);
        if (viewFindViewById == null || (viewGroup = (ViewGroup) layout.findViewById(2131362533)) == null) {
            return;
        }
        l1(viewGroup, buttonListItems, 0);
        viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), 0, viewFindViewById.getPaddingRight(), 0);
    }

    public static final Unit R1(q qVar, ViewGroup viewGroup, int i) {
        ry0.i.d(qVar.L1(qVar.getContext()), qVar.a(), (O) null, qVar.new b(i, viewGroup, null), 2, (Object) null);
        return Unit.a;
    }

    private final void S1(ViewGroup layout, PlusTextItem textItem) {
        String strD;
        String strA;
        TextView textView;
        String strA2;
        String strA3;
        View viewFindViewById = layout.findViewById(2131364988);
        if (viewFindViewById == null) {
            return;
        }
        if (textItem == null || (((strD = textItem.d()) == null || StringsKt__StringsKt.z0(strD)) && ((strA = textItem.a()) == null || StringsKt__StringsKt.z0(strA)))) {
            s50.h.e(viewFindViewById);
            return;
        }
        Y0(viewFindViewById, C1582d.a.TextItem.getValue());
        n.W0(this, viewFindViewById, textItem.getLink(), false, 4, null);
        TextView textView2 = (TextView) viewFindViewById.findViewById(2131364982);
        if (textView2 == null || (textView = (TextView) viewFindViewById.findViewById(2131364981)) == null) {
            return;
        }
        textView.setTextColor(D2.b.getColor(getContext(), 2131099880));
        if (textItem.e()) {
            textView2.setMaxLines(100);
            textView.setMaxLines(100);
            String strD2 = textItem.d();
            if (strD2 != null && !StringsKt__StringsKt.z0(strD2) && (strA2 = textItem.a()) != null && !StringsKt__StringsKt.z0(strA2)) {
                textView2.setMaxLines(50);
                textView.setMaxLines(50);
            }
        } else {
            textView2.setMaxLines(4);
            textView.setMaxLines(4);
            String strD3 = textItem.d();
            if (strD3 != null && !StringsKt__StringsKt.z0(strD3) && (strA3 = textItem.a()) != null && !StringsKt__StringsKt.z0(strA3)) {
                textView2.setMaxLines(2);
                textView.setMaxLines(2);
            }
        }
        PlusStyle style = textItem.getStyle();
        if (style != null) {
            textView2.setGravity(PlusStyle.b(style, 0, 1, null));
            textView.setGravity(PlusStyle.b(style, 0, 1, null));
            String titleColor = style.getTitleColor();
            if (titleColor != null) {
                if (s.J("Red", titleColor, true)) {
                    textView2.setTextColor(D2.b.getColor(getContext(), 2131102282));
                } else if (s.J("Blue", titleColor, true)) {
                    textView2.setTextColor(D2.b.getColor(getContext(), 2131099827));
                }
            }
        }
        E(textView2);
        E(textView);
        String strD4 = textItem.d();
        if (strD4 == null || StringsKt__StringsKt.z0(strD4)) {
            s50.h.e(textView2);
        } else {
            textView2.setText(textItem.d());
        }
        String strA4 = textItem.a();
        if (strA4 == null || StringsKt__StringsKt.z0(strA4)) {
            s50.h.e(textView);
        } else {
            textView.setPadding(0, textView2.getVisibility() == 8 ? 0 : (int) (6 * Resources.getSystem().getDisplayMetrics().density), 0, 0);
            textView.setText(textItem.a());
        }
        n.W0(this, textView2, textItem.getLink(), false, 4, null);
        n.W0(this, textView, textItem.getLink(), false, 4, null);
    }

    public static final y T1(q qVar) {
        Pair pair;
        if (qVar.J1().getThumbnailCount() > 1) {
            List<PlusThumbnailListItem> listJ = qVar.J1().j();
            pair = new Pair(1, listJ != null ? CollectionsKt.take(listJ, 1) : null);
        } else {
            pair = new Pair(Integer.valueOf(qVar.J1().getThumbnailCount()), qVar.J1().j());
        }
        return new y(((Number) pair.c()).intValue(), (List) pair.d());
    }

    private final void U1(ViewGroup layout) {
        P1(layout, J1().getDate());
        S1(layout, J1().getTextItem());
        O1(layout, J1().c());
    }

    public final void D1(ViewGroup layout, List<PlusButtonListItem> buttonListItems) {
        View viewFindViewById = layout.findViewById(2131362533);
        ViewGroup viewGroup = viewFindViewById instanceof ViewGroup ? (ViewGroup) viewFindViewById : null;
        if (viewGroup == null) {
            return;
        }
        w(viewGroup, buttonListItems, 0);
    }

    public final void F1(ViewGroup layout) {
        w wVar = this.optionItemLayout;
        com.kakao.talk.db.model.chatlog.c chatLog = getChatLog();
        wVar.h(chatLog != null ? Long.valueOf(chatLog.getId()) : null);
        this.optionItemLayout.d(getInflater(), layout);
    }

    public final void G1(ViewGroup layout) {
        View viewInflate = getInflater().inflate(2131559969, layout, false);
        Intrinsics.g(viewInflate);
        float f = 11;
        s50.h.k(viewInflate, Integer.valueOf((int) (Resources.getSystem().getDisplayMetrics().density * f)), Integer.valueOf((int) (Resources.getSystem().getDisplayMetrics().density * f)), Integer.valueOf((int) (f * Resources.getSystem().getDisplayMetrics().density)), (Integer) null, 8, (Object) null);
        layout.addView(viewInflate);
    }

    public final void H1(ViewGroup layout) {
        M1().a(getInflater(), layout);
        ViewGroup viewGroup = (ViewGroup) layout.findViewById(2131367122);
        if (viewGroup != null) {
            float f = 11;
            s50.h.k(viewGroup, Integer.valueOf((int) (Resources.getSystem().getDisplayMetrics().density * f)), Integer.valueOf((int) (f * Resources.getSystem().getDisplayMetrics().density)), (Integer) null, (Integer) null, 12, (Object) null);
        }
    }

    public final List<Integer> I1(TchQuizMeta tchQuizMeta, int i) {
        Map<String, Integer> mapH = tchQuizMeta.h();
        if (mapH == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(CollectionsKt.sumOfInt(mapH.values()));
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(Integer.valueOf(wx0.b.e((mapH.getOrDefault(String.valueOf(i2), 0).floatValue() / iIntValue) * 100)));
        }
        return arrayList;
    }

    public final PlusQuiz J1() {
        PlusQuiz quiz = this.quizContent.getQuiz();
        Intrinsics.g(quiz);
        return quiz;
    }

    public final Triple<Long, String, Long> K1() {
        Long lU = U();
        String serviceId = getLeverageInfo().getServiceId();
        String subDocId = getLeverageInfo().getSubDocId();
        Long lW = subDocId != null ? iy0.r.w(subDocId) : null;
        if (lU == null || serviceId == null || lW == null) {
            return null;
        }
        return new Triple<>(Long.valueOf(lU.longValue()), serviceId, Long.valueOf(lW.longValue()));
    }

    public v L1(Context context) {
        return InterfaceC2891b.a.c(this, context);
    }

    public final y M1() {
        return (y) this.thumbnailListLayout.getValue();
    }

    public final void N1(ViewGroup layout, TchQuizMeta info) {
        Intrinsics.j(layout, "layout");
        Intrinsics.j(info, "info");
        V1(info, layout);
    }

    @SuppressLint({"SimpleDateFormat"})
    public final void P1(ViewGroup layout, PlusDate date) {
        TableLayout tableLayout = (TableLayout) layout.findViewById(2131364975);
        if (tableLayout == null) {
            return;
        }
        tableLayout.removeAllViews();
        long end = date != null ? date.getEnd() : System.currentTimeMillis();
        View viewInflate = LayoutInflater.from(getContext()).inflate(2131559966, layout, false);
        TextView textView = (TextView) viewInflate.findViewById(2131364977);
        if (textView != null) {
            textView.setText(2132024277);
            E(textView);
        }
        TextView textView2 = (TextView) viewInflate.findViewById(2131364976);
        if (textView2 != null) {
            textView2.setText(textView2.getResources().getString(2132024276, new SimpleDateFormat("yyyy.MM.dd(E) HH:mm").format(new Date(end))));
            E(textView2);
        }
        tableLayout.addView(viewInflate);
        tableLayout.setOnLongClickListener(getOnLongClickListener());
    }

    public final void Q1(final ViewGroup layout) {
        this.optionItemLayout.i(new Function1() { // from class: jn.I
            public final Object invoke(Object obj) {
                return com.kakao.talk.bubble.plusleverage.view.content.q.R1(this.C, layout, ((Integer) obj).intValue());
            }
        });
        this.optionItemLayout.k(getOnLongClickListener());
    }

    public final void V1(TchQuizMeta tchQuizMeta, ViewGroup viewGroup) {
        ry0.i.d(L1(getContext()), (CoroutineContext) null, (O) null, new c(tchQuizMeta, viewGroup, null), 3, (Object) null);
    }

    public final void W1(ViewGroup layout) {
        this.optionItemLayout.p(getContext(), layout);
        if (q0()) {
            return;
        }
        w wVar = this.optionItemLayout;
        Long lU = U();
        long jLongValue = lU != null ? lU.longValue() : 0L;
        String serviceId = getLeverageInfo().getServiceId();
        if (serviceId == null) {
            serviceId = "";
        }
        String subDocId = getLeverageInfo().getSubDocId();
        if (subDocId == null) {
            subDocId = "";
        }
        String docId = getLeverageInfo().getDocId();
        wVar.m(jLongValue, serviceId, subDocId, docId == null ? "" : docId);
    }

    public final void X1(ViewGroup layout) {
        ViewGroup viewGroup = (ViewGroup) layout.findViewById(2131364995);
        TextView textView = (TextView) layout.findViewById(2131364980);
        ImageView imageView = (ImageView) layout.findViewById(2131364996);
        PlusHeader quizHeader = J1().getQuizHeader();
        if (quizHeader != null) {
            if (imageView != null) {
                imageView.setOnLongClickListener(getOnLongClickListener());
            }
            if (textView != null) {
                textView.setText(quizHeader.d());
                PlusLink link = quizHeader.getLink();
                if (link != null && link.h()) {
                    textView.setContentDescription(textView.getText());
                    P40.a.p(P40.a.a, textView, (String) null, 2, (Object) null);
                }
                E(textView);
                textView.setOnLongClickListener(getOnLongClickListener());
            }
            if (viewGroup != null) {
                viewGroup.setVisibility(quizHeader.isValid() ? 0 : 8);
                Y0(viewGroup, C1582d.a.Header.getValue());
                n.W0(this, viewGroup, quizHeader.getLink(), false, 4, null);
            }
        }
    }

    public void Y1(com.kakao.talk.db.model.chatlog.c cVar, Set<String> set) {
        InterfaceC2891b.a.d(this, cVar, set);
    }

    public final void Z1(ViewGroup layout, Long totalCount, boolean isActive) {
        TextView textView;
        TextView textView2;
        View viewFindViewById;
        ViewGroup viewGroup = (ViewGroup) layout.findViewById(2131365000);
        if (viewGroup == null || (textView = (TextView) viewGroup.findViewById(2131364997)) == null || (textView2 = (TextView) viewGroup.findViewById(2131364998)) == null) {
            return;
        }
        if (totalCount == null && isActive) {
            s50.h.e(viewGroup);
            return;
        }
        s50.h.o(viewGroup);
        if (totalCount == null) {
            s50.h.e(textView2);
        }
        if (isActive) {
            s50.h.e(textView);
        }
        ImageView imageView = (ImageView) layout.findViewById(2131364996);
        if (imageView == null) {
            return;
        }
        if (isActive) {
            imageView.setImageDrawable(D2.b.getDrawable(getContext(), 2131234685));
        } else {
            s50.h.o(textView);
            textView.setText(2132024278);
            imageView.setImageDrawable(D2.b.getDrawable(getContext(), 2131234686));
        }
        if (totalCount != null) {
            s50.h.o(textView2);
            Companion companion = INSTANCE;
            Context context = textView2.getContext();
            Intrinsics.i(context, "getContext(...)");
            textView2.setText(companion.a(context, totalCount.longValue()));
            if (isActive || (viewFindViewById = viewGroup.findViewById(2131364999)) == null) {
                return;
            }
            s50.h.o(viewFindViewById);
        }
    }

    @Override // ry0.InterfaceC2890a
    public CoroutineContext a() {
        return InterfaceC2891b.a.b(this);
    }

    public final void a2(ViewGroup layout) {
        M1().k(new d());
        M1().e(layout, this);
    }

    @Override // ry0.InterfaceC2891b
    public void b(Function0<Unit> function0) {
        InterfaceC2891b.a.a(this, function0);
    }

    @Override // ry0.InterfaceC2891b
    public void c(boolean z) {
        this.isBuild = z;
    }

    @Override // ry0.InterfaceC2891b
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getIsBuild() {
        return this.isBuild;
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void p1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        X1(layout);
        a2(layout);
        W1(layout);
        U1(layout);
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void y(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.y(layout);
        G1(layout);
        H1(layout);
        F1(layout);
        E1(layout);
        D1(layout, J1().c());
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public boolean z0() {
        return true;
    }
}
