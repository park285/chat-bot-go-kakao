package ry0;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.kakao.talkx.os.ANRWatchHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ry0.InterfaceC1569i;

/* JADX INFO: renamed from: Zq.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ANRLogReporter.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0010"}, d2 = {"LZq/a;", "", "<init>", "()V", "", "isANRSendToCrashReporter", "", "c", "(Z)V", "Lcom/kakao/talkx/os/ANRWatchHelper$ANRCrashLogException;", "e", "b", "(Lcom/kakao/talkx/os/ANRWatchHelper$ANRCrashLogException;)V", "Lcom/kakao/talkx/os/ANRWatchHelper;", "Lcom/kakao/talkx/os/ANRWatchHelper;", "anrWatchHelper", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1558a {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static ANRWatchHelper anrWatchHelper;
    public static final C1558a a = new C1558a();
    public static final int c = 8;

    /* JADX INFO: renamed from: Zq.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ANRLogReporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class C0199a extends FunctionReferenceImpl implements Function1<ANRWatchHelper.ANRCrashLogException, Unit> {
        public C0199a(Object obj) {
            super(1, obj, C1558a.class, "onAppNotResponding", "onAppNotResponding(Lcom/kakao/talkx/os/ANRWatchHelper$ANRCrashLogException;)V", 0);
        }

        public final void a(ANRWatchHelper.ANRCrashLogException aNRCrashLogException) {
            Intrinsics.j(aNRCrashLogException, "p0");
            ((C1558a) ((CallableReference) this).receiver).b(aNRCrashLogException);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((ANRWatchHelper.ANRCrashLogException) obj);
            return Unit.a;
        }
    }

    public final void b(ANRWatchHelper.ANRCrashLogException e) {
        e.getMessage();
        e.getCause();
        InterfaceC1569i.a.a(C1560c.a.j(), e, null, 2, null);
        String message = e.getMessage();
        if (message != null) {
            FirebaseCrashlytics.getInstance().log(message);
        }
        Throwable cause = e.getCause();
        if (cause != null) {
            FirebaseCrashlytics.getInstance().recordException(cause);
        }
    }

    public final void c(boolean isANRSendToCrashReporter) {
        if (!isANRSendToCrashReporter) {
            ANRWatchHelper aNRWatchHelper = anrWatchHelper;
            if (aNRWatchHelper != null) {
                aNRWatchHelper.d();
            }
            anrWatchHelper = null;
            return;
        }
        ANRWatchHelper aNRWatchHelper2 = anrWatchHelper;
        if (aNRWatchHelper2 == null) {
            aNRWatchHelper2 = new ANRWatchHelper(0, 1, (DefaultConstructorMarker) null);
            anrWatchHelper = aNRWatchHelper2;
        }
        aNRWatchHelper2.b(new C0199a(this));
    }
}
