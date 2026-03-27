package er;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: renamed from: er.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TracePageRepository.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\t\"\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u0003R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"Ler/b;", "", "<init>", "()V", "", "pageId", "", "c", "(Ljava/lang/String;)V", "", "excludedPageIds", "", "b", "([Ljava/lang/String;)Ljava/util/List;", "a", "Ljava/util/concurrent/LinkedBlockingDeque;", "Ljava/util/concurrent/LinkedBlockingDeque;", "pageDeque", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2043b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LinkedBlockingDeque<String> pageDeque = new LinkedBlockingDeque<>(5);

    public final void a() {
        this.pageDeque.clear();
    }

    public final List<String> b(String... excludedPageIds) {
        Intrinsics.j(excludedPageIds, "excludedPageIds");
        if (this.pageDeque.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.pageDeque.iterator();
        Intrinsics.i(it, "iterator(...)");
        while (it.hasNext()) {
            String next = it.next();
            if (!ArraysKt___ArraysKt.l0(excludedPageIds, next)) {
                Intrinsics.g(next);
                if (next.length() != 0 && (arrayList.isEmpty() || !Intrinsics.e(CollectionsKt.last(arrayList), next))) {
                    arrayList.add(next);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public final void c(String pageId) {
        Intrinsics.j(pageId, "pageId");
        if (StringsKt__StringsKt.z0(pageId) || Intrinsics.e(this.pageDeque.peek(), pageId) || Intrinsics.e(this.pageDeque.peekLast(), pageId)) {
            return;
        }
        if (this.pageDeque.remainingCapacity() <= 0) {
            this.pageDeque.poll();
        }
        this.pageDeque.offer(pageId);
    }
}
