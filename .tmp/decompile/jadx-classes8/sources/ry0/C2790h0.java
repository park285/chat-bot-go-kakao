package ry0;

import com.kakao.talk.bubble.multiphoto.MultiPhotoAttachment;
import com.kakao.talk.db.model.chatlog.c;
import com.kakao.talk.db.model.chatlog.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.AbstractIterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.i;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: renamed from: hs.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MultiContentChatLogHelper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001b\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004\"\u0015\u0010\u000b\u001a\u00020\b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\t\u0010\n\"\u0015\u0010\u000f\u001a\u00020\f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0004\"\u001b\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0004\"\u001b\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/c;", "", "", "e", "(Lcom/kakao/talk/db/model/chatlog/c;)Ljava/util/List;", "thumbnailUrls", "f", "tokens", "", "g", "(Lcom/kakao/talk/db/model/chatlog/c;)Z", "isMultiContent", "", "c", "(Lcom/kakao/talk/db/model/chatlog/c;)I", "multiContentCount", "a", "contentFileKeys", "d", "thumbnailFileKeys", "", "Lhs/e;", "b", "(Lcom/kakao/talk/db/model/chatlog/c;)Ljava/lang/Iterable;", "contentIterable", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName
@SourceDebugExtension
public final class C2790h0 {

    /* JADX INFO: renamed from: hs.h0$a */
    /* JADX INFO: compiled from: MultiContentChatLogHelper.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\b¨\u0006\f"}, d2 = {"hs/h0$a", "Lkotlin/collections/AbstractIterator;", "Lhs/e;", "", "a", "()V", "", "E", "I", "count", "F", "index", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AbstractIterator<ChatLogContent> {

        /* JADX INFO: renamed from: E, reason: from kotlin metadata */
        public final int count;

        /* JADX INFO: renamed from: F, reason: from kotlin metadata */
        public int index;
        public final /* synthetic */ c G;

        public a(c cVar) {
            this.G = cVar;
            this.count = ((m) cVar).G2();
        }

        public void a() {
            int i = this.index;
            if (i >= this.count) {
                d();
            } else {
                e(ChatLogContent.INSTANCE.a((m) this.G, i));
                this.index++;
            }
        }
    }

    /* JADX INFO: renamed from: hs.h0$b */
    /* JADX INFO: compiled from: Iterables.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005¸\u0006\u0000"}, d2 = {"kotlin/collections/CollectionsKt__IterablesKt$Iterable$1", "", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Iterable<ChatLogContent>, KMappedMarker {
        public final /* synthetic */ c C;

        public b(c cVar) {
            this.C = cVar;
        }

        @Override // java.lang.Iterable
        public Iterator<ChatLogContent> iterator() {
            return new a(this.C);
        }
    }

    public static final List<String> a(c cVar) {
        Intrinsics.j(cVar, "<this>");
        if (!(cVar instanceof m)) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        m mVar = (m) cVar;
        int iG2 = mVar.G2();
        for (int i = 0; i < iG2; i++) {
            String strZ2 = mVar.z2(i);
            if (strZ2 != null) {
                arrayList.add(strZ2);
            }
        }
        return arrayList;
    }

    public static final Iterable<ChatLogContent> b(c cVar) {
        Intrinsics.j(cVar, "<this>");
        return cVar instanceof m ? new b(cVar) : i.listOf(ChatLogContent.INSTANCE.b(cVar));
    }

    public static final int c(c cVar) {
        Intrinsics.j(cVar, "<this>");
        m mVar = cVar instanceof m ? (m) cVar : null;
        if (mVar != null) {
            return mVar.G2();
        }
        return 1;
    }

    public static final List<String> d(c cVar) {
        Intrinsics.j(cVar, "<this>");
        if (!(cVar instanceof m)) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        m mVar = (m) cVar;
        int iG2 = mVar.G2();
        for (int i = 0; i < iG2; i++) {
            String strJ2 = mVar.J2(i);
            if (strJ2 != null) {
                arrayList.add(strJ2);
            }
        }
        return arrayList;
    }

    public static final List<String> e(c cVar) {
        MultiPhotoAttachment multiPhotoAttachment;
        Intrinsics.j(cVar, "<this>");
        List<String> listI = null;
        m mVar = cVar instanceof m ? (m) cVar : null;
        if (mVar != null && (multiPhotoAttachment = mVar.getMultiPhotoAttachment()) != null) {
            listI = multiPhotoAttachment.i();
        }
        return listI == null ? CollectionsKt.emptyList() : listI;
    }

    public static final List<String> f(c cVar) {
        MultiPhotoAttachment multiPhotoAttachment;
        Intrinsics.j(cVar, "<this>");
        List<String> listK = null;
        m mVar = cVar instanceof m ? (m) cVar : null;
        if (mVar != null && (multiPhotoAttachment = mVar.getMultiPhotoAttachment()) != null) {
            listK = multiPhotoAttachment.k();
        }
        return listK == null ? CollectionsKt.emptyList() : listK;
    }

    public static final boolean g(c cVar) {
        Intrinsics.j(cVar, "<this>");
        return cVar instanceof m;
    }
}
