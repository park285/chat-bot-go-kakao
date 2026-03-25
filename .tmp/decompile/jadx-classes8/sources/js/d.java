package js;

import com.kakao.talk.database.SecondaryDatabase;
import cs.C1918e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import js.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.l;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChatLogMetaDaoHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\rJ\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0016\u001a\u00020\u000b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0014J%\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010\"\u001a\u00020\u000b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000eH\u0002¢\u0006\u0004\b\"\u0010\u0017R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010$¨\u0006&"}, d2 = {"Ljs/d;", "", "<init>", "()V", "", "chatId", "logId", "Ljs/e;", "f", "(JJ)Ljs/e;", "meta", "", "g", "(Ljs/e;)V", "", "metaList", "h", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "b", "(J)V", "logIds", "c", "(Ljava/util/List;)V", "a", "from", "to", "", "e", "(JJJ)I", "d", "(JJJ)Ljava/util/List;", "Lcs/e;", "entities", "j", "Ljs/b;", "Ljs/b;", "dao", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class d {
    public static final d a = new d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final b dao = SecondaryDatabase.INSTANCE.c().Q();
    public static final int c = 8;

    public final void a(long chatId) {
        dao.a(chatId);
    }

    public final void b(long logId) {
        dao.i(logId);
    }

    public final void c(List<Long> logIds) {
        Intrinsics.j(logIds, "logIds");
        dao.e(logIds);
    }

    public final List<e> d(long chatId, long from, long to) {
        List<C1918e> listF = dao.f(chatId, from, to);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listF) {
            if (((C1918e) obj).getContent().length() > 0) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            Long lValueOf = Long.valueOf(((C1918e) obj2).getLogId());
            Object arrayList2 = linkedHashMap.get(lValueOf);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(lValueOf, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            e eVarB = e.INSTANCE.b((List) ((Map.Entry) it.next()).getValue());
            if (eVarB != null) {
                arrayList3.add(eVarB);
            }
        }
        return arrayList3;
    }

    public final int e(long chatId, long from, long to) {
        return dao.c(chatId, from, to);
    }

    public final e f(long chatId, long logId) {
        List<C1918e> listH = dao.h(chatId, logId);
        if (listH.isEmpty()) {
            return null;
        }
        return e.INSTANCE.b(listH);
    }

    public final void g(e meta) {
        Intrinsics.j(meta, "meta");
        dao.g(meta.getChatLogId(), e.b.Legacy.getValue());
        j(meta.g());
    }

    public final Object h(List<e> list, Continuation<? super Unit> continuation) {
        List<e> list2 = list;
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            dao.g(((e) it.next()).getChatLogId(), e.b.Legacy.getValue());
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            l.addAll(arrayList, ((e) it2.next()).g());
        }
        j(arrayList);
        return Unit.a;
    }

    public final void i(e meta) {
        Intrinsics.j(meta, "meta");
        dao.g(meta.getChatLogId(), e.b.Legacy.getValue());
        j(meta.g());
    }

    public final void j(List<C1918e> entities) {
        for (C1918e c1918e : entities) {
            Long lValueOf = c1918e.getExtraRevision() > 0 ? Long.valueOf(c1918e.getExtraRevision()) : null;
            b bVar = dao;
            if (bVar.b(c1918e.getChatId(), c1918e.getLogId(), c1918e.getType(), c1918e.getContent(), c1918e.getExtra(), c1918e.getRevision(), lValueOf) == 0) {
                bVar.d(c1918e);
            }
        }
    }
}
