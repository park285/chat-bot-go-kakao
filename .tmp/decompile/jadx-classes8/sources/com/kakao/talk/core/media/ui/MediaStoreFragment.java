package com.kakao.talk.core.media.ui;

import Bq.MediaBucket;
import Bq.MediaPreviewItem;
import Bq.f;
import S2.L0;
import S2.i0;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.C;
import androidx.lifecycle.N;
import androidx.lifecycle.s;
import androidx.paging.D;
import androidx.paging.K;
import androidx.paging.h0;
import androidx.paging.l;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.media.ui.MediaStoreFragment;
import com.kakao.talk.core.ui.widget.dialog.b;
import com.kakao.talk.core.ui.widget.fastscroll.FastScroller;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.AbstractC0571X;
import ry0.C0567T;
import ry0.C0568U;
import ry0.C0609r;
import ry0.C0612u;
import ry0.C3093Z;
import ry0.C3247k;
import ry0.C3282c;
import ry0.EnumC1925a;
import ry0.InterfaceC0613v;
import ry0.M;
import ry0.O;
import ry0.j0;
import uy0.G;
import uy0.Q;
import vq.C3304b;
import vq.EnumC3303a;
import wq.InterfaceC3309a;
import wq.InterfaceC3310b;
import wq.InterfaceC3311c;
import wq.f;
import wq.i;

