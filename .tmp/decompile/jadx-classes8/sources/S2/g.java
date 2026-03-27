package S2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PopupMenuItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "title", "Lkotlin/Function0;", "", "onclick", "Ljr/f;", "a", "(ILkotlin/jvm/functions/Function0;)Ljr/f;", "ui_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class g {

    /* JADX INFO: compiled from: PopupMenuItem.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"jr/g$a", "Ljr/f;", "", "onClick", "()V", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends f {
        public final /* synthetic */ Function0<Unit> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, Function0<Unit> function0) {
            super(i, 0, 2, (DefaultConstructorMarker) null);
            this.d = function0;
        }

        @Override // S2.d
        public void onClick() {
            this.d.invoke();
        }
    }

    public static final f a(int i, Function0<Unit> function0) {
        Intrinsics.j(function0, "onclick");
        return new a(i, function0);
    }
}
