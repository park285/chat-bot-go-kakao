package Gr;

import android.net.Uri;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WebSchemeResolver.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bR#\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, d2 = {"LGr/e;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "LFr/d;", "a", "(Landroid/net/Uri;)LFr/d;", "Ljava/util/concurrent/atomic/AtomicReference;", "", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "()Ljava/util/concurrent/atomic/AtomicReference;", "handlers", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class e {
    public static final e a = new e();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final AtomicReference<List<Fr.d>> handlers = new AtomicReference<>();
    public static final int c = 8;

    public final Fr.d a(Uri uri) {
        Object next;
        Intrinsics.j(uri, "uri");
        List<Fr.d> list = handlers.get();
        Intrinsics.i(list, "get(...)");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Fr.d) next).b(uri)) {
                break;
            }
        }
        return (Fr.d) next;
    }

    public final AtomicReference<List<Fr.d>> b() {
        return handlers;
    }
}
