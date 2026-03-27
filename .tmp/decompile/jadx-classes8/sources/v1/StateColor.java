package v1;

import R1.b;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import v1.I;

/* JADX INFO: renamed from: mr.j, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: TdButton.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0010\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00112\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 ¨\u0006#"}, d2 = {"Lmr/j;", "", "", "normalColorId", "disabledColorId", "pressedColorId", "", "normalColorAlpha", "pressedColorAlpha", "disabledColorAlpha", "<init>", "(IILjava/lang/Integer;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V", "Lv1/I;", "c", "(Landroidx/compose/runtime/l;I)J", "d", "a", "", "enabled", "pressed", "b", "(ZZLandroidx/compose/runtime/l;I)J", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "Ljava/lang/Integer;", "Ljava/lang/Float;", "e", "f", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StateColor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int normalColorId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int disabledColorId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer pressedColorId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Float normalColorAlpha;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Float pressedColorAlpha;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final Float disabledColorAlpha;

    public StateColor(int i, int i2, Integer num, Float f, Float f2, Float f3) {
        this.normalColorId = i;
        this.disabledColorId = i2;
        this.pressedColorId = num;
        this.normalColorAlpha = f;
        this.pressedColorAlpha = f2;
        this.disabledColorAlpha = f3;
    }

    public final long a(l lVar, int i) {
        if (o.L()) {
            o.U(-2049398367, i, -1, "com.kakao.talk.core.ui.compose.widget.StateColor.disabledColor (TdButton.kt:323)");
        }
        long jA = b.a(this.disabledColorId, lVar, 0);
        Float f = this.disabledColorAlpha;
        if (f != null) {
            jA = I.o(jA, f.floatValue(), 0.0f, 0.0f, 0.0f, 14, (Object) null);
        }
        if (o.L()) {
            o.T();
        }
        return jA;
    }

    public final long b(boolean z, boolean z2, l lVar, int i) {
        long jC;
        if (o.L()) {
            o.U(1298103501, i, -1, "com.kakao.talk.core.ui.compose.widget.StateColor.getColorByState (TdButton.kt:332)");
        }
        if (!z) {
            long jA = a(lVar, (i >> 6) & 14);
            if (o.L()) {
                o.T();
            }
            return jA;
        }
        if (z2) {
            lVar.s(-1816509006);
            jC = d(lVar, (i >> 6) & 14);
            lVar.p();
        } else {
            lVar.s(-1816465389);
            jC = c(lVar, (i >> 6) & 14);
            lVar.p();
        }
        if (o.L()) {
            o.T();
        }
        return jC;
    }

    public final long c(l lVar, int i) {
        if (o.L()) {
            o.U(452710028, i, -1, "com.kakao.talk.core.ui.compose.widget.StateColor.normalColor (TdButton.kt:305)");
        }
        long jA = b.a(this.normalColorId, lVar, 0);
        Float f = this.normalColorAlpha;
        if (f != null) {
            jA = I.o(jA, f.floatValue(), 0.0f, 0.0f, 0.0f, 14, (Object) null);
        }
        if (o.L()) {
            o.T();
        }
        return jA;
    }

    public final long d(l lVar, int i) {
        if (o.L()) {
            o.U(-1034266005, i, -1, "com.kakao.talk.core.ui.compose.widget.StateColor.pressedColor (TdButton.kt:314)");
        }
        Integer num = this.pressedColorId;
        long jA = b.a(num != null ? num.intValue() : this.normalColorId, lVar, 0);
        Float f = this.pressedColorAlpha;
        if (f != null) {
            jA = I.o(jA, f.floatValue(), 0.0f, 0.0f, 0.0f, 14, (Object) null);
        }
        if (o.L()) {
            o.T();
        }
        return jA;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StateColor)) {
            return false;
        }
        StateColor stateColor = (StateColor) other;
        return this.normalColorId == stateColor.normalColorId && this.disabledColorId == stateColor.disabledColorId && Intrinsics.e(this.pressedColorId, stateColor.pressedColorId) && Intrinsics.e(this.normalColorAlpha, stateColor.normalColorAlpha) && Intrinsics.e(this.pressedColorAlpha, stateColor.pressedColorAlpha) && Intrinsics.e(this.disabledColorAlpha, stateColor.disabledColorAlpha);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.normalColorId) * 31) + Integer.hashCode(this.disabledColorId)) * 31;
        Integer num = this.pressedColorId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.normalColorAlpha;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.pressedColorAlpha;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.disabledColorAlpha;
        return iHashCode4 + (f3 != null ? f3.hashCode() : 0);
    }

    public String toString() {
        return "StateColor(normalColorId=" + this.normalColorId + ", disabledColorId=" + this.disabledColorId + ", pressedColorId=" + this.pressedColorId + ", normalColorAlpha=" + this.normalColorAlpha + ", pressedColorAlpha=" + this.pressedColorAlpha + ", disabledColorAlpha=" + this.disabledColorAlpha + ")";
    }

    public /* synthetic */ StateColor(int i, int i2, Integer num, Float f, Float f2, Float f3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? null : num, (i3 & 8) != 0 ? null : f, (i3 & 16) != 0 ? null : f2, (i3 & 32) != 0 ? null : f3);
    }
}
