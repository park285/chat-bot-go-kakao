package ry0;

import Bq.MediaStoreVideoItem;
import Bq.f;
import Kp.l;
import P40.a;
import Qp.f;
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
import com.kakao.talk.theme.widget.ThemeTextView;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import s50.h;
import wq.e;
import wq.h;
import wq.i;

/* JADX INFO: compiled from: MediaVideoViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0007\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u0015J\u000f\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001c\u0010\u0012J\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u0015J\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, d2 = {"LDq/e0;", "LDq/i0;", "LBq/e;", "LQp/f;", "binding", "Lwq/e;", "itemOptions", "Lkotlin/Function1;", "LBq/f;", "", "onItemClick", "LDq/j0;", "thumbnailLoadController", "Lwq/i;", "selectionController", "<init>", "(LQp/f;Lwq/e;Lkotlin/jvm/functions/Function1;LDq/j0;Lwq/i;)V", "S0", "()V", "mediaItem", "N0", "(LBq/e;)V", "", "id", "a1", "(Ljava/lang/String;)V", "Y0", "T0", "C0", "P0", "V0", "D", "LQp/f;", "getBinding", "()LQp/f;", "E", "Lwq/e;", "F", "Lkotlin/jvm/functions/Function1;", "G", "LDq/j0;", "H", "Lwq/i;", "I", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e0 extends i0<MediaStoreVideoItem> {

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int J = 8;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final f binding;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final e itemOptions;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Function1<Bq.f, Unit> onItemClick;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final j0 thumbnailLoadController;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final i selectionController;

    /* JADX INFO: renamed from: Dq.e0$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MediaVideoViewHolder.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LDq/e0$a;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "Lwq/e;", "itemOptions", "Lkotlin/Function1;", "LBq/f;", "", "onItemClick", "LDq/j0;", "thumbnailLoadController", "Lwq/i;", "selectionController", "LDq/e0;", "a", "(Landroid/view/ViewGroup;Lwq/e;Lkotlin/jvm/functions/Function1;LDq/j0;Lwq/i;)LDq/e0;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e0 a(ViewGroup parent, e itemOptions, Function1<? super Bq.f, Unit> onItemClick, j0 thumbnailLoadController, i selectionController) {
            Intrinsics.j(parent, "parent");
            Intrinsics.j(itemOptions, "itemOptions");
            Intrinsics.j(onItemClick, "onItemClick");
            Intrinsics.j(thumbnailLoadController, "thumbnailLoadController");
            Intrinsics.j(selectionController, "selectionController");
            f fVarC = f.c(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.i(fVarC, "inflate(...)");
            return new e0(fVarC, itemOptions, onItemClick, thumbnailLoadController, selectionController);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public e0(f fVar, e eVar, Function1<? super Bq.f, Unit> function1, j0 j0Var, i iVar) {
        Intrinsics.j(fVar, "binding");
        Intrinsics.j(eVar, "itemOptions");
        Intrinsics.j(function1, "onItemClick");
        Intrinsics.j(j0Var, "thumbnailLoadController");
        Intrinsics.j(iVar, "selectionController");
        ConstraintLayout root = fVar.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        super(root);
        this.binding = fVar;
        this.itemOptions = eVar;
        this.onItemClick = function1;
        this.thumbnailLoadController = j0Var;
        this.selectionController = iVar;
    }

    public static final Unit O0(e0 e0Var, MediaStoreVideoItem mediaStoreVideoItem) {
        ImageView imageView = e0Var.binding.e;
        Intrinsics.i(imageView, "error");
        h.o(imageView);
        e0Var.thumbnailLoadController.c(String.valueOf(mediaStoreVideoItem.getId()));
        return Unit.a;
    }

    public static final Unit Q0(e0 e0Var, MediaStoreVideoItem mediaStoreVideoItem, View view) {
        Intrinsics.j(view, "it");
        e0Var.onItemClick.invoke(new f.Media(mediaStoreVideoItem));
        return Unit.a;
    }

    public static final Unit R0(e0 e0Var, MediaStoreVideoItem mediaStoreVideoItem, View view) {
        Intrinsics.j(view, "it");
        e0Var.selectionController.a(e0Var.getBindingAdapterPosition(), mediaStoreVideoItem);
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void S0() throws NoWhenBranchMatchedException {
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

    public static final Unit W0(e0 e0Var, MediaStoreVideoItem mediaStoreVideoItem) {
        e0Var.selectionController.a(e0Var.getBindingAdapterPosition(), mediaStoreVideoItem);
        return Unit.a;
    }

    public static final Unit X0(e0 e0Var, MediaStoreVideoItem mediaStoreVideoItem) {
        e0Var.onItemClick.invoke(new f.Media(mediaStoreVideoItem));
        return Unit.a;
    }

    @Override // ry0.i0
    public void C0() {
        b.w(this.binding.l).n(this.binding.l);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void N0(final MediaStoreVideoItem mediaItem) throws NoWhenBranchMatchedException {
        Intrinsics.j(mediaItem, "mediaItem");
        ((RecyclerView.F) this).itemView.setTag(mediaItem.j());
        if (this.thumbnailLoadController.a(String.valueOf(mediaItem.getId()))) {
            ImageView imageView = this.binding.e;
            Intrinsics.i(imageView, "error");
            s50.h.o(imageView);
        } else {
            ImageView imageView2 = this.binding.e;
            Intrinsics.i(imageView2, "error");
            s50.h.e(imageView2);
            ImageView imageView3 = this.binding.l;
            Intrinsics.i(imageView3, "thumbnail");
            B0(imageView3, mediaItem, new Function0() { // from class: Dq.b0
                public final Object invoke() {
                    return e0.O0(this.C, mediaItem);
                }
            });
        }
        S0();
        a1(String.valueOf(mediaItem.getId()));
        Y0(mediaItem);
        T0(mediaItem);
        P0(mediaItem);
        V0(mediaItem);
        LinearLayout linearLayout = this.binding.k;
        Intrinsics.i(linearLayout, "spreadIndicator");
        s50.h.p(linearLayout, this.itemOptions.G());
        if (mediaItem.getDuration() <= -1) {
            ThemeTextView themeTextView = this.binding.d;
            Intrinsics.i(themeTextView, "duration");
            s50.h.e(themeTextView);
            return;
        }
        ThemeTextView themeTextView2 = this.binding.d;
        Intrinsics.i(themeTextView2, "duration");
        s50.h.o(themeTextView2);
        ThemeTextView themeTextView3 = this.binding.d;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(Locale.US, "%01d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(mediaItem.getDuration() / 60), Integer.valueOf(mediaItem.getDuration() % 60)}, 2));
        Intrinsics.i(str, "format(...)");
        themeTextView3.setText(str);
    }

    public final void P0(final MediaStoreVideoItem mediaItem) {
        LinearLayout linearLayout = this.binding.k;
        Intrinsics.i(linearLayout, "spreadIndicator");
        s50.h.m(linearLayout, 0L, new Function1() { // from class: Dq.c0
            public final Object invoke(Object obj) {
                return e0.Q0(this.C, mediaItem, (View) obj);
            }
        }, 1, (Object) null);
        ConstraintLayout root = this.binding.getRoot();
        Intrinsics.i(root, "getRoot(...)");
        s50.h.m(root, 0L, new Function1() { // from class: Dq.d0
            public final Object invoke(Object obj) {
                return e0.R0(this.C, mediaItem, (View) obj);
            }
        }, 1, (Object) null);
    }

    public void T0(MediaStoreVideoItem mediaItem) {
        Intrinsics.j(mediaItem, "mediaItem");
        ImageView imageView = this.binding.c;
        Intrinsics.i(imageView, "cmtIndicator");
        s50.h.p(imageView, this.itemOptions.B0(String.valueOf(mediaItem.getId())));
        V0(mediaItem);
    }

    public final void V0(final MediaStoreVideoItem mediaItem) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str = String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(mediaItem.getDuration() / 360), Integer.valueOf(mediaItem.getDuration() / 60), Integer.valueOf(mediaItem.getDuration() % 60)}, 3));
        Intrinsics.i(str, "format(...)");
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
        sb.append(((RecyclerView.F) this).itemView.getContext().getString(l.H));
        sb.append(", ");
        sb.append(((RecyclerView.F) this).itemView.getContext().getString(l.e) + " " + str);
        ((RecyclerView.F) this).itemView.setContentDescription(sb.toString());
        a aVar = a.a;
        View view = ((RecyclerView.F) this).itemView;
        Intrinsics.i(view, "itemView");
        a.p(aVar, view, (String) null, 2, (Object) null);
        u0(this.selectionController.e(mediaItem.getId()), new Function0() { // from class: Dq.Z
            public final Object invoke() {
                return e0.W0(this.C, mediaItem);
            }
        }, new Function0() { // from class: Dq.a0
            public final Object invoke() {
                return e0.X0(this.C, mediaItem);
            }
        });
    }

    public void Y0(MediaStoreVideoItem mediaItem) {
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
        V0(mediaItem);
    }

    public void a1(String id) {
        Intrinsics.j(id, "id");
        View view = this.binding.i;
        Intrinsics.i(view, "sentMediaIndicator");
        s50.h.p(view, this.itemOptions.L0(id));
    }
}
