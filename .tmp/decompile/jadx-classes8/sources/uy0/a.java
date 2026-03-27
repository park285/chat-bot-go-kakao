package uy0;

import android.content.Context;
import android.content.Intent;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.B;
import com.kakao.talk.drawer.error.DrawerModuleLoadFailedNoticeActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ws.b;
import ws.c;
import ws.d;

/* JADX INFO: compiled from: DummyCallBackup.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JJ\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00152\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000b0\u00172\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"LAs/a;", "Lws/b;", "<init>", "()V", "", "recordingSessionId", "Lws/c;", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/B;", "lifecycleOwner", "", "a", "(Landroidx/lifecycle/B;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "e", "(Landroid/content/Context;)Landroid/content/Intent;", "Landroidx/activity/ComponentActivity;", "activity", "Lkotlin/Function0;", "onProgress", "Lkotlin/Function1;", "Lws/d;", "onComplete", "", "needInvalidUserIdFile", "c", "(Landroidx/activity/ComponentActivity;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "throwable", "d", "(Ljava/lang/Throwable;)Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class a implements b {
    public static final a a = new a();

    @Override // ws.b
    public void a(B lifecycleOwner) {
        Intrinsics.j(lifecycleOwner, "lifecycleOwner");
    }

    @Override // ws.b
    public Object b(String str, Continuation<? super c> continuation) {
        return new c.Failed(null, 1, null);
    }

    @Override // ws.b
    public Object c(ComponentActivity componentActivity, String str, Function0<Unit> function0, Function1<? super d, Unit> function1, boolean z, Continuation<? super Unit> continuation) {
        return Unit.a;
    }

    @Override // ws.b
    public boolean d(Throwable throwable) {
        Intrinsics.j(throwable, "throwable");
        return false;
    }

    @Override // ws.b
    public Intent e(Context context) {
        Intrinsics.j(context, "context");
        return DrawerModuleLoadFailedNoticeActivity.INSTANCE.a(context);
    }
}
