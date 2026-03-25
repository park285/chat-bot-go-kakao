package ws;

import android.content.Context;
import android.content.Intent;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.B;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import ws.b;

/* JADX INFO: compiled from: IDrawerCallBackup.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015JN\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00182\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\t0\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lws/b;", "", "", "recordingSessionId", "Lws/c;", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/B;", "lifecycleOwner", "", "a", "(Landroidx/lifecycle/B;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "e", "(Landroid/content/Context;)Landroid/content/Intent;", "", "throwable", "", "d", "(Ljava/lang/Throwable;)Z", "Landroidx/activity/ComponentActivity;", "activity", "Lkotlin/Function0;", "onProgress", "Lkotlin/Function1;", "Lws/d;", "onComplete", "needInvalidUserIdFile", "c", "(Landroidx/activity/ComponentActivity;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: IDrawerCallBackup.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object b(b bVar, ComponentActivity componentActivity, String str, Function0 function0, Function1 function1, boolean z, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: restoreRecordingData");
            }
            if ((i & 4) != 0) {
                function0 = new Function0() { // from class: ws.a
                    public final Object invoke() {
                        return b.a.c();
                    }
                };
            }
            Function0 function02 = function0;
            if ((i & 16) != 0) {
                z = false;
            }
            return bVar.c(componentActivity, str, function02, function1, z, continuation);
        }

        public static Unit c() {
            return Unit.a;
        }
    }

    void a(B lifecycleOwner);

    Object b(String str, Continuation<? super c> continuation);

    Object c(ComponentActivity componentActivity, String str, Function0<Unit> function0, Function1<? super d, Unit> function1, boolean z, Continuation<? super Unit> continuation);

    boolean d(Throwable throwable);

    Intent e(Context context);
}
