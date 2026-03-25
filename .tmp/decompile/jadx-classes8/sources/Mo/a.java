package Mo;

import Lo.o;
import MA.d;
import com.kakao.talk.chatbot.model.AiChatBotUtterance;
import com.kakao.talk.chatbot.model.AiChatBotUtterances;
import com.kakao.talk.chatbot.model.Response;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import zg.w;

/* JADX INFO: compiled from: AiChatBotCommandModelMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a/\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0001*\u0004\u0018\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001*\b\u0012\u0004\u0012\u00020\t0\u0001¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0001*\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/kakao/talk/chatbot/model/AiChatBotRecommendedUtterance$Response;", "", "LLo/c;", "localCommandEntities", "c", "(Lcom/kakao/talk/chatbot/model/AiChatBotRecommendedUtterance$Response;Ljava/util/List;)Ljava/util/List;", "", "currentTime", "fallbackChannelIds", "LLo/o;", "a", "(Lcom/kakao/talk/chatbot/model/AiChatBotRecommendedUtterance$Response;JLjava/util/List;)Ljava/util/List;", "b", "(Ljava/util/List;)Ljava/util/List;", "", "useOrder", "Lzg/w;", "d", "(Ljava/util/List;Z)Ljava/util/List;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {

    /* JADX INFO: renamed from: Mo.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0079a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Long.valueOf(((w) t2).i()), Long.valueOf(((w) t).i()));
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(((w) t).j(), ((w) t2).j());
        }
    }

    public static final List<o> a(Response response, long j, List<Long> list) {
        Intrinsics.j(list, "fallbackChannelIds");
        if (response == null || response.b().isEmpty()) {
            List<Long> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(o.INSTANCE.a(((Number) it.next()).longValue(), j));
            }
            return arrayList;
        }
        List<AiChatBotUtterances> listB = response.b();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listB, 10));
        for (AiChatBotUtterances aiChatBotUtterances : listB) {
            arrayList2.add(new o(aiChatBotUtterances.getChannelId(), aiChatBotUtterances.getTtl(), j));
        }
        return arrayList2;
    }

    public static final List<Long> b(List<o> list) {
        Intrinsics.j(list, "<this>");
        List<o> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((o) it.next()).getChannelId()));
        }
        return arrayList;
    }

    public static final List<Lo.c> c(Response response, List<Lo.c> list) {
        Object next;
        Intrinsics.j(response, "<this>");
        Intrinsics.j(list, "localCommandEntities");
        List<AiChatBotUtterances> listB = response.b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB) {
            if (((AiChatBotUtterances) obj).e()) {
                arrayList.add(obj);
            }
        }
        ArrayList<AiChatBotUtterances> arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((AiChatBotUtterances) obj2).d() != null) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (AiChatBotUtterances aiChatBotUtterances : arrayList2) {
            List<AiChatBotUtterance> listD = aiChatBotUtterances.d();
            if (listD == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            List<AiChatBotUtterance> list2 = listD;
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            int i = 0;
            for (Object obj3 : list2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                AiChatBotUtterance aiChatBotUtterance = (AiChatBotUtterance) obj3;
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.e(((Lo.c) next).getId(), aiChatBotUtterance.getId())) {
                        break;
                    }
                }
                Lo.c cVar = (Lo.c) next;
                String id = aiChatBotUtterance.getId();
                String text = aiChatBotUtterance.getText();
                zg.b bVarA = zg.b.Companion.a(aiChatBotUtterance.getType());
                long channelId = aiChatBotUtterances.getChannelId();
                long lastUsedAt = cVar != null ? cVar.getLastUsedAt() : 0L;
                String description = aiChatBotUtterance.getDescription();
                if (description == null) {
                    description = "";
                }
                arrayList4.add(new Lo.c(id, text, bVarA, channelId, i, lastUsedAt, description));
                i = i2;
            }
            l.addAll(arrayList3, arrayList4);
        }
        return arrayList3;
    }

    public static final List<w> d(List<Lo.c> list, boolean z) {
        Collection collectionEmptyList;
        if (list != null) {
            List<Lo.c> list2 = list;
            collectionEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (Lo.c cVar : list2) {
                collectionEmptyList.add(new w(cVar.getId(), cVar.getChannelId(), cVar.getType(), cVar.getText(), z ? Integer.valueOf(cVar.getOrder()) : null, cVar.getDescription(), cVar.getLastUsedAt()));
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        if (z) {
            return CollectionsKt.sortedWith(collectionEmptyList, new b());
        }
        Comparator comparatorThenComparing = new C0079a().thenComparing((Comparator) new d());
        Intrinsics.i(comparatorThenComparing, "thenComparing(...)");
        return CollectionsKt.sortedWith(collectionEmptyList, comparatorThenComparing);
    }
}