/* JADX INFO: compiled from: MediaStoreFragment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u009d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001N\b'\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0005J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0005J\u000f\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0005J\u000f\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J-\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001dH\u0016¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\t¢\u0006\u0004\b)\u0010\u0005J\u000f\u0010*\u001a\u00020\tH\u0014¢\u0006\u0004\b*\u0010\u0005J\u0015\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020#¢\u0006\u0004\b,\u0010&J\u0017\u0010.\u001a\u00020\t2\u0006\u0010-\u001a\u00020\u001dH\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\t2\u0006\u00100\u001a\u00020#H\u0016¢\u0006\u0004\b1\u0010&J\u0017\u00104\u001a\u00020\t2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\t2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b>\u0010?R\u001a\u0010D\u001a\u00020\u00108\u0004X\u0084D¢\u0006\f\n\u0004\bA\u0010?\u001a\u0004\bB\u0010CR\u001b\u0010H\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010CR\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010F\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010F\u001a\u0004\bP\u0010QR\u001b\u0010V\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010F\u001a\u0004\bT\u0010UR\u001b\u0010[\u001a\u00020W8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010F\u001a\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010F\u001a\u0004\b^\u0010_R\u0016\u0010c\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010e\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010?R\u001b\u0010j\u001a\u00020f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010F\u001a\u0004\bh\u0010iR\u001b\u0010m\u001a\u00020f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bk\u0010F\u001a\u0004\bl\u0010iR\u0014\u0010q\u001a\u00020n8&X¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0014\u0010s\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\br\u0010C¨\u0006t"}, d2 = {"Lcom/kakao/talk/core/media/ui/MediaStoreFragment;", "Landroidx/fragment/app/Fragment;", "LDq/v;", "", "<init>", "()V", "Landroid/util/Size;", "q4", "()Landroid/util/Size;", "", "u4", "v4", "x4", "z4", "W4", "Z4", "", "itemCount", "Y4", "(I)V", "w4", "E4", "A4", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "offset", "c5", "(F)V", "k4", "()Landroid/view/View;", "K4", "F4", "slideOffset", "b5", "contentView", "U4", "(Landroid/view/View;)V", "alpha", "T4", "", "isVisible", "V4", "(Z)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "LQp/c;", "C", "LQp/c;", "binding", "D", "I", "DEFAULT_CACHE_SIZE", "E", "e4", "()I", "DEFAULT_SPAN_COUNT", "F", "Lkotlin/Lazy;", "o4", "selectedPreviewHeight", "LFq/a;", "G", "f4", "()LFq/a;", "fastScrollBarController", "com/kakao/talk/core/media/ui/MediaStoreFragment$gridLayoutManager$2$1", "H", "h4", "()Lcom/kakao/talk/core/media/ui/MediaStoreFragment$gridLayoutManager$2$1;", "gridLayoutManager", "Landroidx/recyclerview/widget/RecyclerView$o;", "g4", "()Landroidx/recyclerview/widget/RecyclerView$o;", "gridDecoration", "LDq/U;", "J", "i4", "()LDq/U;", "pagingAdapter", "LDq/r;", "K", "l4", "()LDq/r;", "selectedPreviewAdapter", "L", "Z", "isAnimationEnabled", "M", "bottomPaddingForEdgeToEdge", "Landroid/animation/ValueAnimator;", "N", "m4", "()Landroid/animation/ValueAnimator;", "selectedPreviewAppearAnimator", "O", "n4", "selectedPreviewDisappearAnimator", "LDq/X;", "r4", "()LDq/X;", "viewModel", "p4", "spanCount", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public abstract class MediaStoreFragment extends Fragment implements InterfaceC0613v {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public Qp.c binding;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public boolean isAnimationEnabled;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public int bottomPaddingForEdgeToEdge;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final int DEFAULT_CACHE_SIZE = 2;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final int DEFAULT_SPAN_COUNT = 2;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Lazy selectedPreviewHeight = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dq.J
        public final Object invoke() {
            return Integer.valueOf(MediaStoreFragment.S4(this.C));
        }
    });

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Lazy fastScrollBarController = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dq.K
        public final Object invoke() {
            return MediaStoreFragment.d4(this.C);
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final Lazy gridLayoutManager = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dq.L
        public final Object invoke() {
            return MediaStoreFragment.t4(this.C);
        }
    });

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Lazy gridDecoration = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dq.M
        public final Object invoke() {
            return MediaStoreFragment.s4();
        }
    });

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final Lazy pagingAdapter = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dq.N
        public final Object invoke() {
            return MediaStoreFragment.I4(this.C);
        }
    });

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final Lazy selectedPreviewAdapter = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dq.O
        public final Object invoke() {
            return MediaStoreFragment.L4(this.C);
        }
    });

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public final Lazy selectedPreviewAppearAnimator = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dq.P
        public final Object invoke() {
            return MediaStoreFragment.O4(this.C);
        }
    });

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final Lazy selectedPreviewDisappearAnimator = LazyKt__LazyJVMKt.b(new Function0() { // from class: Dq.Q
        public final Object invoke() {
            return MediaStoreFragment.Q4(this.C);
        }
    });

    /* JADX INFO: compiled from: MediaStoreFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kakao/talk/core/media/ui/MediaStoreFragment$a", "Landroidx/recyclerview/widget/GridLayoutManager$c;", "", "position", "f", "(I)I", "spanCount", "e", "(II)I", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends GridLayoutManager.c {
        public final /* synthetic */ MediaStoreFragment$gridLayoutManager$2$1 f;

        public a(MediaStoreFragment$gridLayoutManager$2$1 mediaStoreFragment$gridLayoutManager$2$1) {
            this.f = mediaStoreFragment$gridLayoutManager$2$1;
        }

        public int e(int position, int spanCount) {
            if (position < 0 || position >= MediaStoreFragment.this.i4().getItemCount()) {
                return position % spanCount;
            }
            int itemViewType = MediaStoreFragment.this.i4().getItemViewType(position);
            return (itemViewType == 3 || itemViewType == 4 || itemViewType == 5) ? super.e(position, spanCount) : position % spanCount;
        }

        public int f(int position) {
            if (position < 0 || position >= MediaStoreFragment.this.i4().getItemCount()) {
                return 1;
            }
            int itemViewType = MediaStoreFragment.this.i4().getItemViewType(position);
            if (itemViewType == 3 || itemViewType == 4 || itemViewType == 5) {
                return y();
            }
            return 1;
        }
    }

    /* JADX INFO: compiled from: MediaStoreFragment.kt */
    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/kakao/talk/core/media/ui/MediaStoreFragment$b", "Landroidx/recyclerview/widget/RecyclerView$j;", "", "positionStart", "itemCount", "", "onItemRangeInserted", "(II)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends RecyclerView.j {
        public b() {
        }

        public void onItemRangeInserted(int positionStart, int itemCount) {
            super.onItemRangeInserted(positionStart, itemCount);
            Qp.c cVar = MediaStoreFragment.this.binding;
            if (cVar == null) {
                Intrinsics.B("binding");
                cVar = null;
            }
            cVar.i.scrollToPosition(positionStart);
        }
    }

    /* JADX INFO: compiled from: MediaStoreFragment.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lwq/a;", "event", "", "<anonymous>", "(Lwq/a;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreFragment$observeAlertEvent$1", f = "MediaStoreFragment.kt", l = {}, m = "invokeSuspend")
    public static final class c extends SuspendLambda implements Function2<InterfaceC3309a, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC3309a interfaceC3309a, Continuation<? super Unit> continuation) {
            return create(interfaceC3309a, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = MediaStoreFragment.this.new c(continuation);
            cVar.D = obj;
            return cVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            InterfaceC3309a interfaceC3309a = (InterfaceC3309a) this.D;
            if (interfaceC3309a instanceof InterfaceC3309a.OverMaxSelectCount) {
                String string = MediaStoreFragment.this.requireContext().getString(Kp.l.A, Boxing.d(((InterfaceC3309a.OverMaxSelectCount) interfaceC3309a).getMaxSelectCount()));
                Context contextRequireContext = MediaStoreFragment.this.requireContext();
                Intrinsics.i(contextRequireContext, "requireContext(...)");
                C3093Z.f(string, 0, contextRequireContext);
            } else if (Intrinsics.e(interfaceC3309a, InterfaceC3309a.b.a)) {
                String string2 = MediaStoreFragment.this.requireContext().getString(Kp.l.z);
                Context contextRequireContext2 = MediaStoreFragment.this.requireContext();
                Intrinsics.i(contextRequireContext2, "requireContext(...)");
                C3093Z.f(string2, 0, contextRequireContext2);
            } else if (Intrinsics.e(interfaceC3309a, InterfaceC3309a.d.a)) {
                String string3 = MediaStoreFragment.this.requireContext().getString(Kp.l.z);
                Context contextRequireContext3 = MediaStoreFragment.this.requireContext();
                Intrinsics.i(contextRequireContext3, "requireContext(...)");
                C3093Z.f(string3, 0, contextRequireContext3);
            } else {
                if (!(interfaceC3309a instanceof InterfaceC3309a.LargeSizeFile)) {
                    throw new NoWhenBranchMatchedException();
                }
                InterfaceC3309a.LargeSizeFile largeSizeFile = (InterfaceC3309a.LargeSizeFile) interfaceC3309a;
                String string4 = MediaStoreFragment.this.requireContext().getString(largeSizeFile.getMessage(), Boxing.e(largeSizeFile.getMegaByteSize()));
                Context contextRequireContext4 = MediaStoreFragment.this.requireContext();
                Intrinsics.i(contextRequireContext4, "requireContext(...)");
                C3093Z.f(string4, 0, contextRequireContext4);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: MediaStoreFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreFragment$observePagingData$1", f = "MediaStoreFragment.kt", l = {373}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class d extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: MediaStoreFragment.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/paging/h0;", "LBq/f;", "it", "", "<anonymous>", "(Landroidx/paging/h0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreFragment$observePagingData$1$2", f = "MediaStoreFragment.kt", l = {374}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<h0<Bq.f>, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ MediaStoreFragment E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MediaStoreFragment mediaStoreFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.E = mediaStoreFragment;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(h0<Bq.f> h0Var, Continuation<? super Unit> continuation) {
                return create(h0Var, continuation).invokeSuspend(Unit.a);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.E, continuation);
                aVar.D = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    h0 h0Var = (h0) this.D;
                    C0568U c0568uI4 = this.E.i4();
                    this.C = 1;
                    if (c0568uI4.l(h0Var, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                }
                return Unit.a;
            }
        }

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b implements uy0.g<h0<Bq.f>> {
            public final /* synthetic */ uy0.g C;
            public final /* synthetic */ MediaStoreFragment D;

            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;
                public final /* synthetic */ MediaStoreFragment D;

                /* JADX INFO: renamed from: com.kakao.talk.core.media.ui.MediaStoreFragment$d$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreFragment$observePagingData$1$invokeSuspend$$inlined$map$1$2", f = "MediaStoreFragment.kt", l = {50}, m = "emit")
                public static final class C0277a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0277a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(uy0.h hVar, MediaStoreFragment mediaStoreFragment) {
                    this.C = hVar;
                    this.D = mediaStoreFragment;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.kakao.talk.core.media.ui.MediaStoreFragment.d.b.a.C0277a
                        if (r0 == 0) goto L13
                        r0 = r8
                        com.kakao.talk.core.media.ui.MediaStoreFragment$d$b$a$a r0 = (com.kakao.talk.core.media.ui.MediaStoreFragment.d.b.a.C0277a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        com.kakao.talk.core.media.ui.MediaStoreFragment$d$b$a$a r0 = new com.kakao.talk.core.media.ui.MediaStoreFragment$d$b$a$a
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r8)
                        goto L8e
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.b(r8)
                        uy0.h r8 = r6.C
                        androidx.paging.h0 r7 = (androidx.paging.h0) r7
                        com.kakao.talk.core.media.ui.MediaStoreFragment r2 = r6.D
                        Dq.X r2 = r2.r4()
                        boolean r2 = r2.e1()
                        r4 = 0
                        if (r2 == 0) goto L4b
                        Bq.f$b r2 = Bq.f.b.a
                        androidx.paging.h0 r7 = androidx.paging.l0.e(r7, r4, r2, r3, r4)
                    L4b:
                        boolean r2 = ry0.C3282c.c()
                        if (r2 == 0) goto L57
                        Bq.f$e r2 = Bq.f.e.a
                        androidx.paging.h0 r7 = androidx.paging.l0.c(r7, r4, r2, r3, r4)
                    L57:
                        com.kakao.talk.core.media.ui.MediaStoreFragment r6 = r6.D
                        androidx.fragment.app.FragmentActivity r6 = r6.requireActivity()
                        java.lang.String r2 = "requireActivity(...)"
                        kotlin.jvm.internal.Intrinsics.i(r6, r2)
                        java.lang.String[] r2 = ry0.C3282c.a()
                        int r5 = r2.length
                        java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r5)
                        java.lang.String[] r2 = (java.lang.String[]) r2
                        boolean r6 = ry0.C3282c.b(r6, r2)
                        if (r6 == 0) goto L79
                        boolean r6 = ry0.C3282c.c()
                        if (r6 == 0) goto L85
                    L79:
                        Bq.f$d r6 = Bq.f.d.a
                        androidx.paging.h0 r6 = androidx.paging.l0.c(r7, r4, r6, r3, r4)
                        Bq.f$a r7 = Bq.f.a.a
                        androidx.paging.h0 r7 = androidx.paging.l0.c(r6, r4, r7, r3, r4)
                    L85:
                        r0.D = r3
                        java.lang.Object r6 = r8.emit(r7, r0)
                        if (r6 != r1) goto L8e
                        return r1
                    L8e:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.media.ui.MediaStoreFragment.d.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(uy0.g gVar, MediaStoreFragment mediaStoreFragment) {
                this.C = gVar;
                this.D = mediaStoreFragment;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new a(hVar, this.D), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaStoreFragment.this.new d(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                b bVar = new b(MediaStoreFragment.this.r4().I2(), MediaStoreFragment.this);
                a aVar = new a(MediaStoreFragment.this, null);
                this.C = 1;
                if (uy0.i.l(bVar, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: MediaStoreFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreFragment$observePagingData$2", f = "MediaStoreFragment.kt", l = {380}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class e extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: MediaStoreFragment.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/paging/l;", "it", "", "<anonymous>", "(Landroidx/paging/l;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreFragment$observePagingData$2$3", f = "MediaStoreFragment.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<androidx.paging.l, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ MediaStoreFragment D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MediaStoreFragment mediaStoreFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.D = mediaStoreFragment;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(androidx.paging.l lVar, Continuation<? super Unit> continuation) {
                return create(lVar, continuation).invokeSuspend(Unit.a);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                if (this.D.r4().u2() != 0) {
                    D dH = this.D.i4().H();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : dH) {
                        if (obj2 instanceof f.Media) {
                            arrayList.add(obj2);
                        }
                    }
                    this.D.Y4(arrayList.size());
                    this.D.r4().f3(InterfaceC3311c.b.a);
                } else if (C3282c.c()) {
                    this.D.Z4();
                    this.D.r4().f3(InterfaceC3311c.a.a);
                } else {
                    this.D.W4();
                    this.D.r4().f3(InterfaceC3311c.a.a);
                }
                return Unit.a;
            }
        }

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Luy0/g;", "Luy0/h;", "collector", "", "collect", "(Luy0/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b implements uy0.g<androidx.paging.l> {
            public final /* synthetic */ uy0.g C;

            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class a<T> implements uy0.h {
                public final /* synthetic */ uy0.h C;

                /* JADX INFO: renamed from: com.kakao.talk.core.media.ui.MediaStoreFragment$e$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreFragment$observePagingData$2$invokeSuspend$$inlined$filter$1$2", f = "MediaStoreFragment.kt", l = {50}, m = "emit")
                public static final class C0278a extends ContinuationImpl {
                    public /* synthetic */ Object C;
                    public int D;

                    public C0278a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.C = obj;
                        this.D |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(uy0.h hVar) {
                    this.C = hVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.kakao.talk.core.media.ui.MediaStoreFragment.e.b.a.C0278a
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.kakao.talk.core.media.ui.MediaStoreFragment$e$b$a$a r0 = (com.kakao.talk.core.media.ui.MediaStoreFragment.e.b.a.C0278a) r0
                        int r1 = r0.D
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.D = r1
                        goto L18
                    L13:
                        com.kakao.talk.core.media.ui.MediaStoreFragment$e$b$a$a r0 = new com.kakao.talk.core.media.ui.MediaStoreFragment$e$b$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.C
                        java.lang.Object r1 = rx0.a.f()
                        int r2 = r0.D
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.b(r6)
                        goto L4a
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.b(r6)
                        uy0.h r4 = r4.C
                        r6 = r5
                        androidx.paging.l r6 = (androidx.paging.l) r6
                        androidx.paging.K r6 = r6.d()
                        boolean r6 = r6 instanceof androidx.paging.K.c
                        if (r6 == 0) goto L4a
                        r0.D = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L4a
                        return r1
                    L4a:
                        kotlin.Unit r4 = kotlin.Unit.a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.core.media.ui.MediaStoreFragment.e.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public b(uy0.g gVar) {
                this.C = gVar;
            }

            public Object collect(uy0.h hVar, Continuation continuation) {
                Object objCollect = this.C.collect(new a(hVar), continuation);
                return objCollect == rx0.a.f() ? objCollect : Unit.a;
            }
        }

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public static final K b(androidx.paging.l lVar) {
            return lVar.d();
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaStoreFragment.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                b bVar = new b(uy0.i.x(MediaStoreFragment.this.i4().A(), new Function1() { // from class: Dq.S
                    public final Object invoke(Object obj2) {
                        return MediaStoreFragment.e.b((l) obj2);
                    }
                }));
                a aVar = new a(MediaStoreFragment.this, null);
                this.C = 1;
                if (uy0.i.l(bVar, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: MediaStoreFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreFragment$observeUiEvent$1", f = "MediaStoreFragment.kt", l = {482}, m = "invokeSuspend")
    public static final class f extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: MediaStoreFragment.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lwq/f;", "event", "", "<anonymous>", "(Lwq/f;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreFragment$observeUiEvent$1$1", f = "MediaStoreFragment.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class a extends SuspendLambda implements Function2<wq.f, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ Object D;
            public final /* synthetic */ MediaStoreFragment E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MediaStoreFragment mediaStoreFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.E = mediaStoreFragment;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(wq.f fVar, Continuation<? super Unit> continuation) {
                return create(fVar, continuation).invokeSuspend(Unit.a);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.E, continuation);
                aVar.D = obj;
                return aVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                wq.f fVar = (wq.f) this.D;
                int i = -1;
                int i2 = 0;
                if (fVar instanceof f.d) {
                    long id = ((f.d) fVar).getId();
                    Iterator it = this.E.i4().H().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Bq.f fVar2 = (Bq.f) it.next();
                        if ((fVar2 instanceof f.Media) && ((f.Media) fVar2).getMediaItem().getId() == id) {
                            i = i2;
                            break;
                        }
                        i2++;
                    }
                    if (i >= 0 && i < this.E.i4().getItemCount()) {
                        this.E.i4().notifyItemChanged(i, Boxing.d(100));
                    }
                } else if (fVar instanceof f.c) {
                    f.c cVar = (f.c) fVar;
                    int endIndex = cVar.getEndIndex();
                    List<Bq.d> listC = cVar.c();
                    for (int startIndex = cVar.getStartIndex(); startIndex < endIndex; startIndex++) {
                        Bq.d dVar = (Bq.d) CollectionsKt.getOrNull(listC, startIndex);
                        Iterator it2 = this.E.i4().H().iterator();
                        int i3 = 0;
                        while (true) {
                            if (!it2.hasNext()) {
                                i3 = -1;
                                break;
                            }
                            Bq.f fVar3 = (Bq.f) it2.next();
                            if ((fVar3 instanceof f.Media) && dVar != null && ((f.Media) fVar3).getMediaItem().getId() == dVar.getId()) {
                                break;
                            }
                            i3++;
                        }
                        if (i3 >= 0 && i3 < this.E.i4().getItemCount()) {
                            this.E.i4().notifyItemChanged(i3, Boxing.d(100));
                        }
                    }
                } else if (fVar instanceof f.a) {
                    if (this.E.i4().getItemCount() == 0) {
                        return Unit.a;
                    }
                    this.E.i4().notifyItemRangeChanged(0, this.E.i4().getItemCount(), Boxing.d(100));
                } else {
                    if (!(fVar instanceof f.b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    long id2 = ((f.b) fVar).getId();
                    Iterator it3 = this.E.i4().H().iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Bq.f fVar4 = (Bq.f) it3.next();
                        if ((fVar4 instanceof f.Media) && ((f.Media) fVar4).getMediaItem().getId() == id2) {
                            i = i2;
                            break;
                        }
                        i2++;
                    }
                    if (i >= 0 && i < this.E.i4().getItemCount()) {
                        this.E.i4().notifyItemChanged(i, Boxing.d(200));
                    }
                }
                return Unit.a;
            }
        }

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaStoreFragment.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                G<wq.f> gF2 = MediaStoreFragment.this.r4().F2();
                a aVar = new a(MediaStoreFragment.this, null);
                this.C = 1;
                if (uy0.i.l(gF2, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: MediaStoreFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/kakao/talk/core/media/ui/MediaStoreFragment$g", "Lsr/k;", "", "onClick", "()V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g extends C3247k {
        public g(int i) {
            super(i, null, 2, null);
        }

        @Override // ry0.C3247k, S2.d
        public void onClick() {
            EnumC1925a.C020.action(65).h();
            MediaStoreFragment.this.r4().o2();
        }
    }

    /* JADX INFO: compiled from: MediaStoreFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/kakao/talk/core/media/ui/MediaStoreFragment$h", "Lsr/k;", "", "onClick", "()V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class h extends C3247k {
        public h(int i) {
            super(i, null, 2, null);
        }

        @Override // ry0.C3247k, S2.d
        public void onClick() {
            EnumC1925a.C020.action(66).h();
            MediaStoreFragment.this.r4().p2();
        }
    }

    /* JADX INFO: compiled from: MediaStoreFragment.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreFragment$onViewCreated$1", f = "MediaStoreFragment.kt", l = {251}, m = "invokeSuspend")
    public static final class i extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        /* JADX INFO: compiled from: MediaStoreFragment.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "isEnabled", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaStoreFragment$onViewCreated$1$1", f = "MediaStoreFragment.kt", l = {}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            public int C;
            public /* synthetic */ boolean D;
            public final /* synthetic */ MediaStoreFragment E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MediaStoreFragment mediaStoreFragment, Continuation<? super a> continuation) {
                super(2, continuation);
                this.E = mediaStoreFragment;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.E, continuation);
                aVar.D = ((Boolean) obj).booleanValue();
                return aVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                this.E.isAnimationEnabled = this.D;
                return Unit.a;
            }

            public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.a);
            }
        }

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MediaStoreFragment.this.new i(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                Q<Boolean> qD2 = MediaStoreFragment.this.r4().D2();
                a aVar = new a(MediaStoreFragment.this, null);
                this.C = 1;
                if (uy0.i.l(qD2, aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: MediaStoreFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"com/kakao/talk/core/media/ui/MediaStoreFragment$j", "LDq/j0;", "", "id", "", "a", "(Ljava/lang/String;)Z", "", "c", "(Ljava/lang/String;)V", "Landroid/util/Size;", "b", "()Landroid/util/Size;", "thumbnailSize", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class j implements j0 {
        public j() {
        }

        @Override // ry0.j0
        public boolean a(String id) {
            Intrinsics.j(id, "id");
            return MediaStoreFragment.this.r4().N2(id);
        }

        @Override // ry0.j0
        public Size b() {
            return MediaStoreFragment.this.q4();
        }

        @Override // ry0.j0
        public void c(String id) {
            Intrinsics.j(id, "id");
            MediaStoreFragment.this.r4().n2(id);
        }
    }

    /* JADX INFO: compiled from: MediaStoreFragment.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"com/kakao/talk/core/media/ui/MediaStoreFragment$k", "Lwq/i;", "", "position", "LBq/d;", "item", "", "a", "(ILBq/d;)V", "b", "(LBq/d;)V", "", "c", "()Ljava/util/List;", "selectedItems", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class k implements wq.i {
        public k() {
        }

        @Override // wq.i
        public void a(int position, Bq.d item) {
            Intrinsics.j(item, "item");
            P40.a.a.c(MediaStoreFragment.this.requireContext(), MediaStoreFragment.this.requireContext().getString(MediaStoreFragment.this.r4().O2(String.valueOf(item.getId())) ? Kp.l.c : Kp.l.b));
            MediaStoreFragment.this.r4().S2(position, item);
        }

        @Override // wq.i
        public void b(Bq.d item) {
            Intrinsics.j(item, "item");
            MediaStoreFragment.this.r4().Z2(item);
        }

        @Override // wq.i
        public List<Bq.d> c() {
            return MediaStoreFragment.this.r4().L2();
        }

        @Override // wq.i
        public int d(long j) {
            return i.a.a(this, j);
        }

        @Override // wq.i
        public boolean e(long j) {
            return i.a.b(this, j);
        }
    }

    /* JADX INFO: compiled from: MediaStoreFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class l implements N, FunctionAdapter {
        public final /* synthetic */ Function1 C;

        public l(Function1 function1) {
            Intrinsics.j(function1, "function");
            this.C = function1;
        }

        public final Function<?> b() {
            return this.C;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof N) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.e(b(), ((FunctionAdapter) obj).b());
            }
            return false;
        }

        public final int hashCode() {
            return b().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.C.invoke(obj);
        }
    }

    /* JADX INFO: compiled from: MediaStoreFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/kakao/talk/core/media/ui/MediaStoreFragment$m", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class m implements Animator.AnimatorListener {
        public m() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.j(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.j(animation, "animation");
            Qp.c cVar = MediaStoreFragment.this.binding;
            Qp.c cVar2 = null;
            if (cVar == null) {
                Intrinsics.B("binding");
                cVar = null;
            }
            LinearLayout linearLayout = cVar.h;
            Intrinsics.i(linearLayout, "mediaListContainer");
            linearLayout.setPadding(linearLayout.getPaddingLeft(), MediaStoreFragment.this.o4(), linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
            Qp.c cVar3 = MediaStoreFragment.this.binding;
            if (cVar3 == null) {
                Intrinsics.B("binding");
                cVar3 = null;
            }
            RecyclerView recyclerView = cVar3.i;
            Intrinsics.i(recyclerView, "previewList");
            s50.h.o(recyclerView);
            Qp.c cVar4 = MediaStoreFragment.this.binding;
            if (cVar4 == null) {
                Intrinsics.B("binding");
            } else {
                cVar2 = cVar4;
            }
            LinearLayout linearLayout2 = cVar2.d;
            Intrinsics.i(linearLayout2, "fastscrollContainer");
            linearLayout2.setPadding(linearLayout2.getPaddingLeft(), MediaStoreFragment.this.o4(), linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.j(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.j(animation, "animation");
            Qp.c cVar = MediaStoreFragment.this.binding;
            if (cVar == null) {
                Intrinsics.B("binding");
                cVar = null;
            }
            RecyclerView recyclerView = cVar.i;
            Intrinsics.i(recyclerView, "previewList");
            s50.h.o(recyclerView);
        }
    }

    /* JADX INFO: compiled from: MediaStoreFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, d2 = {"com/kakao/talk/core/media/ui/MediaStoreFragment$n", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animation", "", "onAnimationStart", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationRepeat", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class n implements Animator.AnimatorListener {
        public n() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            Intrinsics.j(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            Intrinsics.j(animation, "animation");
            Qp.c cVar = MediaStoreFragment.this.binding;
            Qp.c cVar2 = null;
            if (cVar == null) {
                Intrinsics.B("binding");
                cVar = null;
            }
            RecyclerView recyclerView = cVar.i;
            Intrinsics.i(recyclerView, "previewList");
            s50.h.e(recyclerView);
            Qp.c cVar3 = MediaStoreFragment.this.binding;
            if (cVar3 == null) {
                Intrinsics.B("binding");
                cVar3 = null;
            }
            LinearLayout linearLayout = cVar3.h;
            Intrinsics.i(linearLayout, "mediaListContainer");
            linearLayout.setPadding(linearLayout.getPaddingLeft(), 0, linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
            Qp.c cVar4 = MediaStoreFragment.this.binding;
            if (cVar4 == null) {
                Intrinsics.B("binding");
            } else {
                cVar2 = cVar4;
            }
            LinearLayout linearLayout2 = cVar2.d;
            Intrinsics.i(linearLayout2, "fastscrollContainer");
            linearLayout2.setPadding(linearLayout2.getPaddingLeft(), 0, linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
            Intrinsics.j(animation, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            Intrinsics.j(animation, "animation");
        }
    }

    public static final Unit B4(MediaStoreFragment mediaStoreFragment, List list) {
        Intrinsics.g(list);
        mediaStoreFragment.j3(!list.isEmpty());
        return Unit.a;
    }

    public static final Unit C4(final MediaStoreFragment mediaStoreFragment, List list) {
        mediaStoreFragment.l4().submitList(list, new Runnable() { // from class: Dq.F
            @Override // java.lang.Runnable
            public final void run() {
                MediaStoreFragment.D4(this.C);
            }
        });
        Qp.c cVar = null;
        if (list.isEmpty()) {
            if (mediaStoreFragment.isAnimationEnabled) {
                boolean zIsRunning = mediaStoreFragment.m4().isRunning();
                Qp.c cVar2 = mediaStoreFragment.binding;
                if (cVar2 == null) {
                    Intrinsics.B("binding");
                } else {
                    cVar = cVar2;
                }
                RecyclerView recyclerView = cVar.i;
                Intrinsics.i(recyclerView, "previewList");
                if (recyclerView.getVisibility() == 0 || zIsRunning) {
                    if (zIsRunning) {
                        mediaStoreFragment.m4().cancel();
                    }
                    mediaStoreFragment.n4().start();
                }
            } else {
                Qp.c cVar3 = mediaStoreFragment.binding;
                if (cVar3 == null) {
                    Intrinsics.B("binding");
                } else {
                    cVar = cVar3;
                }
                RecyclerView recyclerView2 = cVar.i;
                Intrinsics.i(recyclerView2, "previewList");
                s50.h.e(recyclerView2);
            }
        } else if (mediaStoreFragment.isAnimationEnabled) {
            boolean zIsRunning2 = mediaStoreFragment.n4().isRunning();
            Qp.c cVar4 = mediaStoreFragment.binding;
            if (cVar4 == null) {
                Intrinsics.B("binding");
            } else {
                cVar = cVar4;
            }
            RecyclerView recyclerView3 = cVar.i;
            Intrinsics.i(recyclerView3, "previewList");
            if (recyclerView3.getVisibility() == 8 || zIsRunning2) {
                if (zIsRunning2) {
                    mediaStoreFragment.n4().cancel();
                }
                mediaStoreFragment.m4().start();
            }
        } else {
            Qp.c cVar5 = mediaStoreFragment.binding;
            if (cVar5 == null) {
                Intrinsics.B("binding");
            } else {
                cVar = cVar5;
            }
            RecyclerView recyclerView4 = cVar.i;
            Intrinsics.i(recyclerView4, "previewList");
            s50.h.o(recyclerView4);
        }
        return Unit.a;
    }

    public static final void D4(MediaStoreFragment mediaStoreFragment) {
        mediaStoreFragment.l4().B();
    }

    public static final L0 G4(View view, L0 l0) {
        Intrinsics.j(view, "view");
        Intrinsics.j(l0, "insets");
        G2.b bVarF = l0.f(L0.m.h());
        Intrinsics.i(bVarF, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), bVarF.d);
        return l0;
    }

    public static final L0 H4(MediaStoreFragment mediaStoreFragment, View view, L0 l0) {
        Intrinsics.j(view, "view");
        Intrinsics.j(l0, "insets");
        G2.b bVarF = l0.f(L0.m.h());
        Intrinsics.i(bVarF, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), bVarF.d);
        mediaStoreFragment.bottomPaddingForEdgeToEdge = bVarF.d;
        return l0;
    }

    public static final C0568U I4(final MediaStoreFragment mediaStoreFragment) {
        return new C0568U(mediaStoreFragment.r4().R0(), mediaStoreFragment.r4(), new Function1() { // from class: Dq.E
            public final Object invoke(Object obj) {
                return MediaStoreFragment.J4(this.C, (Bq.f) obj);
            }
        }, mediaStoreFragment.new j(), mediaStoreFragment.new k());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit J4(MediaStoreFragment mediaStoreFragment, Bq.f fVar) throws NoWhenBranchMatchedException {
        Intrinsics.j(fVar, "it");
        Qp.c cVar = mediaStoreFragment.binding;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        if (!s50.b.d(0L, Integer.valueOf(cVar.g.hashCode()), 1, (Object) null)) {
            return Unit.a;
        }
        if (Intrinsics.e(fVar, f.b.a)) {
            mediaStoreFragment.r4().P2();
        } else if (fVar instanceof f.Media) {
            mediaStoreFragment.r4().R2(mediaStoreFragment.i4().H().indexOf(fVar), ((f.Media) fVar).getMediaItem());
        } else if (Intrinsics.e(fVar, f.d.a)) {
            mediaStoreFragment.r4().M2();
        } else if (Intrinsics.e(fVar, f.e.a)) {
            mediaStoreFragment.r4().Y2();
        } else if (!Intrinsics.e(fVar, f.a.a)) {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.a;
    }

    public static final C0609r L4(final MediaStoreFragment mediaStoreFragment) {
        return new C0609r(new Function1() { // from class: Dq.C
            public final Object invoke(Object obj) {
                return MediaStoreFragment.N4(this.C, (MediaPreviewItem) obj);
            }
        }, new Function1() { // from class: Dq.D
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MediaStoreFragment.M4(this.C, (String) obj));
            }
        });
    }

    public static final boolean M4(MediaStoreFragment mediaStoreFragment, String str) {
        Intrinsics.j(str, "id");
        return mediaStoreFragment.r4().L0(str);
    }

    public static final Unit N4(MediaStoreFragment mediaStoreFragment, MediaPreviewItem mediaPreviewItem) {
        Intrinsics.j(mediaPreviewItem, "item");
        Iterator<Bq.d> it = mediaStoreFragment.r4().L2().iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (it.next().getId() == mediaPreviewItem.getId()) {
                break;
            }
            i2++;
        }
        Bq.d dVar = (Bq.d) CollectionsKt.getOrNull(mediaStoreFragment.r4().L2(), i2);
        if (dVar != null) {
            mediaStoreFragment.r4().S2(i2, dVar);
        }
        return Unit.a;
    }

    public static final ValueAnimator O4(final MediaStoreFragment mediaStoreFragment) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(-mediaStoreFragment.o4(), 0);
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addListener(mediaStoreFragment.new m());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Dq.z
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                MediaStoreFragment.P4(this.C, valueAnimator);
            }
        });
        return valueAnimatorOfInt;
    }

    public static final void P4(MediaStoreFragment mediaStoreFragment, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        float f2 = iIntValue;
        float fO4 = (f2 / mediaStoreFragment.o4()) + 1.0f;
        Qp.c cVar = mediaStoreFragment.binding;
        Qp.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        cVar.i.setAlpha(fO4);
        Qp.c cVar3 = mediaStoreFragment.binding;
        if (cVar3 == null) {
            Intrinsics.B("binding");
            cVar3 = null;
        }
        cVar3.i.setTranslationY(f2);
        Qp.c cVar4 = mediaStoreFragment.binding;
        if (cVar4 == null) {
            Intrinsics.B("binding");
            cVar4 = null;
        }
        LinearLayout linearLayout = cVar4.h;
        Intrinsics.i(linearLayout, "mediaListContainer");
        linearLayout.setPadding(linearLayout.getPaddingLeft(), mediaStoreFragment.o4() + iIntValue, linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        Qp.c cVar5 = mediaStoreFragment.binding;
        if (cVar5 == null) {
            Intrinsics.B("binding");
        } else {
            cVar2 = cVar5;
        }
        LinearLayout linearLayout2 = cVar2.d;
        Intrinsics.i(linearLayout2, "fastscrollContainer");
        linearLayout2.setPadding(linearLayout2.getPaddingLeft(), mediaStoreFragment.o4() + iIntValue, linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
    }

    public static final ValueAnimator Q4(final MediaStoreFragment mediaStoreFragment) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, -mediaStoreFragment.o4());
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addListener(mediaStoreFragment.new n());
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: Dq.B
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                MediaStoreFragment.R4(this.C, valueAnimator);
            }
        });
        return valueAnimatorOfInt;
    }

    public static final void R4(MediaStoreFragment mediaStoreFragment, ValueAnimator valueAnimator) {
        Intrinsics.j(valueAnimator, "animation");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.h(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) animatedValue).intValue();
        float f2 = iIntValue;
        float fO4 = (f2 / mediaStoreFragment.o4()) + 1.0f;
        Qp.c cVar = mediaStoreFragment.binding;
        Qp.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        cVar.i.setAlpha(fO4);
        Qp.c cVar3 = mediaStoreFragment.binding;
        if (cVar3 == null) {
            Intrinsics.B("binding");
            cVar3 = null;
        }
        cVar3.i.setTranslationY(f2);
        Qp.c cVar4 = mediaStoreFragment.binding;
        if (cVar4 == null) {
            Intrinsics.B("binding");
            cVar4 = null;
        }
        LinearLayout linearLayout = cVar4.h;
        Intrinsics.i(linearLayout, "mediaListContainer");
        linearLayout.setPadding(linearLayout.getPaddingLeft(), mediaStoreFragment.o4() + iIntValue, linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        Qp.c cVar5 = mediaStoreFragment.binding;
        if (cVar5 == null) {
            Intrinsics.B("binding");
        } else {
            cVar2 = cVar5;
        }
        LinearLayout linearLayout2 = cVar2.d;
        Intrinsics.i(linearLayout2, "fastscrollContainer");
        linearLayout2.setPadding(linearLayout2.getPaddingLeft(), mediaStoreFragment.o4() + iIntValue, linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
    }

    public static final int S4(MediaStoreFragment mediaStoreFragment) {
        return mediaStoreFragment.getResources().getDimensionPixelSize(Kp.f.c);
    }

    public static final Unit X4(MediaStoreFragment mediaStoreFragment, View view) {
        Intrinsics.j(view, "it");
        mediaStoreFragment.r4().P2();
        return Unit.a;
    }

    public static final Unit a5(MediaStoreFragment mediaStoreFragment, View view) {
        Intrinsics.j(view, "it");
        EnumC1925a.C020.action(75).e("r", "q").h();
        mediaStoreFragment.r4().Y2();
        return Unit.a;
    }

    public static final Fq.a d4(MediaStoreFragment mediaStoreFragment) {
        Qp.c cVar = mediaStoreFragment.binding;
        Qp.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        FastScroller fastScroller = cVar.c;
        Intrinsics.i(fastScroller, "fastScroller");
        Qp.c cVar3 = mediaStoreFragment.binding;
        if (cVar3 == null) {
            Intrinsics.B("binding");
            cVar3 = null;
        }
        RecyclerView recyclerView = cVar3.g;
        Intrinsics.i(recyclerView, "mediaList");
        Qp.c cVar4 = mediaStoreFragment.binding;
        if (cVar4 == null) {
            Intrinsics.B("binding");
        } else {
            cVar2 = cVar4;
        }
        Space space = cVar2.e;
        Intrinsics.i(space, "fastscrollSpaceView");
        return new Fq.a(fastScroller, recyclerView, space);
    }

    private final Fq.a f4() {
        return (Fq.a) this.fastScrollBarController.getValue();
    }

    public static final C0567T s4() {
        return new C0567T();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.recyclerview.widget.GridLayoutManager, com.kakao.talk.core.media.ui.MediaStoreFragment$gridLayoutManager$2$1] */
    public static final MediaStoreFragment$gridLayoutManager$2$1 t4(MediaStoreFragment mediaStoreFragment) {
        final Context contextRequireContext = mediaStoreFragment.requireContext();
        final int iP4 = mediaStoreFragment.p4();
        ?? r2 = new GridLayoutManager(contextRequireContext, iP4) { // from class: com.kakao.talk.core.media.ui.MediaStoreFragment$gridLayoutManager$2$1
            public void onLayoutChildren(RecyclerView.w recycler, RecyclerView.B state) {
                try {
                    super.onLayoutChildren(recycler, state);
                } catch (IndexOutOfBoundsException unused) {
                    if (recycler != null) {
                        recycler.c();
                    }
                }
            }
        };
        r2.H(mediaStoreFragment.new a(r2));
        return r2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit y4(MediaStoreFragment mediaStoreFragment, InterfaceC3310b interfaceC3310b) throws NoWhenBranchMatchedException {
        Object obj = null;
        Qp.c cVar = null;
        if (interfaceC3310b instanceof InterfaceC3310b.a) {
            AbstractC0571X.H2(mediaStoreFragment.r4(), ((InterfaceC3310b.a) interfaceC3310b).getCurrentBucket().getId(), null, 0, 6, null);
            Qp.c cVar2 = mediaStoreFragment.binding;
            if (cVar2 == null) {
                Intrinsics.B("binding");
            } else {
                cVar = cVar2;
            }
            cVar.g.scrollToPosition(0);
        } else if (interfaceC3310b instanceof InterfaceC3310b.c) {
            InterfaceC3310b.c cVar3 = (InterfaceC3310b.c) interfaceC3310b;
            Iterator<T> it = cVar3.a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                MediaBucket mediaBucket = (MediaBucket) next;
                MediaBucket mediaBucket2 = (MediaBucket) mediaStoreFragment.r4().A2().e();
                if (mediaBucket2 != null && mediaBucket.getId() == mediaBucket2.getId()) {
                    obj = next;
                    break;
                }
            }
            MediaBucket mediaBucket3 = (MediaBucket) obj;
            if (mediaBucket3 == null) {
                mediaBucket3 = (MediaBucket) CollectionsKt.firstOrNull(cVar3.a());
            }
            if (mediaBucket3 != null) {
                mediaStoreFragment.r4().W2(mediaBucket3);
            }
        } else {
            if (!(interfaceC3310b instanceof InterfaceC3310b.C0504b)) {
                throw new NoWhenBranchMatchedException();
            }
            AbstractC0571X.H2(mediaStoreFragment.r4(), ((InterfaceC3310b.C0504b) interfaceC3310b).getBucket().getId(), null, 0, 6, null);
        }
        return Unit.a;
    }

    public final void A4() {
        r4().c().j(getViewLifecycleOwner(), new l(new Function1() { // from class: Dq.x
            public final Object invoke(Object obj) {
                return MediaStoreFragment.B4(this.C, (List) obj);
            }
        }));
        r4().K2().j(getViewLifecycleOwner(), new l(new Function1() { // from class: Dq.y
            public final Object invoke(Object obj) {
                return MediaStoreFragment.C4(this.C, (List) obj);
            }
        }));
    }

    public final void E4() {
        ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new f(null), 3, (Object) null);
    }

    public void F4() {
        List<EnumC3303a> listR0 = r4().R0();
        if (C3304b.b(listR0)) {
            b.Companion companion = com.kakao.talk.core.ui.widget.dialog.b.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.i(contextRequireContext, "requireContext(...)");
            b.a.A(b.Companion.d(companion, contextRequireContext, null, 2, null).e0(Kp.l.D), CollectionsKt.listOf(new C3247k[]{new g(Kp.l.G), new h(Kp.l.I)}), 0, null, null, 14, null).k0();
            return;
        }
        if (C3304b.c(listR0)) {
            r4().o2();
        } else if (C3304b.d(listR0)) {
            r4().p2();
        }
    }

    public final void K4() {
        i4().C();
        r4().T2();
        r4().U2();
    }

    public void T4(float alpha) {
        Qp.c cVar = this.binding;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        cVar.f.setAlpha(alpha);
    }

    public void U4(View contentView) {
        Intrinsics.j(contentView, "contentView");
        Qp.c cVar = this.binding;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        cVar.f.addView(contentView);
    }

    public void V4(boolean isVisible) {
        Qp.c cVar = this.binding;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        FrameLayout frameLayout = cVar.f;
        Intrinsics.i(frameLayout, "footer");
        s50.h.p(frameLayout, isVisible);
    }

    public final void W4() {
        Qp.c cVar = this.binding;
        Qp.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        ConstraintLayout constraintLayout = cVar.b;
        Intrinsics.i(constraintLayout, "emptyView");
        s50.h.o(constraintLayout);
        List<EnumC3303a> listR0 = r4().R0();
        int i2 = C3304b.b(listR0) ? Kp.l.s : C3304b.c(listR0) ? Kp.l.t : Kp.l.u;
        Qp.c cVar3 = this.binding;
        if (cVar3 == null) {
            Intrinsics.B("binding");
            cVar3 = null;
        }
        cVar3.b.setDescriptionText(i2);
        Qp.c cVar4 = this.binding;
        if (cVar4 == null) {
            Intrinsics.B("binding");
            cVar4 = null;
        }
        cVar4.b.F(Kp.l.C, new Function1() { // from class: Dq.G
            public final Object invoke(Object obj) {
                return MediaStoreFragment.X4(this.C, (View) obj);
            }
        });
        Qp.c cVar5 = this.binding;
        if (cVar5 == null) {
            Intrinsics.B("binding");
        } else {
            cVar2 = cVar5;
        }
        RecyclerView recyclerView = cVar2.g;
        Intrinsics.i(recyclerView, "mediaList");
        s50.h.e(recyclerView);
    }

    public final void Y4(int itemCount) {
        Qp.c cVar = this.binding;
        Qp.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        RecyclerView recyclerView = cVar.g;
        Intrinsics.i(recyclerView, "mediaList");
        s50.h.o(recyclerView);
        Qp.c cVar3 = this.binding;
        if (cVar3 == null) {
            Intrinsics.B("binding");
        } else {
            cVar2 = cVar3;
        }
        ConstraintLayout constraintLayout = cVar2.b;
        Intrinsics.i(constraintLayout, "emptyView");
        s50.h.e(constraintLayout);
        f4().c(itemCount >= 200);
    }

    public final void Z4() {
        Qp.c cVar = this.binding;
        Qp.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        ConstraintLayout constraintLayout = cVar.b;
        Intrinsics.i(constraintLayout, "emptyView");
        s50.h.o(constraintLayout);
        Qp.c cVar3 = this.binding;
        if (cVar3 == null) {
            Intrinsics.B("binding");
            cVar3 = null;
        }
        cVar3.b.setDescriptionText(Kp.l.v);
        Qp.c cVar4 = this.binding;
        if (cVar4 == null) {
            Intrinsics.B("binding");
            cVar4 = null;
        }
        cVar4.b.F(Kp.l.w, new Function1() { // from class: Dq.I
            public final Object invoke(Object obj) {
                return MediaStoreFragment.a5(this.C, (View) obj);
            }
        });
        Qp.c cVar5 = this.binding;
        if (cVar5 == null) {
            Intrinsics.B("binding");
        } else {
            cVar2 = cVar5;
        }
        RecyclerView recyclerView = cVar2.g;
        Intrinsics.i(recyclerView, "mediaList");
        s50.h.e(recyclerView);
    }

    public final void b5(float slideOffset) {
        Qp.c cVar = this.binding;
        Qp.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        float height = cVar.f.getHeight() * slideOffset;
        float f2 = this.bottomPaddingForEdgeToEdge * (1.0f - slideOffset);
        Qp.c cVar3 = this.binding;
        if (cVar3 == null) {
            Intrinsics.B("binding");
            cVar3 = null;
        }
        LinearLayout linearLayout = cVar3.h;
        Intrinsics.i(linearLayout, "mediaListContainer");
        int i2 = (int) height;
        linearLayout.setPaddingRelative(linearLayout.getPaddingStart(), linearLayout.getPaddingTop(), linearLayout.getPaddingEnd(), i2);
        Qp.c cVar4 = this.binding;
        if (cVar4 == null) {
            Intrinsics.B("binding");
            cVar4 = null;
        }
        RecyclerView recyclerView = cVar4.g;
        Intrinsics.i(recyclerView, "mediaList");
        recyclerView.setPaddingRelative(recyclerView.getPaddingStart(), recyclerView.getPaddingTop(), recyclerView.getPaddingEnd(), (int) f2);
        Qp.c cVar5 = this.binding;
        if (cVar5 == null) {
            Intrinsics.B("binding");
        } else {
            cVar2 = cVar5;
        }
        LinearLayout linearLayout2 = cVar2.d;
        Intrinsics.i(linearLayout2, "fastscrollContainer");
        linearLayout2.setPaddingRelative(linearLayout2.getPaddingStart(), linearLayout2.getPaddingTop(), linearLayout2.getPaddingEnd(), i2);
    }

    public final void c5(float offset) {
        float fO4 = offset / o4();
        Qp.c cVar = this.binding;
        Qp.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        cVar.i.setTranslationY(o4() - offset);
        Qp.c cVar3 = this.binding;
        if (cVar3 == null) {
            Intrinsics.B("binding");
            cVar3 = null;
        }
        cVar3.i.setAlpha(fO4);
        Qp.c cVar4 = this.binding;
        if (cVar4 == null) {
            Intrinsics.B("binding");
            cVar4 = null;
        }
        LinearLayout linearLayout = cVar4.h;
        Intrinsics.i(linearLayout, "mediaListContainer");
        int i2 = (int) offset;
        linearLayout.setPadding(linearLayout.getPaddingLeft(), i2, linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        Qp.c cVar5 = this.binding;
        if (cVar5 == null) {
            Intrinsics.B("binding");
        } else {
            cVar2 = cVar5;
        }
        LinearLayout linearLayout2 = cVar2.d;
        Intrinsics.i(linearLayout2, "fastscrollContainer");
        linearLayout2.setPadding(linearLayout2.getPaddingLeft(), i2, linearLayout2.getPaddingRight(), linearLayout2.getPaddingBottom());
    }

    /* JADX INFO: renamed from: e4, reason: from getter */
    public final int getDEFAULT_SPAN_COUNT() {
        return this.DEFAULT_SPAN_COUNT;
    }

    public final RecyclerView.o g4() {
        return (RecyclerView.o) this.gridDecoration.getValue();
    }

    public final MediaStoreFragment$gridLayoutManager$2$1 h4() {
        return (MediaStoreFragment$gridLayoutManager$2$1) this.gridLayoutManager.getValue();
    }

    public final C0568U i4() {
        return (C0568U) this.pagingAdapter.getValue();
    }

    public View k4() {
        Qp.c cVar = this.binding;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        RecyclerView recyclerView = cVar.i;
        Intrinsics.i(recyclerView, "previewList");
        return recyclerView;
    }

    public final C0609r l4() {
        return (C0609r) this.selectedPreviewAdapter.getValue();
    }

    public final ValueAnimator m4() {
        Object value = this.selectedPreviewAppearAnimator.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final ValueAnimator n4() {
        Object value = this.selectedPreviewDisappearAnimator.getValue();
        Intrinsics.i(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final int o4() {
        return ((Number) this.selectedPreviewHeight.getValue()).intValue();
    }

    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.j(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        h4().G(p4());
        Qp.c cVar = this.binding;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        RecyclerView recyclerView = cVar.g;
        if (recyclerView.getItemDecorationCount() > 0) {
            recyclerView.removeItemDecoration(g4());
        }
        recyclerView.addItemDecoration(g4());
        recyclerView.setItemViewCacheSize(p4() * this.DEFAULT_CACHE_SIZE);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.j(inflater, "inflater");
        Qp.c cVarC = Qp.c.c(getLayoutInflater());
        this.binding = cVarC;
        if (cVarC == null) {
            Intrinsics.B("binding");
            cVarC = null;
        }
        return cVarC.getRoot();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        u4();
        v4();
        x4();
        z4();
        E4();
        w4();
        A4();
        ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new i(null), 3, (Object) null);
        Qp.c cVar = this.binding;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        i0.H0(cVar.f, new S2.O() { // from class: Dq.w
            public final L0 a(View view2, L0 l0) {
                return MediaStoreFragment.G4(view2, l0);
            }
        });
        Qp.c cVar2 = this.binding;
        if (cVar2 == null) {
            Intrinsics.B("binding");
            cVar2 = null;
        }
        i0.H0(cVar2.g, new S2.O() { // from class: Dq.H
            public final L0 a(View view2, L0 l0) {
                return MediaStoreFragment.H4(this.C, view2, l0);
            }
        });
        Qp.c cVar3 = this.binding;
        if (cVar3 == null) {
            Intrinsics.B("binding");
            cVar3 = null;
        }
        ProtectionLayout root = cVar3.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        S2.h.d(root, 0, 0, 3, null);
    }

    public abstract int p4();

    public final Size q4() {
        Context context = getContext();
        int iL = context != null ? r50.i.a.l(context) / p4() : 0;
        return new Size(iL, iL);
    }

    public abstract AbstractC0571X r4();

    public final void u4() {
        Context contextRequireContext = requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        Qp.c cVar = this.binding;
        Qp.c cVar2 = null;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        RecyclerView recyclerView = cVar.g;
        Intrinsics.i(recyclerView, "mediaList");
        C0612u c0612u = new C0612u(contextRequireContext, recyclerView, i4(), r4());
        Qp.c cVar3 = this.binding;
        if (cVar3 == null) {
            Intrinsics.B("binding");
            cVar3 = null;
        }
        RecyclerView recyclerView2 = cVar3.g;
        recyclerView2.setLayoutManager(h4());
        if (recyclerView2.getItemDecorationCount() > 0) {
            recyclerView2.removeItemDecoration(g4());
        }
        recyclerView2.addItemDecoration(g4());
        recyclerView2.addOnItemTouchListener(c0612u.g());
        recyclerView2.setItemViewCacheSize(p4() * this.DEFAULT_CACHE_SIZE);
        Qp.c cVar4 = this.binding;
        if (cVar4 == null) {
            Intrinsics.B("binding");
        } else {
            cVar2 = cVar4;
        }
        cVar2.g.setAdapter(i4());
    }

    public final void v4() {
        Qp.c cVar = this.binding;
        if (cVar == null) {
            Intrinsics.B("binding");
            cVar = null;
        }
        RecyclerView recyclerView = cVar.i;
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(l4());
        l4().registerAdapterDataObserver(new b());
    }

    public final void w4() {
        G<InterfaceC3309a> gT2 = r4().t2();
        s lifecycle = getLifecycle();
        Intrinsics.i(lifecycle, "<get-lifecycle>(...)");
        uy0.i.Z(uy0.i.e0(androidx.lifecycle.l.b(gT2, lifecycle, (s.b) null, 2, (Object) null), new c(null)), C.a(this));
    }

    public final void x4() {
        r4().v2().j(getViewLifecycleOwner(), new l(new Function1() { // from class: Dq.A
            public final Object invoke(Object obj) {
                return MediaStoreFragment.y4(this.C, (InterfaceC3310b) obj);
            }
        }));
    }

    public final void z4() {
        ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new d(null), 3, (Object) null);
        ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new e(null), 3, (Object) null);
    }
}
