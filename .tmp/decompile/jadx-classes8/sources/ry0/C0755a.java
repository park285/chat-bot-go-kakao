package ry0;

import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.navigation.d;
import j1.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import ry0.C0980c;
import x0.b;

/* JADX INFO: renamed from: J80.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiNavHost.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class C0755a {
    public static final C0755a a = new C0755a();
    public static Function4<b, d, l, Integer, Unit> b = c.c(-456610465, false, C0057a.C);

    /* JADX INFO: renamed from: J80.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SameCiNavHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0057a implements Function4<b, d, l, Integer, Unit> {
        public static final C0057a C = new C0057a();

        public final void a(b bVar, d dVar, l lVar, int i) {
            Intrinsics.j(bVar, "$this$composable");
            Intrinsics.j(dVar, "it");
            if (o.L()) {
                o.U(-456610465, i, -1, "com.kakaopay.account.sameci.ComposableSingletons$SameCiNavHostKt.lambda-1.<anonymous> (SameCiNavHost.kt:96)");
            }
            C0980c.b(lVar, 0);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            a((b) obj, (d) obj2, (l) obj3, ((Number) obj4).intValue());
            return Unit.a;
        }
    }

    public final Function4<b, d, l, Integer, Unit> a() {
        return b;
    }
}
