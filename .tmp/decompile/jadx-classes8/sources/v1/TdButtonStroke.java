package v1;

import j2.h;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: mr.J, reason: from toString */
/* JADX INFO: compiled from: TdButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lmr/J;", "", "Lmr/j;", "strokeColor", "Lj2/h;", "strokeWidth", "<init>", "(Lmr/j;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lmr/j;", "()Lmr/j;", "b", "F", "()F", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class TdButtonStroke {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final StateColor strokeColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final float strokeWidth;

    public /* synthetic */ TdButtonStroke(StateColor stateColor, float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(stateColor, f);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final StateColor getStrokeColor() {
        return this.strokeColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TdButtonStroke)) {
            return false;
        }
        TdButtonStroke tdButtonStroke = (TdButtonStroke) other;
        return Intrinsics.e(this.strokeColor, tdButtonStroke.strokeColor) && h.i(this.strokeWidth, tdButtonStroke.strokeWidth);
    }

    public int hashCode() {
        return (this.strokeColor.hashCode() * 31) + h.j(this.strokeWidth);
    }

    public String toString() {
        return "TdButtonStroke(strokeColor=" + this.strokeColor + ", strokeWidth=" + h.k(this.strokeWidth) + ")";
    }

    public TdButtonStroke(StateColor stateColor, float f) {
        Intrinsics.j(stateColor, "strokeColor");
        this.strokeColor = stateColor;
        this.strokeWidth = f;
    }

    public /* synthetic */ TdButtonStroke(StateColor stateColor, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(stateColor, (i & 2) != 0 ? h.g(1) : f, null);
    }
}
