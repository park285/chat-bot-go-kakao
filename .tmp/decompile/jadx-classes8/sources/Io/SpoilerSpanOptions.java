package Io;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Io.e, reason: from toString */
/* JADX INFO: compiled from: SpoilerSpanOptions.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR!\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b\u001a\u0010$¨\u0006%"}, d2 = {"LIo/e;", "", "", "bgColor", "gradientMaxAlphaPercent", "", "", "revealedMap", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "viewRef", "LIo/d;", "clickParams", "<init>", "(Ljava/lang/Integer;ILjava/util/Map;Ljava/lang/ref/WeakReference;LIo/d;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "b", "I", "c", "Ljava/util/Map;", "d", "()Ljava/util/Map;", "Ljava/lang/ref/WeakReference;", "e", "()Ljava/lang/ref/WeakReference;", "LIo/d;", "()LIo/d;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SpoilerSpanOptions {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Integer bgColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int gradientMaxAlphaPercent;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Map<Integer, Boolean> revealedMap;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final WeakReference<View> viewRef;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final d clickParams;

    public SpoilerSpanOptions() {
        this(null, 0, null, null, null, 31, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getBgColor() {
        return this.bgColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final d getClickParams() {
        return this.clickParams;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getGradientMaxAlphaPercent() {
        return this.gradientMaxAlphaPercent;
    }

    public final Map<Integer, Boolean> d() {
        return this.revealedMap;
    }

    public final WeakReference<View> e() {
        return this.viewRef;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpoilerSpanOptions)) {
            return false;
        }
        SpoilerSpanOptions spoilerSpanOptions = (SpoilerSpanOptions) other;
        return Intrinsics.e(this.bgColor, spoilerSpanOptions.bgColor) && this.gradientMaxAlphaPercent == spoilerSpanOptions.gradientMaxAlphaPercent && Intrinsics.e(this.revealedMap, spoilerSpanOptions.revealedMap) && Intrinsics.e(this.viewRef, spoilerSpanOptions.viewRef) && Intrinsics.e(this.clickParams, spoilerSpanOptions.clickParams);
    }

    public int hashCode() {
        Integer num = this.bgColor;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + Integer.hashCode(this.gradientMaxAlphaPercent)) * 31;
        Map<Integer, Boolean> map = this.revealedMap;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        WeakReference<View> weakReference = this.viewRef;
        int iHashCode3 = (iHashCode2 + (weakReference == null ? 0 : weakReference.hashCode())) * 31;
        d dVar = this.clickParams;
        return iHashCode3 + (dVar != null ? dVar.hashCode() : 0);
    }

    public String toString() {
        return "SpoilerSpanOptions(bgColor=" + this.bgColor + ", gradientMaxAlphaPercent=" + this.gradientMaxAlphaPercent + ", revealedMap=" + this.revealedMap + ", viewRef=" + this.viewRef + ", clickParams=" + this.clickParams + ")";
    }

    public SpoilerSpanOptions(Integer num, int i, Map<Integer, Boolean> map, WeakReference<View> weakReference, d dVar) {
        this.bgColor = num;
        this.gradientMaxAlphaPercent = i;
        this.revealedMap = map;
        this.viewRef = weakReference;
        this.clickParams = dVar;
    }

    public /* synthetic */ SpoilerSpanOptions(Integer num, int i, Map map, WeakReference weakReference, d dVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : num, (i2 & 2) != 0 ? 80 : i, (i2 & 4) != 0 ? null : map, (i2 & 8) != 0 ? null : weakReference, (i2 & 16) != 0 ? null : dVar);
    }
}
