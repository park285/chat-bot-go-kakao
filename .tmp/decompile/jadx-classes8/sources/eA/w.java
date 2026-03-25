package eA;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MoimEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u000fB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0019"}, d2 = {"LeA/w;", "LUp/a;", "", "type", "<init>", "(I)V", "", "any", "(ILjava/lang/Object;)V", "Landroid/view/View;", "view", "(ILjava/lang/Object;Landroid/view/View;)V", "", "toString", "()Ljava/lang/String;", "a", "I", "()I", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "c", "Landroid/view/View;", "()Landroid/view/View;", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w extends Up.a {
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object any;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final View view;

    public w(int i) {
        this.type = i;
        this.any = null;
        this.view = null;
    }

    @Override // Up.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public Object getAny() {
        return this.any;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final View getView() {
        return this.view;
    }

    public String toString() {
        return w.class.getSimpleName() + "." + getType() + " " + getAny();
    }

    public w(int i, Object obj) {
        this.type = i;
        this.any = obj;
        this.view = null;
    }

    public w(int i, Object obj, View view) {
        Intrinsics.j(view, "view");
        this.type = i;
        this.any = obj;
        this.view = view;
    }
}
