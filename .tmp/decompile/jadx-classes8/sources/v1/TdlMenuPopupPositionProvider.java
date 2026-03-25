package v1;

import j2.n;
import j2.o;
import j2.p;
import j2.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o2.r;

/* JADX INFO: renamed from: mr.T0, reason: from toString */
/* JADX INFO: compiled from: TdlMenuPopup.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R)\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lmr/T0;", "Lo2/r;", "Lj2/n;", "tdlMenuPopupDefaultOffset", "contentOffset", "Lkotlin/Function2;", "Lj2/p;", "", "onPositionCalculated", "<init>", "(JJLkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "anchorBounds", "Lj2/r;", "windowSize", "Lj2/t;", "layoutDirection", "popupContentSize", "a", "(Lj2/p;JLj2/t;J)J", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getTdlMenuPopupDefaultOffset-nOcc-ac", "()J", "b", "getContentOffset-nOcc-ac", "c", "Lkotlin/jvm/functions/Function2;", "getOnPositionCalculated", "()Lkotlin/jvm/functions/Function2;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TdlMenuPopupPositionProvider implements r {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long tdlMenuPopupDefaultOffset;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long contentOffset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Function2<p, p, Unit> onPositionCalculated;

    public /* synthetic */ TdlMenuPopupPositionProvider(long j, long j2, Function2 function2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, function2);
    }

    public long a(p anchorBounds, long windowSize, t layoutDirection, long popupContentSize) {
        Intrinsics.j(anchorBounds, "anchorBounds");
        Intrinsics.j(layoutDirection, "layoutDirection");
        int iJ = anchorBounds.h() <= j2.r.g(windowSize) / 2 ? n.j(this.tdlMenuPopupDefaultOffset) - n.j(this.contentOffset) : (((-j2.r.g(popupContentSize)) + anchorBounds.m()) - n.j(this.tdlMenuPopupDefaultOffset)) + n.j(this.contentOffset);
        int iK = anchorBounds.k() <= j2.r.f(windowSize) / 2 ? (-n.k(this.tdlMenuPopupDefaultOffset)) + n.k(this.contentOffset) : (((-Math.min(j2.r.f(popupContentSize), (int) (j2.r.f(windowSize) * 0.7f))) - anchorBounds.g()) + n.k(this.tdlMenuPopupDefaultOffset)) - n.k(this.contentOffset);
        int iH = anchorBounds.h() + iJ;
        int iE = anchorBounds.e() + iK;
        this.onPositionCalculated.invoke(anchorBounds, new p(iH, iE, j2.r.g(popupContentSize) + iH, j2.r.f(popupContentSize) + iE));
        return o.a(iH, iE);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TdlMenuPopupPositionProvider)) {
            return false;
        }
        TdlMenuPopupPositionProvider tdlMenuPopupPositionProvider = (TdlMenuPopupPositionProvider) other;
        return n.i(this.tdlMenuPopupDefaultOffset, tdlMenuPopupPositionProvider.tdlMenuPopupDefaultOffset) && n.i(this.contentOffset, tdlMenuPopupPositionProvider.contentOffset) && Intrinsics.e(this.onPositionCalculated, tdlMenuPopupPositionProvider.onPositionCalculated);
    }

    public int hashCode() {
        return (((n.l(this.tdlMenuPopupDefaultOffset) * 31) + n.l(this.contentOffset)) * 31) + this.onPositionCalculated.hashCode();
    }

    public String toString() {
        return "TdlMenuPopupPositionProvider(tdlMenuPopupDefaultOffset=" + n.o(this.tdlMenuPopupDefaultOffset) + ", contentOffset=" + n.o(this.contentOffset) + ", onPositionCalculated=" + this.onPositionCalculated + ")";
    }

    public TdlMenuPopupPositionProvider(long j, long j2, Function2<? super p, ? super p, Unit> function2) {
        Intrinsics.j(function2, "onPositionCalculated");
        this.tdlMenuPopupDefaultOffset = j;
        this.contentOffset = j2;
        this.onPositionCalculated = function2;
    }
}
