package ry0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.ColorMode;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.AbstractC3096b;
import ry0.AbstractC3242f;
import ry0.N;
import ry0.O;
import ry0.X;
import ry0.d0;
import ry0.i;

/* JADX INFO: renamed from: sr.E, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdDialogListAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00020\u00012\u00020\u0004B1\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001c\u001a\u00020\u001b2\u000e\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00022\u0006\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u0011H\u0007¢\u0006\u0004\b \u0010!R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u00107\u001a\u0002028\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\"\u0010<\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010\u0016\"\u0004\b;\u0010!R0\u0010C\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001b\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006H"}, d2 = {"Lsr/E;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lsr/f$a;", "Lsr/f;", "Lcom/kakao/talk/core/ui/widget/a;", "Landroid/content/Context;", "context", "", "list", "Lsr/p;", "selectionType", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "<init>", "(Landroid/content/Context;Ljava/util/List;Lsr/p;Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "w", "(Landroid/view/ViewGroup;I)Lsr/f$a;", "getItemCount", "()I", "position", "getItemViewType", "(I)I", "holder", "", "v", "(Lsr/f$a;I)V", "u", "(I)Lsr/f;", "B", "(I)V", "C", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "D", "Ljava/util/List;", "getList", "()Ljava/util/List;", "E", "Lsr/p;", "getSelectionType", "()Lsr/p;", "F", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "getColorMode", "()Lcom/kakao/talk/core/ui/widget/ColorMode;", "Landroid/view/LayoutInflater;", "G", "Landroid/view/LayoutInflater;", "getLayoutInflater", "()Landroid/view/LayoutInflater;", "layoutInflater", "H", "I", "getSelectedPosition", "A", "selectedPosition", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getOnClickListener", "()Lkotlin/jvm/functions/Function1;", "x", "(Lkotlin/jvm/functions/Function1;)V", "onClickListener", "Lqr/b;", "getColorModeDelegate", "()Lqr/b;", "colorModeDelegate", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3227E extends RecyclerView.h<AbstractC3242f.a<? extends AbstractC3242f>> implements com.kakao.talk.core.ui.widget.a {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final List<AbstractC3242f> list;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final EnumC3252p selectionType;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final ColorMode colorMode;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final LayoutInflater layoutInflater;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public int selectedPosition;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public Function1<? super Integer, Unit> onClickListener;

    /* JADX INFO: renamed from: sr.E$a */
    /* JADX INFO: compiled from: TdDialogListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"sr/E$a", "Lqr/b;", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "", "onColorModeUpdated", "(Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AbstractC3096b {
        public a() {
        }

        @Override // ry0.AbstractC3096b
        @SuppressLint({"NotifyDataSetChanged"})
        public void onColorModeUpdated(ColorMode colorMode) {
            Intrinsics.j(colorMode, "colorMode");
            C3227E.this.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: sr.E$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: TdDialogListAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.ui.widget.dialog.TdDialogListAdapter$setSelection$1", f = "TdDialogListAdapter.kt", l = {67}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C3227E.this.new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                this.C = 1;
                if (X.b(200L, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            C3227E.this.notifyDataSetChanged();
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3227E(Context context, List<? extends AbstractC3242f> list, EnumC3252p enumC3252p, ColorMode colorMode) {
        Intrinsics.j(context, "context");
        Intrinsics.j(list, "list");
        Intrinsics.j(enumC3252p, "selectionType");
        Intrinsics.j(colorMode, "colorMode");
        this.context = context;
        this.list = list;
        this.selectionType = enumC3252p;
        this.colorMode = colorMode;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.i(layoutInflaterFrom, "from(...)");
        this.layoutInflater = layoutInflaterFrom;
        this.selectedPosition = -1;
    }

    public final void A(int i) {
        this.selectedPosition = i;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void B(int position) {
        this.selectedPosition = position;
        i.d(N.a(d0.c()), (CoroutineContext) null, (O) null, new M(null), 3, (Object) null);
    }

    @Override // com.kakao.talk.core.ui.widget.a
    public AbstractC3096b getColorModeDelegate() {
        return new a();
    }

    public int getItemCount() {
        return this.list.size();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public int getItemViewType(int position) throws NoWhenBranchMatchedException {
        AbstractC3242f abstractC3242f = this.list.get(position);
        if (abstractC3242f instanceof C3247k) {
            return 0;
        }
        if (abstractC3242f instanceof C3251o) {
            return 1;
        }
        if (abstractC3242f instanceof C3249m) {
            return 2;
        }
        if (abstractC3242f instanceof C3245i) {
            return 3;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final AbstractC3242f u(int position) {
        return this.list.get(position);
    }

    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(AbstractC3242f.a<? extends AbstractC3242f> holder, int position) {
        Intrinsics.j(holder, "holder");
        holder.p0(this.list.get(position), position, this.selectedPosition == position, this.selectionType, this.colorMode, this.onClickListener);
        if (this.list.get(position) instanceof C3245i) {
            AbstractC3242f abstractC3242f = this.list.get(position);
            Intrinsics.h(abstractC3242f, "null cannot be cast to non-null type com.kakao.talk.core.ui.widget.dialog.DrawerContactItem");
            ((C3245i) abstractC3242f).g(String.valueOf(this.list.size()));
        }
    }

    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public AbstractC3242f.a<? extends AbstractC3242f> onCreateViewHolder(ViewGroup parent, int viewType) {
        Object next;
        AbstractC3242f.a<? extends AbstractC3242f> aVarCreateViewHolder;
        Intrinsics.j(parent, "parent");
        Iterator it = EnumC3243g.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((EnumC3243g) next).ordinal() == viewType) {
                break;
            }
        }
        EnumC3243g enumC3243g = (EnumC3243g) next;
        if (enumC3243g != null && (aVarCreateViewHolder = enumC3243g.createViewHolder(parent, this.context)) != null) {
            return aVarCreateViewHolder;
        }
        throw new IllegalArgumentException("not defined viewType : " + viewType);
    }

    public final void x(Function1<? super Integer, Unit> function1) {
        this.onClickListener = function1;
    }
}
