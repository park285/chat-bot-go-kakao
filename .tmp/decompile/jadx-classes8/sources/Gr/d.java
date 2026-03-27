package Gr;

import android.net.Uri;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WebSchemeFragmentResolver.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"LGr/d;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "c", "(Landroid/net/Uri;)Z", "LFr/c;", "a", "(Landroid/net/Uri;)LFr/c;", "Ljava/util/concurrent/atomic/AtomicReference;", "", "b", "Ljava/util/concurrent/atomic/AtomicReference;", "()Ljava/util/concurrent/atomic/AtomicReference;", "handlers", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class d {
    public static final d a = new d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final AtomicReference<List<Fr.c>> handlers = new AtomicReference<>();
    public static final int c = 8;

    public final Fr.c a(Uri uri) {
        Object next;
        Intrinsics.j(uri, "uri");
        List<Fr.c> list = handlers.get();
        Intrinsics.i(list, "get(...)");
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Fr.c) next).c(uri)) {
                break;
            }
        }
        return (Fr.c) next;
    }

    public final AtomicReference<List<Fr.c>> b() {
        return handlers;
    }

    public final boolean c(Uri uri) {
        Intrinsics.j(uri, "uri");
        List<Fr.c> list = handlers.get();
        Intrinsics.i(list, "get(...)");
        List<Fr.c> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((Fr.c) it.next()).c(uri)) {
                return true;
            }
        }
        return false;
    }
}
