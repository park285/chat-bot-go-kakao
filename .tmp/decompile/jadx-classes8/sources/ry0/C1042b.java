package ry0;

import M20.d;
import androidx.lifecycle.H;
import androidx.lifecycle.M;
import androidx.lifecycle.i0;
import com.kakao.talk.web.h;
import com.kakao.talk.web.l;
import f50.a;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: To.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TalkBotViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR&\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R#\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f0\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"LTo/b;", "Landroidx/lifecycle/i0;", "<init>", "()V", "", "f2", "Lcom/kakao/talk/web/h$a;", "C", "Lcom/kakao/talk/web/h$a;", "d2", "()Lcom/kakao/talk/web/h$a;", "g2", "(Lcom/kakao/talk/web/h$a;)V", "errorState", "Landroidx/lifecycle/M;", "Lf50/a;", "", "Lcom/kakao/talk/web/l$d;", "D", "Landroidx/lifecycle/M;", "_runJavascriptEvent", "Landroidx/lifecycle/H;", "e2", "()Landroidx/lifecycle/H;", "runJavascriptEvent", "E", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1042b extends i0 {

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int F = 8;
    public static final Lazy<List<l.d.b>> G = LazyKt__LazyJVMKt.b(new Function0() { // from class: To.a
        public final Object invoke() {
            return C1042b.b2();
        }
    });

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public h.a errorState;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final M<a<List<l.d>>> _runJavascriptEvent = new M<>();

    /* JADX INFO: renamed from: To.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TalkBotViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"LTo/b$a;", "", "<init>", "()V", "", "Lcom/kakao/talk/web/l$d$b;", "EMPTY_BODY_JAVASCRIPT$delegate", "Lkotlin/Lazy;", "b", "()Ljava/util/List;", "EMPTY_BODY_JAVASCRIPT", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List<l.d.b> b() {
            return (List) C1042b.G.getValue();
        }

        public Companion() {
        }
    }

    public static final List b2() {
        return i.listOf(new l.d.b(d.a()));
    }

    /* JADX INFO: renamed from: d2, reason: from getter */
    public final h.a getErrorState() {
        return this.errorState;
    }

    public final H<a<List<l.d>>> e2() {
        return this._runJavascriptEvent;
    }

    public final void f2() {
        this._runJavascriptEvent.q(new a(INSTANCE.b()));
    }

    public final void g2(h.a aVar) {
        this.errorState = aVar;
    }
}
