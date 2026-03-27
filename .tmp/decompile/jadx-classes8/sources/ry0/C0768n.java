package ry0;

import El0.d;
import Ry0.b;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.animation.c;
import androidx.compose.animation.g;
import androidx.compose.animation.h;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.B;
import androidx.lifecycle.s;
import androidx.navigation.n;
import androidx.navigation.q;
import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity;
import d5.p;
import f5.i;
import f5.k;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import ry0.AbstractC0762h;
import ry0.C0768n;
import ry0.C0878c;
import ry0.C0923I0;
import ry0.C0940Z;
import ry0.C0964m;
import ry0.C0994e;
import ry0.C1038z;
import ry0.C1578a;
import y0.D;
import y0.j;
import zl0.e;

/* JADX INFO: renamed from: J80.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiNavHost.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\u000f\u001a\u00020\u0006*\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0011\u001a\u00020\u0006*\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u0013\u0010\u0012\u001a\u00020\u0006*\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a5\u0010\u0017\u001a\u00020\u0006*\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u0019\u001a\u00020\u0006*\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0010\u001a\u0013\u0010\u001a\u001a\u00020\u0006*\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0013\u001a\u0013\u0010\u001b\u001a\u00020\u0006*\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0013\u001a\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001b\u0010\u001e\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006!²\u0006\u000e\u0010 \u001a\u0004\u0018\u00010\r8\nX\u008a\u0084\u0002"}, d2 = {"LJ80/q;", "viewModel", "Landroid/content/Intent;", "authIntent", "", "tokenTransactionId", "", "b", "(LJ80/q;Landroid/content/Intent;Ljava/lang/String;Landroidx/compose/runtime/l;I)V", "Landroidx/navigation/n;", "u", "()Landroidx/navigation/n;", "Landroidx/navigation/e;", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "sameCiAccountMeEntity", "q", "(Landroidx/navigation/e;Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;)V", "r", "p", "(Landroidx/navigation/e;)V", "nonMaskingSameCiAccountMeEntity", "", "fromInit", "s", "(Landroidx/navigation/e;Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;Z)V", "m", "o", "t", "l", "(Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;)Ljava/lang/String;", "v", "(Ljava/lang/String;)Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "previousSameCiAccountMeEntity", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0768n {

    /* JADX INFO: renamed from: J80.n$a */
    /* JADX INFO: compiled from: SameCiNavHost.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Function2<l, Integer, Unit> {
        public final /* synthetic */ p C;
        public final /* synthetic */ C0771q D;
        public final /* synthetic */ Intent E;
        public final /* synthetic */ Context F;
        public final /* synthetic */ String G;

        /* JADX INFO: renamed from: J80.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SameCiNavHost.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0058a implements Function4<x0.b, androidx.navigation.d, l, Integer, Unit> {
            public final /* synthetic */ C0771q C;
            public final /* synthetic */ p D;

            /* JADX INFO: renamed from: J80.n$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SameCiNavHost.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0059a extends FunctionReferenceImpl implements Function0<Unit> {
                public C0059a(Object obj) {
                    super(0, obj, C0768n.class, "navigateToDeRegisterContacts", "navigateToDeRegisterContacts(Landroidx/navigation/NavController;)V", 1);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m1invoke();
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m1invoke() {
                    C0768n.p((androidx.navigation.e) ((CallableReference) this).receiver);
                }
            }

            /* JADX INFO: renamed from: J80.n$a$a$b */
            /* JADX INFO: compiled from: SameCiNavHost.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<SameCiAccountMeEntity, Unit> {
                public b(Object obj) {
                    super(1, obj, C0768n.class, "navigateToDeRegisterPossible", "navigateToDeRegisterPossible(Landroidx/navigation/NavController;Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;)V", 1);
                }

                public final void a(SameCiAccountMeEntity sameCiAccountMeEntity) {
                    C0768n.r((androidx.navigation.e) ((CallableReference) this).receiver, sameCiAccountMeEntity);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((SameCiAccountMeEntity) obj);
                    return Unit.a;
                }
            }

            /* JADX INFO: renamed from: J80.n$a$a$c */
            /* JADX INFO: compiled from: SameCiNavHost.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<SameCiAccountMeEntity, Unit> {
                public c(Object obj) {
                    super(1, obj, C0768n.class, "navigateToDeRegisterImpossible", "navigateToDeRegisterImpossible(Landroidx/navigation/NavController;Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;)V", 1);
                }

                public final void a(SameCiAccountMeEntity sameCiAccountMeEntity) {
                    C0768n.q((androidx.navigation.e) ((CallableReference) this).receiver, sameCiAccountMeEntity);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((SameCiAccountMeEntity) obj);
                    return Unit.a;
                }
            }

            public C0058a(C0771q c0771q, p pVar) {
                this.C = c0771q;
                this.D = pVar;
            }

            public static final Unit c(p pVar, SameCiAccountMeEntity sameCiAccountMeEntity) {
                Intrinsics.j(sameCiAccountMeEntity, "it");
                C0768n.s(pVar, sameCiAccountMeEntity, null, true);
                return Unit.a;
            }

            public final void b(x0.b bVar, androidx.navigation.d dVar, l lVar, int i) {
                Intrinsics.j(bVar, "$this$composable");
                Intrinsics.j(dVar, "it");
                if (o.L()) {
                    o.U(-133267610, i, -1, "com.kakaopay.account.sameci.SameCiNavHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SameCiNavHost.kt:48)");
                }
                C0771q c0771q = this.C;
                p pVar = this.D;
                lVar.s(-555373759);
                boolean zP = lVar.P(pVar);
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new C0059a(pVar);
                    lVar.H(objN);
                }
                lVar.p();
                Function0 function0 = (KFunction) objN;
                p pVar2 = this.D;
                lVar.s(-555370559);
                boolean zP2 = lVar.P(pVar2);
                Object objN2 = lVar.N();
                if (zP2 || objN2 == l.a.a()) {
                    objN2 = new b(pVar2);
                    lVar.H(objN2);
                }
                lVar.p();
                Function1 function1 = (KFunction) objN2;
                p pVar3 = this.D;
                lVar.s(-555367293);
                boolean zP3 = lVar.P(pVar3);
                Object objN3 = lVar.N();
                if (zP3 || objN3 == l.a.a()) {
                    objN3 = new c(pVar3);
                    lVar.H(objN3);
                }
                lVar.p();
                Function1 function12 = (KFunction) objN3;
                lVar.s(-555363764);
                boolean zP4 = lVar.P(this.D);
                final p pVar4 = this.D;
                Object objN4 = lVar.N();
                if (zP4 || objN4 == l.a.a()) {
                    objN4 = new Function1() { // from class: J80.m
                        public final Object invoke(Object obj) {
                            return C0768n.a.C0058a.c(pVar4, (SameCiAccountMeEntity) obj);
                        }
                    };
                    lVar.H(objN4);
                }
                lVar.p();
                C0878c.b(c0771q, function0, function1, function12, (Function1) objN4, lVar, 0);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                b((x0.b) obj, (androidx.navigation.d) obj2, (l) obj3, ((Number) obj4).intValue());
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: J80.n$a$b */
        /* JADX INFO: compiled from: SameCiNavHost.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b implements Function4<x0.b, androidx.navigation.d, l, Integer, Unit> {
            public final /* synthetic */ C0771q C;
            public final /* synthetic */ Intent D;
            public final /* synthetic */ Context E;
            public final /* synthetic */ p F;

            /* JADX INFO: renamed from: J80.n$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SameCiNavHost.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0060a extends AdaptedFunctionReference implements Function0<Unit> {
                public C0060a(Object obj) {
                    super(0, obj, C1578a.class, "onClickFinish", "onClickFinish(Landroid/content/Context;Ljava/lang/String;)V", 1);
                }

                public final void c() {
                    C1578a.e((Context) ((AdaptedFunctionReference) this).receiver, null, 1, null);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    c();
                    return Unit.a;
                }
            }

            public b(C0771q c0771q, Intent intent, Context context, p pVar) {
                this.C = c0771q;
                this.D = intent;
                this.E = context;
                this.F = pVar;
            }

            public static final SameCiAccountMeEntity d(u1<SameCiAccountMeEntity> u1Var) {
                return (SameCiAccountMeEntity) u1Var.getValue();
            }

            public static final Unit i(p pVar, u1 u1Var) {
                C0768n.m(pVar, d(u1Var));
                return Unit.a;
            }

            public static final Unit j(p pVar, SameCiAccountMeEntity sameCiAccountMeEntity, u1 u1Var, SameCiAccountMeEntity sameCiAccountMeEntity2) {
                Intrinsics.j(sameCiAccountMeEntity2, "it");
                C0768n.s(pVar, sameCiAccountMeEntity, d(u1Var), false);
                return Unit.a;
            }

            public final void c(x0.b bVar, androidx.navigation.d dVar, l lVar, int i) {
                Intrinsics.j(bVar, "$this$composable");
                Intrinsics.j(dVar, "navBackStackEntry");
                if (o.L()) {
                    o.U(264308957, i, -1, "com.kakaopay.account.sameci.SameCiNavHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SameCiNavHost.kt:63)");
                }
                Bundle bundleC = dVar.c();
                String string = bundleC != null ? bundleC.getString("entity") : null;
                if (Intrinsics.e(string, "{entity}")) {
                    string = null;
                }
                final SameCiAccountMeEntity sameCiAccountMeEntityV = C0768n.v(string);
                final u1 u1VarC = J3.a.c(dVar.h().j("secure_me", (Object) null), (B) null, (s.b) null, (CoroutineContext) null, lVar, 0, 7);
                C0771q c0771q = this.C;
                if (sameCiAccountMeEntityV == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Intent intent = this.D;
                Context context = this.E;
                lVar.s(-555327668);
                boolean zP = lVar.P(context);
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new C0060a(context);
                    lVar.H(objN);
                }
                Function0 function0 = (Function0) objN;
                lVar.p();
                lVar.s(-555324835);
                boolean zP2 = lVar.P(this.F) | lVar.r(u1VarC);
                final p pVar = this.F;
                Object objN2 = lVar.N();
                if (zP2 || objN2 == l.a.a()) {
                    objN2 = new Function0() { // from class: J80.o
                        public final Object invoke() {
                            return C0768n.a.b.i(pVar, u1VarC);
                        }
                    };
                    lVar.H(objN2);
                }
                Function0 function02 = (Function0) objN2;
                lVar.p();
                lVar.s(-555318471);
                boolean zP3 = lVar.P(this.F) | lVar.P(sameCiAccountMeEntityV) | lVar.r(u1VarC);
                final p pVar2 = this.F;
                Object objN3 = lVar.N();
                if (zP3 || objN3 == l.a.a()) {
                    objN3 = new Function1() { // from class: J80.p
                        public final Object invoke(Object obj) {
                            return C0768n.a.b.j(pVar2, sameCiAccountMeEntityV, u1VarC, (SameCiAccountMeEntity) obj);
                        }
                    };
                    lVar.H(objN3);
                }
                lVar.p();
                C0923I0.H(c0771q, sameCiAccountMeEntityV, intent, function0, function02, (Function1) objN3, lVar, 0);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                c((x0.b) obj, (androidx.navigation.d) obj2, (l) obj3, ((Number) obj4).intValue());
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: J80.n$a$c */
        /* JADX INFO: compiled from: SameCiNavHost.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class c implements Function4<x0.b, androidx.navigation.d, l, Integer, Unit> {
            public final /* synthetic */ C0771q C;
            public final /* synthetic */ Intent D;
            public final /* synthetic */ p E;

            /* JADX INFO: renamed from: J80.n$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SameCiNavHost.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0061a extends AdaptedFunctionReference implements Function0<Unit> {
                public C0061a(Object obj) {
                    super(0, obj, C0768n.class, "navigateToAnotherAccountNonMasking", "navigateToAnotherAccountNonMasking(Landroidx/navigation/NavController;Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;)V", 1);
                }

                public final void c() {
                    C0768n.n((p) ((AdaptedFunctionReference) this).receiver, null, 1, null);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    c();
                    return Unit.a;
                }
            }

            public c(C0771q c0771q, Intent intent, p pVar) {
                this.C = c0771q;
                this.D = intent;
                this.E = pVar;
            }

            public final void a(x0.b bVar, androidx.navigation.d dVar, l lVar, int i) {
                Intrinsics.j(bVar, "$this$composable");
                Intrinsics.j(dVar, "navBackStackEntry");
                if (o.L()) {
                    o.U(-96150754, i, -1, "com.kakaopay.account.sameci.SameCiNavHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SameCiNavHost.kt:85)");
                }
                Bundle bundleC = dVar.c();
                SameCiAccountMeEntity sameCiAccountMeEntityV = C0768n.v(bundleC != null ? bundleC.getString("entity") : null);
                if (sameCiAccountMeEntityV == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                C0771q c0771q = this.C;
                Intent intent = this.D;
                p pVar = this.E;
                lVar.s(-555286777);
                boolean zP = lVar.P(pVar);
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new C0061a(pVar);
                    lVar.H(objN);
                }
                lVar.p();
                C0940Z.v(c0771q, intent, sameCiAccountMeEntityV, (Function0) objN, lVar, 0);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                a((x0.b) obj, (androidx.navigation.d) obj2, (l) obj3, ((Number) obj4).intValue());
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: J80.n$a$d */
        /* JADX INFO: compiled from: SameCiNavHost.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class d implements Function4<x0.b, androidx.navigation.d, l, Integer, Unit> {
            public final /* synthetic */ C0771q C;
            public final /* synthetic */ String D;

            public d(C0771q c0771q, String str) {
                this.C = c0771q;
                this.D = str;
            }

            public final void a(x0.b bVar, androidx.navigation.d dVar, l lVar, int i) {
                Intrinsics.j(bVar, "$this$composable");
                Intrinsics.j(dVar, "it");
                if (o.L()) {
                    o.U(-817070176, i, -1, "com.kakaopay.account.sameci.SameCiNavHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SameCiNavHost.kt:99)");
                }
                C0994e.e(this.C, this.D, lVar, 0);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                a((x0.b) obj, (androidx.navigation.d) obj2, (l) obj3, ((Number) obj4).intValue());
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: J80.n$a$e */
        /* JADX INFO: compiled from: SameCiNavHost.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class e implements Function4<x0.b, androidx.navigation.d, l, Integer, Unit> {
            public final /* synthetic */ C0771q C;
            public final /* synthetic */ p D;

            /* JADX INFO: renamed from: J80.n$a$e$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SameCiNavHost.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0062a extends AdaptedFunctionReference implements Function0<Unit> {
                public C0062a(Object obj) {
                    super(0, obj, p.class, "navigateUp", "navigateUp()Z", 8);
                }

                public final void c() {
                    ((p) ((AdaptedFunctionReference) this).receiver).d0();
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    c();
                    return Unit.a;
                }
            }

            public e(C0771q c0771q, p pVar) {
                this.C = c0771q;
                this.D = pVar;
            }

            public final void a(x0.b bVar, androidx.navigation.d dVar, l lVar, int i) {
                Intrinsics.j(bVar, "$this$composable");
                Intrinsics.j(dVar, "navBackStackEntry");
                if (o.L()) {
                    o.U(-1177529887, i, -1, "com.kakaopay.account.sameci.SameCiNavHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SameCiNavHost.kt:105)");
                }
                Bundle bundleC = dVar.c();
                String string = bundleC != null ? bundleC.getString("entity") : null;
                SameCiAccountMeEntity sameCiAccountMeEntityV = C0768n.v(Intrinsics.e(string, "{entity}") ? null : string);
                C0771q c0771q = this.C;
                p pVar = this.D;
                lVar.s(-555251313);
                boolean zP = lVar.P(pVar);
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new C0062a(pVar);
                    lVar.H(objN);
                }
                lVar.p();
                C0964m.d(c0771q, sameCiAccountMeEntityV, pVar, (Function0) objN, lVar, 0);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                a((x0.b) obj, (androidx.navigation.d) obj2, (l) obj3, ((Number) obj4).intValue());
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: J80.n$a$f */
        /* JADX INFO: compiled from: SameCiNavHost.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class f implements Function4<x0.b, androidx.navigation.d, l, Integer, Unit> {
            public final /* synthetic */ C0771q C;
            public final /* synthetic */ p D;
            public final /* synthetic */ Intent E;

            /* JADX INFO: renamed from: J80.n$a$f$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SameCiNavHost.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0063a extends AdaptedFunctionReference implements Function0<Unit> {
                public C0063a(Object obj) {
                    super(0, obj, p.class, "navigateUp", "navigateUp()Z", 8);
                }

                public final void c() {
                    ((p) ((AdaptedFunctionReference) this).receiver).d0();
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    c();
                    return Unit.a;
                }
            }

            /* JADX INFO: renamed from: J80.n$a$f$b */
            /* JADX INFO: compiled from: SameCiNavHost.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
                public b(Object obj) {
                    super(0, obj, C0768n.class, "navigateToDeRegister", "navigateToDeRegister(Landroidx/navigation/NavController;)V", 1);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m2invoke();
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m2invoke() {
                    C0768n.o((androidx.navigation.e) ((CallableReference) this).receiver);
                }
            }

            /* JADX INFO: renamed from: J80.n$a$f$c */
            /* JADX INFO: compiled from: SameCiNavHost.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {
                public c(Object obj) {
                    super(0, obj, C0768n.class, "navigateToNotice", "navigateToNotice(Landroidx/navigation/NavController;)V", 1);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m3invoke();
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m3invoke() {
                    C0768n.t((androidx.navigation.e) ((CallableReference) this).receiver);
                }
            }

            public f(C0771q c0771q, p pVar, Intent intent) {
                this.C = c0771q;
                this.D = pVar;
                this.E = intent;
            }

            public final void a(x0.b bVar, androidx.navigation.d dVar, l lVar, int i) {
                Intrinsics.j(bVar, "$this$composable");
                Intrinsics.j(dVar, "navBackStackEntry");
                if (o.L()) {
                    o.U(-1537989598, i, -1, "com.kakaopay.account.sameci.SameCiNavHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SameCiNavHost.kt:115)");
                }
                Bundle bundleC = dVar.c();
                String string = bundleC != null ? bundleC.getString("entity") : null;
                if (Intrinsics.e(string, "{entity}")) {
                    string = null;
                }
                SameCiAccountMeEntity sameCiAccountMeEntityV = C0768n.v(string);
                if (sameCiAccountMeEntityV == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                Bundle bundleC2 = dVar.c();
                String string2 = bundleC2 != null ? bundleC2.getString("nonMaskingEntity") : null;
                SameCiAccountMeEntity sameCiAccountMeEntityV2 = C0768n.v(Intrinsics.e(string2, "{nonMaskingEntity}") ? null : string2);
                C0771q c0771q = this.C;
                p pVar = this.D;
                SameCiAccountMeEntity sameCiAccountMeEntity = sameCiAccountMeEntityV2 == null ? sameCiAccountMeEntityV : sameCiAccountMeEntityV2;
                boolean z = sameCiAccountMeEntityV2 == null;
                Intent intent = this.E;
                lVar.s(-555215153);
                boolean zP = lVar.P(pVar);
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new C0063a(pVar);
                    lVar.H(objN);
                }
                Function0 function0 = (Function0) objN;
                lVar.p();
                p pVar2 = this.D;
                lVar.s(-555212775);
                boolean zP2 = lVar.P(pVar2);
                Object objN2 = lVar.N();
                if (zP2 || objN2 == l.a.a()) {
                    objN2 = new b(pVar2);
                    lVar.H(objN2);
                }
                lVar.p();
                Function0 function02 = (KFunction) objN2;
                p pVar3 = this.D;
                lVar.s(-555210219);
                boolean zP3 = lVar.P(pVar3);
                Object objN3 = lVar.N();
                if (zP3 || objN3 == l.a.a()) {
                    objN3 = new c(pVar3);
                    lVar.H(objN3);
                }
                lVar.p();
                C1038z.E(c0771q, pVar, sameCiAccountMeEntity, z, intent, function0, function02, (KFunction) objN3, lVar, 0);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                a((x0.b) obj, (androidx.navigation.d) obj2, (l) obj3, ((Number) obj4).intValue());
                return Unit.a;
            }
        }

        public a(p pVar, C0771q c0771q, Intent intent, Context context, String str) {
            this.C = pVar;
            this.D = c0771q;
            this.E = intent;
            this.F = context;
            this.G = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final g i(androidx.compose.animation.c cVar) {
            Intrinsics.j(cVar, "$this$NavHost");
            return androidx.compose.animation.f.o(j.n(300, 0, (D) null, 6, (Object) null), 0.0f, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final h j(androidx.compose.animation.c cVar) {
            Intrinsics.j(cVar, "$this$NavHost");
            return androidx.compose.animation.f.q(j.n(700, 0, (D) null, 6, (Object) null), 0.0f, 2, (Object) null);
        }

        public static final Unit k(C0771q c0771q, p pVar, Intent intent, Context context, String str, d5.o oVar) {
            Intrinsics.j(oVar, "$this$NavHost");
            i.b(oVar, AbstractC0762h.g.b.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, j1.c.c(-133267610, true, new C0058a(c0771q, pVar)), 126, (Object) null);
            i.b(oVar, AbstractC0762h.e.b.getRoute() + "/{entity}", (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, j1.c.c(264308957, true, new b(c0771q, intent, context, pVar)), 126, (Object) null);
            i.b(oVar, AbstractC0762h.c.b.getRoute() + "/{entity}", (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, j1.c.c(-96150754, true, new c(c0771q, intent, pVar)), 126, (Object) null);
            i.b(oVar, AbstractC0762h.b.b.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, C0755a.a.a(), 126, (Object) null);
            i.b(oVar, AbstractC0762h.d.b.getRoute(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, j1.c.c(-817070176, true, new d(c0771q, str)), 126, (Object) null);
            i.b(oVar, AbstractC0762h.a.b.getRoute() + "/{entity}", (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, j1.c.c(-1177529887, true, new e(c0771q, pVar)), 126, (Object) null);
            i.b(oVar, AbstractC0762h.f.b.getRoute() + "/{entity}/{nonMaskingEntity}", (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, j1.c.c(-1537989598, true, new f(c0771q, pVar, intent)), 126, (Object) null);
            return Unit.a;
        }

        public final void d(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1885661956, i, -1, "com.kakaopay.account.sameci.SameCiNavHost.<anonymous> (SameCiNavHost.kt:41)");
            }
            p pVar = this.C;
            String route = AbstractC0762h.g.b.getRoute();
            lVar.s(-742553377);
            Object objN = lVar.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new Function1() { // from class: J80.j
                    public final Object invoke(Object obj) {
                        return C0768n.a.i((c) obj);
                    }
                };
                lVar.H(objN);
            }
            Function1 function1 = (Function1) objN;
            lVar.p();
            lVar.s(-742551168);
            Object objN2 = lVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: J80.k
                    public final Object invoke(Object obj) {
                        return C0768n.a.j((c) obj);
                    }
                };
                lVar.H(objN2);
            }
            Function1 function12 = (Function1) objN2;
            lVar.p();
            lVar.s(-742543803);
            boolean zP = lVar.P(this.D) | lVar.P(this.C) | lVar.P(this.E) | lVar.P(this.F) | lVar.r(this.G);
            final C0771q c0771q = this.D;
            final p pVar2 = this.C;
            final Intent intent = this.E;
            final Context context = this.F;
            final String str = this.G;
            Object objN3 = lVar.N();
            if (zP || objN3 == aVar.a()) {
                Function1 function13 = new Function1() { // from class: J80.l
                    public final Object invoke(Object obj) {
                        return C0768n.a.k(c0771q, pVar2, intent, context, str, (d5.o) obj);
                    }
                };
                lVar.H(function13);
                objN3 = function13;
            }
            lVar.p();
            k.b(pVar, route, (androidx.compose.ui.d) null, (o1.c) null, (String) null, function1, function12, (Function1) null, (Function1) null, (Function1) objN3, lVar, 1769472, 412);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            d((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public static final void b(C0771q c0771q, Intent intent, String str, l lVar, final int i) {
        int i2;
        final C0771q c0771q2;
        final Intent intent2;
        final String str2;
        Intrinsics.j(c0771q, "viewModel");
        Intrinsics.j(intent, "authIntent");
        Intrinsics.j(str, "tokenTransactionId");
        l lVarA = lVar.A(29672650);
        if ((i & 6) == 0) {
            i2 = (lVarA.P(c0771q) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= lVarA.P(intent) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= lVarA.r(str) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i2 & 147) == 146 && lVarA.c()) {
            lVarA.m();
            c0771q2 = c0771q;
            intent2 = intent;
            str2 = str;
        } else {
            if (o.L()) {
                o.U(29672650, i2, -1, "com.kakaopay.account.sameci.SameCiNavHost (SameCiNavHost.kt:37)");
            }
            c0771q2 = c0771q;
            intent2 = intent;
            str2 = str;
            bg0.s.b(false, j1.c.e(1885661956, true, new a(f5.j.d(new q[0], lVarA, 0), c0771q2, intent2, (Context) lVarA.F(AndroidCompositionLocals_androidKt.g()), str2), lVarA, 54), lVarA, 48, 1);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: J80.i
                public final Object invoke(Object obj, Object obj2) {
                    return C0768n.c(c0771q2, intent2, str2, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit c(C0771q c0771q, Intent intent, String str, int i, l lVar, int i2) {
        b(c0771q, intent, str, lVar, G0.a(i | 1));
        return Unit.a;
    }

    public static final String l(SameCiAccountMeEntity sameCiAccountMeEntity) {
        if (sameCiAccountMeEntity == null) {
            return null;
        }
        b bVarG = e.a.g();
        bVarG.a();
        return bVarG.b(SameCiAccountMeEntity.INSTANCE.serializer(), sameCiAccountMeEntity);
    }

    public static final void m(androidx.navigation.e eVar, SameCiAccountMeEntity sameCiAccountMeEntity) {
        String strB;
        if (sameCiAccountMeEntity != null) {
            b bVarG = e.a.g();
            bVarG.a();
            strB = bVarG.b(SameCiAccountMeEntity.INSTANCE.serializer(), sameCiAccountMeEntity);
        } else {
            strB = null;
        }
        String str = strB;
        String strS = AbstractC0762h.a.b.getRoute() + "/{entity}";
        if (str != null) {
            strS = iy0.s.S(strS, "{entity}", str, false, 4, (Object) null);
        }
        androidx.navigation.e.b0(eVar, strS, (n) null, (q.a) null, 6, (Object) null);
    }

    public static /* synthetic */ void n(androidx.navigation.e eVar, SameCiAccountMeEntity sameCiAccountMeEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            sameCiAccountMeEntity = null;
        }
        m(eVar, sameCiAccountMeEntity);
    }

    public static final void o(androidx.navigation.e eVar) {
        androidx.navigation.e.b0(eVar, AbstractC0762h.d.b.getRoute(), (n) null, (q.a) null, 6, (Object) null);
    }

    public static final void p(androidx.navigation.e eVar) {
        androidx.navigation.e.b0(eVar, AbstractC0762h.b.b.getRoute(), u(), (q.a) null, 4, (Object) null);
    }

    public static final void q(androidx.navigation.e eVar, SameCiAccountMeEntity sameCiAccountMeEntity) {
        String strS = AbstractC0762h.c.b.getRoute() + "/{entity}";
        String strL = l(sameCiAccountMeEntity);
        if (strL != null) {
            strS = iy0.s.S(strS, "{entity}", strL, false, 4, (Object) null);
        }
        androidx.navigation.e.b0(eVar, strS, u(), (q.a) null, 4, (Object) null);
    }

    public static final void r(androidx.navigation.e eVar, SameCiAccountMeEntity sameCiAccountMeEntity) {
        String strS = AbstractC0762h.e.b.getRoute() + "/{entity}";
        String strL = l(sameCiAccountMeEntity);
        if (strL != null) {
            strS = iy0.s.S(strS, "{entity}", strL, false, 4, (Object) null);
        }
        androidx.navigation.e.b0(eVar, strS, u(), (q.a) null, 4, (Object) null);
    }

    public static final void s(androidx.navigation.e eVar, SameCiAccountMeEntity sameCiAccountMeEntity, SameCiAccountMeEntity sameCiAccountMeEntity2, boolean z) {
        String strB;
        String strB2 = null;
        if (sameCiAccountMeEntity != null) {
            b bVarG = e.a.g();
            bVarG.a();
            strB = bVarG.b(SameCiAccountMeEntity.INSTANCE.serializer(), sameCiAccountMeEntity);
        } else {
            strB = null;
        }
        if (sameCiAccountMeEntity2 != null) {
            b bVarG2 = e.a.g();
            bVarG2.a();
            strB2 = bVarG2.b(SameCiAccountMeEntity.INSTANCE.serializer(), sameCiAccountMeEntity2);
        }
        String strS = AbstractC0762h.f.b.getRoute() + "/{entity}/{nonMaskingEntity}";
        if (strB != null) {
            strS = iy0.s.S(strS, "{entity}", strB, false, 4, (Object) null);
        }
        String strS2 = strS;
        if (strB2 != null) {
            strS2 = iy0.s.S(strS2, "{nonMaskingEntity}", strB2, false, 4, (Object) null);
        }
        String str = strS2;
        if (z) {
            androidx.navigation.e.b0(eVar, str, u(), (q.a) null, 4, (Object) null);
        } else {
            androidx.navigation.e.b0(eVar, str, (n) null, (q.a) null, 6, (Object) null);
        }
    }

    public static final void t(androidx.navigation.e eVar) {
        eVar.B().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(d.a.c() == El0.b.Sandbox ? "https://sandbox-www.kakaopay.com/news/notice_detail?id=1521&page=1" : "https://www.kakaopay.com/news/notice_detail?id=3842&page=1")));
    }

    public static final n u() {
        return n.a.j(new n.a(), AbstractC0762h.g.b.getRoute(), true, false, 4, (Object) null).a();
    }

    public static final SameCiAccountMeEntity v(String str) {
        if (str == null) {
            return null;
        }
        b bVarG = e.a.g();
        bVarG.a();
        return (SameCiAccountMeEntity) bVarG.c(SameCiAccountMeEntity.INSTANCE.serializer(), str);
    }
}
