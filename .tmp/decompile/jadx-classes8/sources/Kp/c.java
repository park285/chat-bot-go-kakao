package Kp;

import android.annotation.SuppressLint;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoreInitializer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0018\u0010\u0003\u001a\u00020\u0000*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "LKp/b;", "b", "(LKp/b;)Landroid/content/Context;", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c {

    @SuppressLint({"StaticFieldLeak"})
    public static Context a;

    public static final Context b(b bVar) {
        Intrinsics.j(bVar, "<this>");
        Context context = a;
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("context can't be null");
    }
}
