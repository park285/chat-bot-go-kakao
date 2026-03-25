package ry0;

import com.kakao.tiara.data.ActionKind;
import com.kakao.tiara.data.LogBuilder;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.i;
import kotlin.collections.v;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx0.a;
import ry0.AdvertisingId;
import ry0.C0814d;
import ry0.C0989d;
import ry0.M;
import ry0.N;
import ry0.O;
import ry0.d0;
import t50.o;
import t50.p;

/* JADX INFO: renamed from: Ep.r, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommerceTiara.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0002¨\u0006\u0004"}, d2 = {"LEp/r;", "", "a", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0636r {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final M b = N.a(d0.b());

    /* JADX INFO: renamed from: Ep.r$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CommerceTiara.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"LEp/r$a;", "", "<init>", "()V", "LEp/r$b;", "action", "", "contentsId", "", "c", "(LEp/r$b;Ljava/lang/String;)V", "Lt50/p;", "b", "()Lt50/p;", "tiaraTracker", "SERVICE_DOMAIN", "Ljava/lang/String;", "COMMERCE_TIARA_NAME", "COMMERCE_TIARA_PAGE", "COMMERCE_TIARA_SECTION", "CONTENTS_ID", "VIEW_IMP_CONTENTS", "Lry0/M;", "scope", "Lry0/M;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: Ep.r$a$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: CommerceTiara.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.commerce.util.CommerceTiara$Companion$track$1", f = "CommerceTiara.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ b D;
            public final /* synthetic */ String E;

            /* JADX INFO: renamed from: Ep.r$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CommerceTiara.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0016a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.Event.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.ViewImp.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(b bVar, String str, Continuation<? super M> continuation) {
                super(2, continuation);
                this.D = bVar;
                this.E = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new M(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objB;
                LogBuilder logBuilderCustomProps;
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                b bVar = this.D;
                String str = this.E;
                try {
                    Result.Companion companion = Result.D;
                    int i = C0016a.a[bVar.ordinal()];
                    if (i == 1) {
                        logBuilderCustomProps = C0636r.INSTANCE.b().F("mini_recommend").actionKind(ActionKind.ClickContent).customProps(v.f(TuplesKt.a("contentsId", str)));
                    } else {
                        if (i != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        logBuilderCustomProps = C0636r.INSTANCE.b().L("mini_recommend").customObjects(v.f(TuplesKt.a("viewimp_contents", i.listOf(v.f(TuplesKt.a("contentsId", str))))));
                    }
                    logBuilderCustomProps.page("mini_recommend").section("mini_recommend").track();
                    objB = Result.b(Unit.a);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.D;
                    objB = Result.b(ResultKt.a(th));
                }
                Result.e(objB);
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p b() {
            p pVarD = p.d("gift_mini.kakao.com");
            if (pVarD != null) {
                return pVarD;
            }
            o.b bVar = new o.b();
            Kp.b bVar2 = Kp.b.a;
            AdvertisingId advertisingIdA = C0814d.a(bVar2);
            bVar.t(String.valueOf(C0989d.a(bVar2).l())).u(advertisingIdA.c(true)).A(advertisingIdA.getLimitAdTrackingEnabled()).w(1);
            p pVarQ = p.q("gift_mini.kakao.com", bVar.x());
            Intrinsics.i(pVarQ, "let(...)");
            return pVarQ;
        }

        public final void c(b action, String contentsId) {
            Intrinsics.j(action, "action");
            Intrinsics.j(contentsId, "contentsId");
            i.d(C0636r.b, (CoroutineContext) null, (O) null, new M(action, contentsId, null), 3, (Object) null);
        }

        public Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Ep.r$b */
    /* JADX INFO: compiled from: CommerceTiara.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"LEp/r$b;", "", "<init>", "(Ljava/lang/String;I)V", "Event", "ViewImp", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b Event = new b("Event", 0);
        public static final b ViewImp = new b("ViewImp", 1);

        private static final /* synthetic */ b[] $values() {
            return new b[]{Event, ViewImp};
        }

        static {
            b[] bVarArr$values = $values();
            $VALUES = bVarArr$values;
            $ENTRIES = EnumEntriesKt.a(bVarArr$values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }
}
