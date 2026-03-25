package kotlin;

import F0.n;
import U0.Z;
import Z80.r;
import androidx.compose.foundation.layout.v0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.ui.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.u;

/* JADX INFO: compiled from: SameCiTopBar.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aK\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LZ80/r;", "sameCiTopBarTiaraTracker", "", "navigationEnabled", "closeEnabled", "Lkotlin/Function0;", "", "onClickNavigation", "onClickClose", "d", "(LZ80/r;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class u {

    /* JADX INFO: compiled from: SameCiTopBar.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Function2<l, Integer, Unit> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ r D;
        public final /* synthetic */ Function0<Unit> E;

        public a(boolean z, r rVar, Function0<Unit> function0) {
            this.C = z;
            this.D = rVar;
            this.E = function0;
        }

        public static final Unit c(r rVar, Function0 function0) {
            rVar.c();
            function0.invoke();
            return Unit.a;
        }

        public final void b(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-1314451776, i, -1, "com.kakaopay.account.sameci.component.SameCiTopBar.<anonymous> (SameCiTopBar.kt:48)");
            }
            if (this.C) {
                lVar.s(-906457591);
                boolean zP = lVar.P(this.D) | lVar.r(this.E);
                final r rVar = this.D;
                final Function0<Unit> function0 = this.E;
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new Function0() { // from class: K80.t
                        public final Object invoke() {
                            return u.a.c(rVar, function0);
                        }
                    };
                    lVar.H(objN);
                }
                lVar.p();
                Z.a((Function0) objN, (d) null, false, (n) null, kotlin.a.a.a(), lVar, 24576, 14);
            }
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: SameCiTopBar.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Function3<v0, l, Integer, Unit> {
        public final /* synthetic */ boolean C;
        public final /* synthetic */ r D;
        public final /* synthetic */ Function0<Unit> E;

        public b(boolean z, r rVar, Function0<Unit> function0) {
            this.C = z;
            this.D = rVar;
            this.E = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(r rVar, Function0 function0) {
            rVar.b();
            function0.invoke();
            return Unit.a;
        }

        public final void b(v0 v0Var, l lVar, int i) {
            Intrinsics.j(v0Var, "$this$FitTopAppBar");
            if ((i & 17) == 16 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1916871788, i, -1, "com.kakaopay.account.sameci.component.SameCiTopBar.<anonymous> (SameCiTopBar.kt:31)");
            }
            if (this.C) {
                lVar.s(-906476613);
                boolean zP = lVar.P(this.D) | lVar.r(this.E);
                final r rVar = this.D;
                final Function0<Unit> function0 = this.E;
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new Function0() { // from class: K80.v
                        public final Object invoke() {
                            return u.b.c(rVar, function0);
                        }
                    };
                    lVar.H(objN);
                }
                lVar.p();
                Z.a((Function0) objN, (d) null, false, (n) null, kotlin.a.a.b(), lVar, 24576, 14);
            }
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            b((v0) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final Z80.r r21, boolean r22, boolean r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.l r26, final int r27, final int r28) {
        /*
            Method dump skipped, instruction units count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.u.d(Z80.r, boolean, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit e() {
        return Unit.a;
    }

    public static final Unit f() {
        return Unit.a;
    }

    public static final Unit g(r rVar, boolean z, boolean z2, Function0 function0, Function0 function02, int i, int i2, l lVar, int i3) {
        d(rVar, z, z2, function0, function02, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }
}
