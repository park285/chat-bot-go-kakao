package yr;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: yr.a, reason: from toString */
/* JADX INFO: compiled from: KeypadExtraOptionItemHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, d2 = {"Lyr/a;", "", "", "textResId", "Lkotlin/Function0;", "", "onClick", "<init>", "(ILkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class KeypadExtraOptionItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int textResId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Function0<Unit> onClick;

    public KeypadExtraOptionItem(int i, Function0<Unit> function0) {
        Intrinsics.j(function0, "onClick");
        this.textResId = i;
        this.onClick = function0;
    }

    public final Function0<Unit> a() {
        return this.onClick;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getTextResId() {
        return this.textResId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeypadExtraOptionItem)) {
            return false;
        }
        KeypadExtraOptionItem keypadExtraOptionItem = (KeypadExtraOptionItem) other;
        return this.textResId == keypadExtraOptionItem.textResId && Intrinsics.e(this.onClick, keypadExtraOptionItem.onClick);
    }

    public int hashCode() {
        return (Integer.hashCode(this.textResId) * 31) + this.onClick.hashCode();
    }

    public String toString() {
        return "KeypadExtraOptionItem(textResId=" + this.textResId + ", onClick=" + this.onClick + ")";
    }
}
