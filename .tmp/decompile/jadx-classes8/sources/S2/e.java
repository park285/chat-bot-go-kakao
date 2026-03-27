package S2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ry0.C3247k;

/* JADX INFO: compiled from: MenuItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"", "title", "Lkotlin/Function0;", "", "onclick", "Lsr/k;", "a", "(ILkotlin/jvm/functions/Function0;)Lsr/k;", "", "b", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lsr/k;", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e {

    /* JADX INFO: compiled from: MenuItem.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jr/e$a", "Lsr/k;", "", "onClick", "()V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends C3247k {
        public final /* synthetic */ Function0<Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, Function0<Unit> function0) {
            super(i, null, 2, null);
            this.a = function0;
        }

        @Override // ry0.C3247k, S2.d
        public void onClick() {
            this.a.invoke();
        }
    }

    /* JADX INFO: compiled from: MenuItem.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jr/e$b", "Lsr/k;", "", "onClick", "()V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends C3247k {
        public final /* synthetic */ Function0<Unit> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Function0<Unit> function0) {
            super(0, str, 1, null);
            this.a = function0;
        }

        @Override // ry0.C3247k, S2.d
        public void onClick() {
            this.a.invoke();
        }
    }

    public static final C3247k a(int i, Function0<Unit> function0) {
        Intrinsics.j(function0, "onclick");
        return new a(i, function0);
    }

    public static final C3247k b(String str, Function0<Unit> function0) {
        Intrinsics.j(str, "title");
        Intrinsics.j(function0, "onclick");
        return new b(str, function0);
    }
}
