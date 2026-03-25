package ry0;

import Cy0.a;
import Cy0.g;
import Kw0.h;
import android.content.Context;
import android.os.Looper;
import ix0.c;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.v;
import kotlin.collections.w;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineExceptionHandler;
import ry0.A0;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import ry0.N;
import ry0.O;
import ry0.ThreadFactoryC1087l;
import ry0.V0;
import ry0.i;
import ry0.q0;
import ry0.s0;

/* JADX INFO: renamed from: Zq.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CrashReporter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u0015($B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\b0 ¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R \u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u0011038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00104¨\u00066"}, d2 = {"LZq/c;", "LZq/i;", "<init>", "()V", "LZq/c$c$a;", "key", "LZq/c$c;", "reporter", "", "h", "(LZq/c$c$a;LZq/c$c;)V", "Landroid/content/Context;", "context", "", "userId", "f", "(Landroid/content/Context;J)V", "", "throwable", "", "from", "a", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "screen", "category", "state", "g", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "i", "(Ljava/lang/Throwable;)V", "j", "()LZq/i;", "Lkotlin/Function1;", "k", "()Lkotlin/jvm/functions/Function1;", "Lry0/q0;", "b", "Lry0/q0;", "dispatcher", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "c", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "exceptionHandler", "Lry0/M;", "d", "Lry0/M;", "scope", "", "e", "Ljava/util/Map;", "reporters", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "throwableToBeSent", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1560c implements InterfaceC1569i {
    public static final C1560c a = new C1560c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final q0 dispatcher;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final CoroutineExceptionHandler exceptionHandler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final ry0.M scope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Map<AbstractC0200c.a, AbstractC0200c> reporters;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final CopyOnWriteArrayList<Throwable> throwableToBeSent;
    public static final int g;

    /* JADX INFO: renamed from: Zq.c$a, reason: from toString */
    /* JADX INFO: compiled from: CrashReporter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\r\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\u001f\u0010\"¨\u0006%"}, d2 = {"LZq/c$a;", "", "", "installPkg", "packageName", "buildFlavor", "deviceId", "gitInfo", "webViewVersion", "", "isSystemUser", "isSubDevice", "isScopedStorage", "isAndroidUuidChanged", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "b", "e", "c", "f", "g", "Z", "j", "()Z", "h", "i", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CustomData {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String installPkg;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String packageName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String buildFlavor;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String deviceId;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final String gitInfo;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final String webViewVersion;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean isSystemUser;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean isSubDevice;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean isScopedStorage;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final boolean isAndroidUuidChanged;

        public CustomData(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3, boolean z4) {
            Intrinsics.j(str, "installPkg");
            Intrinsics.j(str2, "packageName");
            Intrinsics.j(str3, "buildFlavor");
            Intrinsics.j(str4, "deviceId");
            Intrinsics.j(str5, "gitInfo");
            Intrinsics.j(str6, "webViewVersion");
            this.installPkg = str;
            this.packageName = str2;
            this.buildFlavor = str3;
            this.deviceId = str4;
            this.gitInfo = str5;
            this.webViewVersion = str6;
            this.isSystemUser = z;
            this.isSubDevice = z2;
            this.isScopedStorage = z3;
            this.isAndroidUuidChanged = z4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getBuildFlavor() {
            return this.buildFlavor;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDeviceId() {
            return this.deviceId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getGitInfo() {
            return this.gitInfo;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getInstallPkg() {
            return this.installPkg;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CustomData)) {
                return false;
            }
            CustomData customData = (CustomData) other;
            return Intrinsics.e(this.installPkg, customData.installPkg) && Intrinsics.e(this.packageName, customData.packageName) && Intrinsics.e(this.buildFlavor, customData.buildFlavor) && Intrinsics.e(this.deviceId, customData.deviceId) && Intrinsics.e(this.gitInfo, customData.gitInfo) && Intrinsics.e(this.webViewVersion, customData.webViewVersion) && this.isSystemUser == customData.isSystemUser && this.isSubDevice == customData.isSubDevice && this.isScopedStorage == customData.isScopedStorage && this.isAndroidUuidChanged == customData.isAndroidUuidChanged;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getWebViewVersion() {
            return this.webViewVersion;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getIsAndroidUuidChanged() {
            return this.isAndroidUuidChanged;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getIsScopedStorage() {
            return this.isScopedStorage;
        }

        public int hashCode() {
            return (((((((((((((((((this.installPkg.hashCode() * 31) + this.packageName.hashCode()) * 31) + this.buildFlavor.hashCode()) * 31) + this.deviceId.hashCode()) * 31) + this.gitInfo.hashCode()) * 31) + this.webViewVersion.hashCode()) * 31) + Boolean.hashCode(this.isSystemUser)) * 31) + Boolean.hashCode(this.isSubDevice)) * 31) + Boolean.hashCode(this.isScopedStorage)) * 31) + Boolean.hashCode(this.isAndroidUuidChanged);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getIsSubDevice() {
            return this.isSubDevice;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getIsSystemUser() {
            return this.isSystemUser;
        }

        public String toString() {
            return "CustomData(installPkg=" + this.installPkg + ", packageName=" + this.packageName + ", buildFlavor=" + this.buildFlavor + ", deviceId=" + this.deviceId + ", gitInfo=" + this.gitInfo + ", webViewVersion=" + this.webViewVersion + ", isSystemUser=" + this.isSystemUser + ", isSubDevice=" + this.isSubDevice + ", isScopedStorage=" + this.isScopedStorage + ", isAndroidUuidChanged=" + this.isAndroidUuidChanged + ")";
        }
    }

    /* JADX INFO: renamed from: Zq.c$b */
    /* JADX INFO: compiled from: CrashReporter.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"LZq/c$b;", "LZq/i;", "<init>", "()V", "", "throwable", "", "f", "(Ljava/lang/Throwable;)V", "", "from", "a", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "", "", "b", "Ljava/util/Map;", "traceOccurrenceMap", "LCy0/a;", "c", "LCy0/a;", "mutex", "Lhx0/b;", "d", "Lhx0/b;", "processor", "LOw0/b;", "e", "LOw0/b;", "processorDisposable", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements InterfaceC1569i {
        public static final b a = new b();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final Map<String, Integer> traceOccurrenceMap = new LinkedHashMap();

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final a mutex = g.b(false, 1, (Object) null);

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static hx0.b<Throwable> processor;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public static Ow0.b processorDisposable;

        /* JADX INFO: renamed from: Zq.c$b$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: CrashReporter.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.reporter.CrashReporter$LimitedReporter$report$1", f = "CrashReporter.kt", l = {226}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public Object C;
            public Object D;
            public Object E;
            public Object F;
            public int G;
            public final /* synthetic */ Throwable H;
            public final /* synthetic */ String I;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(Throwable th, String str, Continuation<? super M> continuation) {
                super(2, continuation);
                this.H = th;
                this.I = str;
            }

            public static final Integer j(Throwable th, String str, String str2, Integer num) {
                if (num == null) {
                    C1560c.a.a(th, str);
                }
                return Integer.valueOf(kotlin.ranges.b.m((num != null ? num.intValue() : 0) + 1, Integer.MAX_VALUE));
            }

            public static final Integer l(Function2 function2, Object obj, Object obj2) {
                return (Integer) function2.invoke(obj, obj2);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new M(this.H, this.I, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                StackTraceElement[] stackTraceElementArr;
                a aVar;
                final Throwable th;
                final String str;
                Object objF = rx0.a.f();
                int i = this.G;
                try {
                    if (i == 0) {
                        ResultKt.b(obj);
                        StackTraceElement[] stackTrace = this.H.getStackTrace();
                        if (stackTrace == null) {
                            stackTrace = new StackTraceElement[0];
                        }
                        if (stackTrace.length == 0) {
                            return Unit.a;
                        }
                        a aVar2 = b.mutex;
                        Throwable th2 = this.H;
                        String str2 = this.I;
                        this.C = stackTrace;
                        this.D = aVar2;
                        this.E = th2;
                        this.F = str2;
                        this.G = 1;
                        if (aVar2.j((Object) null, this) == objF) {
                            return objF;
                        }
                        stackTraceElementArr = stackTrace;
                        aVar = aVar2;
                        th = th2;
                        str = str2;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str = (String) this.F;
                        th = (Throwable) this.E;
                        aVar = (a) this.D;
                        stackTraceElementArr = (StackTraceElement[]) this.C;
                        ResultKt.b(obj);
                    }
                    try {
                        String str3 = ((StackTraceElement) ArraysKt___ArraysKt.x0(stackTraceElementArr)).getFileName() + ":" + ((StackTraceElement) ArraysKt___ArraysKt.x0(stackTraceElementArr)).getLineNumber();
                        Map map = b.traceOccurrenceMap;
                        final Function2 function2 = new Function2() { // from class: Zq.e
                            public final Object invoke(Object obj2, Object obj3) {
                                return C1560c.b.M.j(th, str, (String) obj2, (Integer) obj3);
                            }
                        };
                        aVar.k((Object) null);
                    } catch (Throwable th3) {
                        aVar.k((Object) null);
                        throw th3;
                    }
                } catch (Throwable unused) {
                }
                b.processor = null;
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public static final synchronized hx0.b<Throwable> g() {
            hx0.b<Throwable> bVarE0;
            try {
                Ow0.b bVar = processorDisposable;
                if (bVar != null && !bVar.isDisposed()) {
                    bVar.dispose();
                }
                bVarE0 = hx0.b.e0();
                h hVarJ = bVarE0.n(500L, TimeUnit.MILLISECONDS).J(Nw0.a.a(Looper.getMainLooper(), true));
                Intrinsics.i(hVarJ, "observeOn(...)");
                processorDisposable = c.i(hVarJ, (Function1) null, (Function0) null, new Function1() { // from class: Zq.d
                    public final Object invoke(Object obj) {
                        return C1560c.b.h((Throwable) obj);
                    }
                }, 3, (Object) null);
                processor = bVarE0;
                Intrinsics.i(bVarE0, "also(...)");
            } catch (Throwable th) {
                throw th;
            }
            return bVarE0;
        }

        public static final Unit h(Throwable th) {
            b bVar = a;
            Intrinsics.g(th);
            InterfaceC1569i.a.a(bVar, th, null, 2, null);
            return Unit.a;
        }

        @Override // ry0.InterfaceC1569i
        public void a(Throwable throwable, String from) {
            Intrinsics.j(throwable, "throwable");
            i.d(C1560c.scope, (CoroutineContext) null, (O) null, new M(throwable, from, null), 3, (Object) null);
        }

        public final void f(Throwable throwable) {
            Intrinsics.j(throwable, "throwable");
            hx0.b<Throwable> bVarG = processor;
            if (bVarG == null) {
                bVarG = g();
            }
            bVarG.b(throwable);
        }
    }

    /* JADX INFO: renamed from: Zq.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CrashReporter.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0019B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH ¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH ¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH ¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0018H\u0004¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, d2 = {"LZq/c$c;", "", "LZq/c$a;", "customData", "<init>", "(LZq/c$a;)V", "Landroid/content/Context;", "context", "", "userId", "", "b", "(Landroid/content/Context;J)V", "", "throwable", "", "from", "d", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "screen", "category", "state", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "a", "()Ljava/util/Map;", "LZq/c$a;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class AbstractC0200c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final CustomData customData;

        /* JADX INFO: renamed from: Zq.c$c$a */
        /* JADX INFO: compiled from: CrashReporter.kt */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"LZq/c$c$a;", "", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public interface a {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public AbstractC0200c() {
            CustomData customData = null;
            this(customData, 1, customData);
        }

        public static /* synthetic */ void e(AbstractC0200c abstractC0200c, Throwable th, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: report");
            }
            if ((i & 2) != 0) {
                str = null;
            }
            abstractC0200c.d(th, str);
        }

        public final Map<String, String> a() {
            if (this.customData == null) {
                return w.j();
            }
            Map mapC = v.c();
            mapC.put("installPkg", this.customData.getInstallPkg());
            mapC.put("flavor", this.customData.getBuildFlavor());
            mapC.put("deviceId", this.customData.getDeviceId());
            mapC.put("git", this.customData.getGitInfo());
            mapC.put("webviewVersion", this.customData.getWebViewVersion());
            mapC.put("isSystemUser", String.valueOf(this.customData.getIsSystemUser()));
            mapC.put("deviceType", this.customData.getIsSubDevice() ? "subDevice" : "mainDevice");
            mapC.put("packageName", this.customData.getPackageName());
            mapC.put("scopedStorage", String.valueOf(this.customData.getIsScopedStorage()));
            mapC.put("androidUuidChanged", String.valueOf(this.customData.getIsAndroidUuidChanged()));
            return v.b(mapC);
        }

        public abstract void b(Context context, long userId);

        public abstract void c(String screen, String category, String state);

        public abstract void d(Throwable throwable, String from);

        public AbstractC0200c(CustomData customData) {
            this.customData = customData;
        }

        public /* synthetic */ AbstractC0200c(CustomData customData, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : customData);
        }
    }

    /* JADX INFO: renamed from: Zq.c$d, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: CrashReporter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.reporter.CrashReporter$initialize$1", f = "CrashReporter.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Context D;
        public final /* synthetic */ long E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(Context context, long j, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = context;
            this.E = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            Collection collectionValues = C1560c.reporters.values();
            Context context = this.D;
            long j = this.E;
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ((AbstractC0200c) it.next()).b(context, j);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Zq.c$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: CrashReporter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.reporter.CrashReporter$recordTrail$1", f = "CrashReporter.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C1561e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ String D;
        public final /* synthetic */ String E;
        public final /* synthetic */ String F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1561e(String str, String str2, String str3, Continuation<? super C1561e> continuation) {
            super(2, continuation);
            this.D = str;
            this.E = str2;
            this.F = str3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1561e(this.D, this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            Collection collectionValues = C1560c.reporters.values();
            String str = this.D;
            String str2 = this.E;
            String str3 = this.F;
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ((AbstractC0200c) it.next()).c(str, str2, str3);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Zq.c$f, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: CrashReporter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.reporter.CrashReporter$report$1", f = "CrashReporter.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C1562f extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Throwable D;
        public final /* synthetic */ String E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1562f(Throwable th, String str, Continuation<? super C1562f> continuation) {
            super(2, continuation);
            this.D = th;
            this.E = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1562f(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            Collection collectionValues = C1560c.reporters.values();
            Throwable th = this.D;
            String str = this.E;
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                ((AbstractC0200c) it.next()).d(th, str);
            }
            if (!C1560c.throwableToBeSent.isEmpty()) {
                for (AbstractC0200c abstractC0200c : C1560c.reporters.values()) {
                    for (Throwable th2 : C1560c.throwableToBeSent) {
                        Intrinsics.g(th2);
                        abstractC0200c.d(th2, null);
                    }
                }
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Zq.c$g, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: CrashReporter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.core.reporter.CrashReporter$reportBlocking$1", f = "CrashReporter.kt", l = {}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class C1563g extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Throwable D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1563g(Throwable th, Continuation<? super C1563g> continuation) {
            super(2, continuation);
            this.D = th;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1563g(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            Collection collectionValues = C1560c.reporters.values();
            Throwable th = this.D;
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                AbstractC0200c.e((AbstractC0200c) it.next(), th, null, 2, null);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    static {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(new ThreadFactoryC1087l("crash_reporter", null, false, 6, null));
        Intrinsics.i(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        q0 q0VarC = s0.c(executorServiceNewCachedThreadPool);
        dispatcher = q0VarC;
        CoroutineExceptionHandler coroutineExceptionHandlerA = Y40.b.a();
        exceptionHandler = coroutineExceptionHandlerA;
        scope = N.a(V0.b((A0) null, 1, (Object) null).plus(q0VarC).plus(coroutineExceptionHandlerA));
        reporters = new LinkedHashMap();
        throwableToBeSent = new CopyOnWriteArrayList<>();
        g = 8;
    }

    public static final Unit l(Throwable th) {
        Intrinsics.j(th, "it");
        b.a.f(th);
        return Unit.a;
    }

    @Override // ry0.InterfaceC1569i
    public void a(Throwable throwable, String from) {
        Intrinsics.j(throwable, "throwable");
        i.d(scope, (CoroutineContext) null, (O) null, new C1562f(throwable, from, null), 3, (Object) null);
    }

    public final void f(Context context, long userId) {
        Intrinsics.j(context, "context");
        i.d(scope, (CoroutineContext) null, (O) null, new M(context, userId, null), 3, (Object) null);
    }

    public final void g(String screen, String category, String state) {
        Intrinsics.j(screen, "screen");
        Intrinsics.j(category, "category");
        Intrinsics.j(state, "state");
        i.d(scope, (CoroutineContext) null, (O) null, new C1561e(screen, category, state, null), 3, (Object) null);
    }

    public final void h(AbstractC0200c.a key, AbstractC0200c reporter) {
        Intrinsics.j(key, "key");
        Intrinsics.j(reporter, "reporter");
        reporters.put(key, reporter);
    }

    public final void i(Throwable throwable) {
        Intrinsics.j(throwable, "throwable");
        i.f((CoroutineContext) null, new C1563g(throwable, null), 1, (Object) null);
    }

    public final InterfaceC1569i j() {
        return b.a;
    }

    public final Function1<Throwable, Unit> k() {
        return new Function1() { // from class: Zq.b
            public final Object invoke(Object obj) {
                return C1560c.l((Throwable) obj);
            }
        };
    }
}
