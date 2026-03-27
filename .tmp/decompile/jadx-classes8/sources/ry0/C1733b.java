package ry0;

import Kp.d;
import Yq.j;
import iy0.s;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.w;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import ry0.C1139f;
import ry0.InterfaceC1137e;
import t50.o;
import t50.p;
import uy0.g;
import uy0.i;

/* JADX INFO: renamed from: br.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MonitoringTiara.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JE\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0006*\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lbr/b;", "", "<init>", "()V", "Lbr/b$a;", "serverType", "", "serverAddress", "protocolOrPath", "", "responseTime", "", "isSuccess", "", "errorCode", "errorDescription", "", "f", "(Lbr/b$a;Ljava/lang/String;Ljava/lang/String;JZILjava/lang/String;)V", "b", "(Ljava/lang/String;)Ljava/lang/String;", "d", "(Ljava/lang/String;)Z", "Lt50/p;", "Lkotlin/Lazy;", "c", "()Lt50/p;", "tiaraTracker", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1733b {
    public static final C1733b a = new C1733b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy tiaraTracker = LazyKt__LazyJVMKt.b(new Function0() { // from class: br.a
        public final Object invoke() {
            return C1733b.e();
        }
    });
    public static final int c = 8;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: br.b$a */
    /* JADX INFO: compiled from: MonitoringTiara.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lbr/b$a;", "", "<init>", "(Ljava/lang/String;I)V", "LOCO", "BREWERY_TALK", "PILSNER", "ETC", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a LOCO = new a("LOCO", 0);
        public static final a BREWERY_TALK = new a("BREWERY_TALK", 1);
        public static final a PILSNER = new a("PILSNER", 2);
        public static final a ETC = new a("ETC", 3);

        private static final /* synthetic */ a[] $values() {
            return new a[]{LOCO, BREWERY_TALK, PILSNER, ETC};
        }

        static {
            a[] aVarArr$values = $values();
            $VALUES = aVarArr$values;
            $ENTRIES = EnumEntriesKt.a(aVarArr$values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: br.b$b, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: MonitoringTiara.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)J"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.tiara.MonitoringTiara$tiaraTracker$2$1$accountId$1", f = "MonitoringTiara.kt", l = {21}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Long>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return obj;
            }
            ResultKt.b(obj);
            g gVarInvoke = j.C.j().b().invoke();
            this.C = 1;
            Object objG = i.G(gVarInvoke, this);
            return objG == objF ? objF : objG;
        }

        public final Object invoke(ry0.M m, Continuation<? super Long> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public static final p e() {
        o.b bVar = new o.b();
        bVar.t(String.valueOf((Long) i.f((CoroutineContext) null, new M(null), 1, (Object) null))).w(1);
        p pVarQ = p.q("kakaotalk_clientmonitor.m.app", bVar.x());
        Intrinsics.i(pVarQ, "newInstance(...)");
        return pVarQ;
    }

    public final String b(String str) {
        return new Regex("/\\d+").l(s.S(str, "/android", "", false, 4, (Object) null), "/_");
    }

    public final p c() {
        return (p) tiaraTracker.getValue();
    }

    public final boolean d(String protocolOrPath) {
        return StringsKt__StringsKt.f0(protocolOrPath, "PING", false, 2, (Object) null) || StringsKt__StringsKt.f0(protocolOrPath, "SETST", false, 2, (Object) null) || StringsKt__StringsKt.f0(protocolOrPath, "/ping", false, 2, (Object) null) || StringsKt__StringsKt.f0(protocolOrPath, "/scrap/preview", false, 2, (Object) null) || StringsKt__StringsKt.f0(protocolOrPath, "/s2event/publish", false, 2, (Object) null);
    }

    public final void f(a serverType, String serverAddress, String protocolOrPath, long responseTime, boolean isSuccess, int errorCode, String errorDescription) {
        Intrinsics.j(serverType, "serverType");
        Intrinsics.j(serverAddress, "serverAddress");
        Intrinsics.j(protocolOrPath, "protocolOrPath");
        Intrinsics.j(errorDescription, "errorDescription");
        if (C1139f.a.b(InterfaceC1137e.b.COLLECT_NETWORK_ERRORS) && !d(protocolOrPath)) {
            Pair pairA = TuplesKt.a("phase", ArraysKt___ArraysKt.x0(d.INSTANCE.a().getPhaseName()));
            String lowerCase = serverType.name().toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
            Map mapP = w.p(new Pair[]{pairA, TuplesKt.a("serverType", lowerCase), TuplesKt.a("serverAddress", serverAddress), TuplesKt.a("protocolOrPath", b(protocolOrPath)), TuplesKt.a("responseTime", String.valueOf(responseTime)), TuplesKt.a("isSuccess", String.valueOf(isSuccess)), TuplesKt.a("errorCode", String.valueOf(errorCode))});
            c().H("TalkClientMonitor_DashBoard").page("TalkClientMonitor_DashBoard").customProps(mapP).customObjects(w.p(new Pair[]{TuplesKt.a("errorDescription", errorDescription)})).track();
        }
    }
}
