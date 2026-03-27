package ry0;

import Bq.MediaStoreImageItem;
import Bq.MediaStoreVideoItem;
import Bq.d;
import Bq.f;
import Bq.g;
import Kp.b;
import android.text.format.DateUtils;
import android.view.ViewGroup;
import androidx.paging.i0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import r50.k;
import vq.EnumC3303a;
import wq.e;
import wq.i;
import wr.c;

/* JADX INFO: renamed from: Dq.U, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MediaStorePagingAdapter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 @2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001ABA\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00152\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010 J\u0017\u0010!\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0003H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u0015H\u0016¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u0015¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u0015¢\u0006\u0004\b,\u0010*J\r\u0010-\u001a\u00020\u000b¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u0015H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00101\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u0015H\u0002¢\u0006\u0004\b1\u00100R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00108R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010+\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u00106R\u0016\u0010;\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00106R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006B"}, d2 = {"LDq/U;", "Landroidx/paging/i0;", "LBq/f;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lwr/c;", "", "Lvq/a;", "acceptedTypes", "Lwq/e;", "itemOptions", "Lkotlin/Function1;", "", "onItemClick", "LDq/j0;", "thumbnailLoadController", "Lwq/i;", "selectionController", "<init>", "(Ljava/util/List;Lwq/e;Lkotlin/jvm/functions/Function1;LDq/j0;Lwq/i;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$F;", "holder", "position", "", "", "payloads", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$F;ILjava/util/List;)V", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "getItemViewType", "(I)I", "onViewRecycled", "(Landroidx/recyclerview/widget/RecyclerView$F;)V", "", "p", "(I)Ljava/lang/String;", "endPosition", "L", "(I)V", "startPosition", "P", "J", "()V", "M", "(II)V", "R", "G", "Ljava/util/List;", "H", "Lwq/e;", "I", "Lkotlin/jvm/functions/Function1;", "LDq/j0;", "K", "Lwq/i;", "prevEndPosition", "", "N", "Z", "unSelectionMode", "O", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0568U extends i0<f, RecyclerView.F> implements c {
    public static final int P = 8;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final List<EnumC3303a> acceptedTypes;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final e itemOptions;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public final Function1<f, Unit> onItemClick;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public final j0 thumbnailLoadController;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public final i selectionController;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public int startPosition;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public int prevEndPosition;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public boolean unSelectionMode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0568U(List<? extends EnumC3303a> list, e eVar, Function1<? super f, Unit> function1, j0 j0Var, i iVar) {
        super(new C0595d(), (CoroutineContext) null, (CoroutineContext) null, 6, (DefaultConstructorMarker) null);
        Intrinsics.j(list, "acceptedTypes");
        Intrinsics.j(eVar, "itemOptions");
        Intrinsics.j(function1, "onItemClick");
        Intrinsics.j(j0Var, "thumbnailLoadController");
        Intrinsics.j(iVar, "selectionController");
        this.acceptedTypes = list;
        this.itemOptions = eVar;
        this.onItemClick = function1;
        this.thumbnailLoadController = j0Var;
        this.selectionController = iVar;
        this.startPosition = -1;
        this.prevEndPosition = -1;
    }

    public final void J() {
        this.unSelectionMode = false;
    }

    public final void L(int endPosition) {
        M(this.startPosition, endPosition);
    }

    public final void M(int startPosition, int endPosition) {
        Object objB;
        IntProgression intProgressionA = k.a(startPosition, endPosition);
        int iG = intProgressionA.g();
        int iJ = intProgressionA.j();
        int iK = intProgressionA.k();
        if ((iK > 0 && iG <= iJ) || (iK < 0 && iJ <= iG)) {
            while (true) {
                try {
                    Result.Companion companion = Result.D;
                    objB = Result.b((f) getItem(iG));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.D;
                    objB = Result.b(ResultKt.a(th));
                }
                if (Result.g(objB)) {
                    objB = null;
                }
                f fVar = (f) objB;
                if (fVar instanceof f.Media) {
                    d mediaItem = ((f.Media) fVar).getMediaItem();
                    boolean zE = this.selectionController.e(mediaItem.getId());
                    boolean z = this.unSelectionMode;
                    if ((z && zE) || (!z && !zE && this.selectionController.c().size() < this.itemOptions.H0().getMaxSelectCount())) {
                        this.selectionController.b(mediaItem);
                    }
                }
                if (iG == iJ) {
                    break;
                } else {
                    iG += iK;
                }
            }
        }
        if (!this.unSelectionMode) {
            R(startPosition, endPosition);
        }
        this.prevEndPosition = endPosition;
    }

    public final void P(int startPosition) {
        Object objB;
        this.startPosition = startPosition;
        this.prevEndPosition = startPosition;
        try {
            Result.Companion companion = Result.D;
            objB = Result.b((f) getItem(startPosition));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.g(objB)) {
            objB = null;
        }
        f fVar = (f) objB;
        if (fVar instanceof f.Media) {
            d mediaItem = ((f.Media) fVar).getMediaItem();
            this.unSelectionMode = this.selectionController.e(mediaItem.getId());
            this.selectionController.b(mediaItem);
        }
    }

    public final void R(int startPosition, int endPosition) {
        int iMin;
        Object objB;
        int i = this.prevEndPosition;
        if (i == -1) {
            return;
        }
        if (startPosition < i && i > endPosition) {
            iMin = Math.max(endPosition + 1, startPosition + 1);
        } else if (startPosition <= i || i >= endPosition) {
            return;
        } else {
            iMin = Math.min(endPosition - 1, startPosition - 1);
        }
        IntProgression intProgressionA = k.a(this.prevEndPosition, iMin);
        int iG = intProgressionA.g();
        int iJ = intProgressionA.j();
        int iK = intProgressionA.k();
        if ((iK <= 0 || iG > iJ) && (iK >= 0 || iJ > iG)) {
            return;
        }
        while (true) {
            try {
                Result.Companion companion = Result.D;
                objB = Result.b((f) getItem(iG));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.D;
                objB = Result.b(ResultKt.a(th));
            }
            if (Result.g(objB)) {
                objB = null;
            }
            f fVar = (f) objB;
            if (fVar instanceof f.Media) {
                f.Media media = (f.Media) fVar;
                if (this.selectionController.e(media.getMediaItem().getId())) {
                    this.selectionController.b(media.getMediaItem());
                }
            }
            if (iG == iJ) {
                return;
            } else {
                iG += iK;
            }
        }
    }

    public int getItemViewType(int position) {
        f fVar = (f) getItem(position);
        if (fVar instanceof f.Media) {
            return ((f.Media) fVar).getMediaItem().getMediaType() == g.IMAGE ? 1 : 2;
        }
        if (fVar instanceof f.b) {
            return 0;
        }
        if (fVar instanceof f.e) {
            return 3;
        }
        if (fVar instanceof f.d) {
            return 4;
        }
        return fVar instanceof f.a ? 5 : -1;
    }

    public void onBindViewHolder(RecyclerView.F holder, int position, List<Object> payloads) {
        d mediaItem;
        Intrinsics.j(holder, "holder");
        Intrinsics.j(payloads, "payloads");
        if (payloads.isEmpty()) {
            super/*androidx.recyclerview.widget.RecyclerView.h*/.onBindViewHolder(holder, position, payloads);
            return;
        }
        for (Object obj : payloads) {
            if (Intrinsics.e(obj, 100)) {
                Object item = getItem(position);
                f.Media media = item instanceof f.Media ? (f.Media) item : null;
                mediaItem = media != null ? media.getMediaItem() : null;
                if (holder instanceof C0602k) {
                    if (mediaItem instanceof MediaStoreImageItem) {
                        ((C0602k) holder).a1((MediaStoreImageItem) mediaItem);
                    }
                } else if ((holder instanceof e0) && (mediaItem instanceof MediaStoreVideoItem)) {
                    ((e0) holder).Y0((MediaStoreVideoItem) mediaItem);
                }
            } else if (Intrinsics.e(obj, 200)) {
                Object item2 = getItem(position);
                f.Media media2 = item2 instanceof f.Media ? (f.Media) item2 : null;
                mediaItem = media2 != null ? media2.getMediaItem() : null;
                if (holder instanceof C0602k) {
                    if (mediaItem instanceof MediaStoreImageItem) {
                        ((C0602k) holder).V0((MediaStoreImageItem) mediaItem);
                    }
                } else if ((holder instanceof e0) && (mediaItem instanceof MediaStoreVideoItem)) {
                    ((e0) holder).T0((MediaStoreVideoItem) mediaItem);
                }
            } else {
                super/*androidx.recyclerview.widget.RecyclerView.h*/.onBindViewHolder(holder, position, payloads);
            }
        }
    }

    public RecyclerView.F onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.j(parent, "parent");
        return viewType != 0 ? viewType != 1 ? viewType != 2 ? viewType != 3 ? viewType != 4 ? viewType != 5 ? C0590Y.INSTANCE.a(parent) : C0592a.INSTANCE.a(parent) : C0597f.INSTANCE.a(parent, this.onItemClick) : C0607p.INSTANCE.a(parent, this.onItemClick) : e0.INSTANCE.a(parent, this.itemOptions, this.onItemClick, this.thumbnailLoadController, this.selectionController) : C0602k.INSTANCE.a(parent, this.itemOptions, this.onItemClick, this.thumbnailLoadController, this.selectionController) : C0594c.INSTANCE.a(parent, this.onItemClick);
    }

    public void onViewRecycled(RecyclerView.F holder) {
        Intrinsics.j(holder, "holder");
        super/*androidx.recyclerview.widget.RecyclerView.h*/.onViewRecycled(holder);
        if (holder instanceof i0) {
            ((i0) holder).C0();
        }
    }

    @Override // wr.c
    public String p(int position) {
        f fVar = (f) getItem(position);
        if (!(fVar instanceof f.Media)) {
            return "";
        }
        String dateTime = DateUtils.formatDateTime(Kp.c.b(b.a), ((f.Media) fVar).getMediaItem().getDateModified() * 1000, 65572);
        Intrinsics.g(dateTime);
        return dateTime;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(RecyclerView.F holder, int position) throws NoWhenBranchMatchedException {
        Intrinsics.j(holder, "holder");
        f fVar = (f) getItem(position);
        if (holder instanceof C0594c) {
            ((C0594c) holder).p0(this.acceptedTypes);
            return;
        }
        if (holder instanceof C0602k) {
            if (fVar instanceof f.Media) {
                f.Media media = (f.Media) fVar;
                if (media.getMediaItem() instanceof MediaStoreImageItem) {
                    ((C0602k) holder).O0((MediaStoreImageItem) media.getMediaItem());
                    return;
                }
                return;
            }
            return;
        }
        if (holder instanceof e0) {
            if (fVar instanceof f.Media) {
                f.Media media2 = (f.Media) fVar;
                if (media2.getMediaItem() instanceof MediaStoreVideoItem) {
                    ((e0) holder).N0((MediaStoreVideoItem) media2.getMediaItem());
                    return;
                }
                return;
            }
            return;
        }
        if (holder instanceof C0597f) {
            ((C0597f) holder).p0();
        } else if (holder instanceof C0607p) {
            ((C0607p) holder).p0();
        }
    }
}
