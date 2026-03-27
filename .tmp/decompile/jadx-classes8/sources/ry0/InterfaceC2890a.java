package ry0;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.v;
import com.kakao.talk.plusfriend.bubble.TchInteractiveBubbleHelper;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import ry0.d0;

/* JADX INFO: renamed from: kn.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Interactive.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lkn/a;", "", "Lkotlin/coroutines/CoroutineContext;", "a", "()Lkotlin/coroutines/CoroutineContext;", "ioDispatchers", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC2890a {

    /* JADX INFO: renamed from: kn.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Interactive.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0432a {
        public static CoroutineContext a(InterfaceC2890a interfaceC2890a) {
            return d0.b().plus(TchInteractiveBubbleHelper.a.j());
        }

        public static v b(InterfaceC2890a interfaceC2890a, Context context) {
            Intrinsics.j(context, "$receiver");
            if (context instanceof B) {
                return C.a((B) context);
            }
            B baseContext = ((ContextWrapper) context).getBaseContext();
            Intrinsics.h(baseContext, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            return C.a(baseContext);
        }
    }

    CoroutineContext a();
}
