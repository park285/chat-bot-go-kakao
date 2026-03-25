package ry0;

import Bq.MediaStoreImageItem;
import Bq.f;
import Kp.l;
import Qp.d;
import android.content.Context;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.b;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rx0.a;
import ry0.A0;
import ry0.C0602k;
import ry0.J0;
import ry0.N;
import ry0.O;
import ry0.d0;
import s50.h;
import wq.e;
import wq.h;
import wq.i;

/* JADX INFO: renamed from: Dq.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaPhotoViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0013J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001a\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u0013J\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, d2 = {"LDq/k;", "LDq/i0;", "LBq/c;", "LQp/d;", "binding", "Lwq/e;", "itemOptions", "Lkotlin/Function1;", "LBq/f;", "", "onItemClick", "LDq/j0;", "thumbnailLoadController", "Lwq/i;", "selectionController", "<init>", "(LQp/d;Lwq/e;Lkotlin/jvm/functions/Function1;LDq/j0;Lwq/i;)V", "mediaItem", "O0", "(LBq/c;)V", "", "id", "b1", "(Ljava/lang/String;)V", "a1", "V0", "C0", "()V", "T0", "Q0", "W0", "D", "LQp/d;", "P0", "()LQp/d;", "E", "Lwq/e;", "F", "Lkotlin/jvm/functions/Function1;", "G", "LDq/j0;", "H", "Lwq/i;", "Lry0/A0;", "I", "Lry0/A0;", "gifJob", "J", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0602k extends i0<MediaStoreImageItem> {

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int K = 8;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final d binding;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final e itemOptions;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Function1<f, Unit> onItemClick;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final j0 thumbnailLoadController;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final i selectionController;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public A0 gifJob;

    /* JADX INFO: renamed from: Dq.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MediaPhotoViewHolder.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LDq/k$a;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "Lwq/e;", "itemOptions", "Lkotlin/Function1;", "LBq/f;", "", "onItemClick", "LDq/j0;", "thumbnailLoadController", "Lwq/i;", "selectionController", "LDq/k;", "a", "(Landroid/view/ViewGroup;Lwq/e;Lkotlin/jvm/functions/Function1;LDq/j0;Lwq/i;)LDq/k;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C0602k a(ViewGroup parent, e itemOptions, Function1<? super f, Unit> onItemClick, j0 thumbnailLoadController, i selectionController) {
            Intrinsics.j(parent, "parent");
            Intrinsics.j(itemOptions, "itemOptions");
            Intrinsics.j(onItemClick, "onItemClick");
            Intrinsics.j(thumbnailLoadController, "thumbnailLoadController");
            Intrinsics.j(selectionController, "selectionController");
            d dVarC = d.c(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.i(dVarC, "inflate(...)");
            return new C0602k(dVarC, itemOptions, onItemClick, thumbnailLoadController, selectionController);
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: Dq.k$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: MediaPhotoViewHolder.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaPhotoViewHolder$bind$1", f = "MediaPhotoViewHolder.kt", l = {38}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ MediaStoreImageItem D;
        public final /* synthetic */ C0602k E;

        /* JADX INFO: renamed from: Dq.k$b$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: MediaPhotoViewHolder.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.media.ui.MediaPhotoViewHolder$bind$1$1", f = "MediaPhotoViewHolder.kt", l = {}, m = "invokeSuspend")
        public static final class C0013a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C0602k D;
            public final /* synthetic */ MediaStoreImageItem E;
            public final /* synthetic */ boolean F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0013a(C0602k c0602k, MediaStoreImageItem mediaStoreImageItem, boolean z, Continuation<? super C0013a> continuation) {
                super(2, continuation);
                this.D = c0602k;
                this.E = mediaStoreImageItem;
                this.F = z;
            }

            public static final Unit j(C0602k c0602k, MediaStoreImageItem mediaStoreImageItem) {
                ImageView imageView = c0602k.getBinding().d;
                Intrinsics.i(imageView, "error");
                h.o(imageView);
                c0602k.thumbnailLoadController.c(String.valueOf(mediaStoreImageItem.getId()));
                return Unit.a;
            }

            public static final Unit l(C0602k c0602k, MediaStoreImageItem mediaStoreImageItem) {
                ImageView imageView = c0602k.getBinding().d;
                Intrinsics.i(imageView, "error");
                h.o(imageView);
                c0602k.thumbnailLoadController.c(String.valueOf(mediaStoreImageItem.getId()));
                return Unit.a;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0013a(this.D, this.E, this.F, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                if (this.D.thumbnailLoadController.a(String.valueOf(this.E.getId()))) {
                    ImageView imageView = this.D.getBinding().d;
                    Intrinsics.i(imageView, "error");
                    h.o(imageView);
                } else {
                    ImageView imageView2 = this.D.getBinding().d;
                    Intrinsics.i(imageView2, "error");
                    h.e(imageView2);
                    if (this.F) {
                        C0602k c0602k = this.D;
                        ImageView imageView3 = c0602k.getBinding().l;
                        Intrinsics.i(imageView3, "thumbnail");
                        MediaStoreImageItem mediaStoreImageItem = this.E;
                        Size sizeB = this.D.thumbnailLoadController.b();
                        final C0602k c0602k2 = this.D;
                        final MediaStoreImageItem mediaStoreImageItem2 = this.E;
                        c0602k.x0(imageView3, mediaStoreImageItem, sizeB, new Function0() { // from class: Dq.l
                            public final Object invoke() {
                                return C0602k.M.C0013a.j(c0602k2, mediaStoreImageItem2);
                            }
                        });
                    } else {
                        C0602k c0602k3 = this.D;
                        ImageView imageView4 = c0602k3.getBinding().l;
                        Intrinsics.i(imageView4, "thumbnail");
                        final MediaStoreImageItem mediaStoreImageItem3 = this.E;
                        final C0602k c0602k4 = this.D;
                        c0602k3.B0(imageView4, mediaStoreImageItem3, new Function0() { // from class: Dq.m
                            public final Object invoke() {
                                return C0602k.M.C0013a.l(c0602k4, mediaStoreImageItem3);
                            }
                        });
                    }
                }
                ImageView imageView5 = this.D.getBinding().e;
                Intrinsics.i(imageView5, "gifIndicator");
                h.p(imageView5, this.F);
                this.D.Q0(this.E);
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(MediaStoreImageItem mediaStoreImageItem, C0602k c0602k, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = mediaStoreImageItem;
            this.E = c0602k;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                MediaStoreImageItem mediaStoreImageItem = this.D;
                Context context = ((RecyclerView.F) this.E).itemView.getContext();
                Intrinsics.i(context, "getContext(...)");
                boolean zE = mediaStoreImageItem.e(context);
                J0 j0C = d0.c();
                C0013a c0013a = new C0013a(this.E, this.D, zE, null);
                this.C = 1;
                if (i.g(j0C, c0013a, this) == objF) {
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

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C0602k(d dVar, e eVar, Function1<? super f, Unit> function1, j0 j0Var, i iVar) {
        Intrinsics.j(dVar, "binding");
        Intrinsics.j(eVar, "itemOptions");
        Intrinsics.j(function1, "onItemClick");
        Intrinsics.j(j0Var, "thumbnailLoadController");
        Intrinsics.j(iVar, "selectionController");
        ConstraintLayout root = dVar.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        super(root);
        this.binding = dVar;
        this.itemOptions = eVar;
        this.onItemClick = function1;
        this.thumbnailLoadController = j0Var;
        this.selectionController = iVar;
    }

    public static final Unit R0(C0602k c0602k, MediaStoreImageItem mediaStoreImageItem, View view) {
        Intrinsics.j(view, "it");
        c0602k.onItemClick.invoke(new f.Media(mediaStoreImageItem));
        return Unit.a;
    }

    public static final Unit S0(C0602k c0602k, MediaStoreImageItem mediaStoreImageItem, View view) {
        Intrinsics.j(view, "it");
        c0602k.selectionController.a(c0602k.getBindingAdapterPosition(), mediaStoreImageItem);
        return Unit.a;
    }

    public static final Unit X0(C0602k c0602k, MediaStoreImageItem mediaStoreImageItem) {
        c0602k.selectionController.a(c0602k.getBindingAdapterPosition(), mediaStoreImageItem);
        return Unit.a;
    }

    public static final Unit Y0(C0602k c0602k, MediaStoreImageItem mediaStoreImageItem) {
        c0602k.onItemClick.invoke(new f.Media(mediaStoreImageItem));
        return Unit.a;
    }

    @Override // ry0.i0
    public void C0() {
        b.w(this.binding.l).n(this.binding.l);
        A0 a0 = this.gifJob;
        if (a0 != null) {
            A0.a.a(a0, (CancellationException) null, 1, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void O0(MediaStoreImageItem mediaItem) throws NoWhenBranchMatchedException {
        Intrinsics.j(mediaItem, "mediaItem");
        this.gifJob = i.d(N.a(d0.b()), (CoroutineContext) null, (O) null, new M(mediaItem, this, null), 3, (Object) null);
        T0();
        b1(String.valueOf(mediaItem.getId()));
        a1(mediaItem);
        V0(mediaItem);
        W0(mediaItem);
        LinearLayout linearLayout = this.binding.k;
        Intrinsics.i(linearLayout, "spreadIndicator");
        h.p(linearLayout, this.itemOptions.G());
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public final d getBinding() {
        return this.binding;
    }

    public final void Q0(final MediaStoreImageItem mediaItem) {
        LinearLayout linearLayout = this.binding.k;
        Intrinsics.i(linearLayout, "spreadIndicator");
        h.m(linearLayout, 0L, new Function1() { // from class: Dq.i
            public final Object invoke(Object obj) {
                return C0602k.R0(this.C, mediaItem, (View) obj);
            }
        }, 1, (Object) null);
        ConstraintLayout root = this.binding.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        h.m(root, 0L, new Function1() { // from class: Dq.j
            public final Object invoke(Object obj) {
                return C0602k.S0(this.C, mediaItem, (View) obj);
            }
        }, 1, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void T0() throws NoWhenBranchMatchedException {
        wq.h hVarH0 = this.itemOptions.H0();
        if (hVarH0 instanceof h.MultiOrderSelect) {
            TextView textView = this.binding.h;
            Intrinsics.i(textView, "selectOrder");
            s50.h.o(textView);
            AppCompatCheckBox appCompatCheckBox = this.binding.f;
            Intrinsics.i(appCompatCheckBox, "selectCheckbox");
            s50.h.e(appCompatCheckBox);
            return;
        }
        if (!Intrinsics.e(hVarH0, h.b.b)) {
            throw new NoWhenBranchMatchedException();
        }
        TextView textView2 = this.binding.h;
        Intrinsics.i(textView2, "selectOrder");
        s50.h.e(textView2);
        AppCompatCheckBox appCompatCheckBox2 = this.binding.f;
        Intrinsics.i(appCompatCheckBox2, "selectCheckbox");
        s50.h.e(appCompatCheckBox2);
    }

    public void V0(MediaStoreImageItem mediaItem) {
        Intrinsics.j(mediaItem, "mediaItem");
        ImageView imageView = this.binding.c;
        Intrinsics.i(imageView, "cmtIndicator");
        s50.h.p(imageView, this.itemOptions.B0(String.valueOf(mediaItem.getId())));
        W0(mediaItem);
    }

    public final void W0(final MediaStoreImageItem mediaItem) {
        StringBuilder sb = new StringBuilder();
        if ((this.itemOptions.H0() instanceof h.MultiOrderSelect) && this.selectionController.e(mediaItem.getId())) {
            sb.append(((RecyclerView.F) this).itemView.getContext().getString(l.l, String.valueOf(this.selectionController.d(mediaItem.getId()))));
            sb.append(", ");
        }
        if (this.itemOptions.L0(String.valueOf(mediaItem.getId()))) {
            sb.append(((RecyclerView.F) this).itemView.getContext().getString(l.m));
            sb.append(", ");
        }
        if (this.itemOptions.B0(String.valueOf(mediaItem.getId()))) {
            sb.append(((RecyclerView.F) this).itemView.getContext().getString(l.k));
            sb.append(", ");
        }
        sb.append(w0(mediaItem.getDateModified()));
        sb.append(", ");
        sb.append(((RecyclerView.F) this).itemView.getContext().getString(l.E));
        ((RecyclerView.F) this).itemView.setContentDescription(sb.toString());
        P40.a aVar = P40.a.a;
        View view = ((RecyclerView.F) this).itemView;
        Intrinsics.i(view, "itemView");
        P40.a.p(aVar, view, (String) null, 2, (Object) null);
        u0(this.selectionController.e(mediaItem.getId()), new Function0() { // from class: Dq.g
            public final Object invoke() {
                return C0602k.X0(this.C, mediaItem);
            }
        }, new Function0() { // from class: Dq.h
            public final Object invoke() {
                return C0602k.Y0(this.C, mediaItem);
            }
        });
    }

    public void a1(MediaStoreImageItem mediaItem) {
        Intrinsics.j(mediaItem, "mediaItem");
        boolean zE = this.selectionController.e(mediaItem.getId());
        View view = this.binding.g;
        Intrinsics.i(view, "selectMask");
        s50.h.p(view, zE);
        if (this.itemOptions.H0() instanceof h.MultiOrderSelect) {
            this.binding.h.setSelected(zE);
            this.binding.h.setText(zE ? String.valueOf(this.selectionController.d(mediaItem.getId())) : "");
        } else {
            this.itemOptions.H0();
        }
        W0(mediaItem);
    }

    public void b1(String id) {
        Intrinsics.j(id, "id");
        View view = this.binding.i;
        Intrinsics.i(view, "sentMediaIndicator");
        s50.h.p(view, this.itemOptions.L0(id));
    }
}
