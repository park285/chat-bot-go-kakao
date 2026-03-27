package ry0;

import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import j1.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: P80.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiInitScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class C0876a {
    public static final C0876a a = new C0876a();
    public static Function2<l, Integer, Unit> b = c.c(-2041181247, false, C0114a.C);

    /* JADX INFO: renamed from: P80.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SameCiInitScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0114a implements Function2<l, Integer, Unit> {
        public static final C0114a C = new C0114a();

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-2041181247, i, -1, "com.kakaopay.account.sameci.presentation.ComposableSingletons$SameCiInitScreenKt.lambda-1.<anonymous> (SameCiInitScreen.kt:52)");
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
