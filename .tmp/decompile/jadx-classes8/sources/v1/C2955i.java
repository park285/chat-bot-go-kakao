package v1;

import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import j1.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: mr.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdlMenuPopup.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class C2955i {
    public static final C2955i a = new C2955i();
    public static Function2<l, Integer, Unit> b = c.c(-656288203, false, a.C);

    /* JADX INFO: renamed from: mr.i$a */
    /* JADX INFO: compiled from: TdlMenuPopup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Function2<l, Integer, Unit> {
        public static final a C = new a();

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-656288203, i, -1, "com.kakao.talk.core.ui.compose.widget.ComposableSingletons$TdlMenuPopupKt.lambda-1.<anonymous> (TdlMenuPopup.kt:171)");
            }
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public final Function2<l, Integer, Unit> a() {
        return b;
    }
}
