package cs;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: compiled from: FavoriteEmoticonEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\fB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\n¢\u0006\u0004\b\b\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\f\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcs/n;", "", "", "itemCode", "", "emotIdx", "itemResource", "v", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "LHM/w;", "(LHM/w;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "I", "()I", "c", "d", "e", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String itemCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int emotIdx;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String itemResource;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String v;

    /* JADX INFO: renamed from: cs.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FavoriteEmoticonEntity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006*\u00020\u0005¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcs/n$a;", "", "<init>", "()V", "", "Lcs/n;", "LHM/w;", "b", "(Ljava/util/List;)Ljava/util/List;", "a", "(Lcs/n;)LHM/w;", "", "TABLE_NAME", "Ljava/lang/String;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HM.w a(n nVar) {
            ItemResourceEntity itemResourceEntityA;
            Intrinsics.j(nVar, "<this>");
            if (nVar.getItemResource() == null || (itemResourceEntityA = ItemResourceEntity.INSTANCE.a(new JSONObject(nVar.getItemResource().toString()))) == null) {
                return null;
            }
            return itemResourceEntityA.h();
        }

        public final List<HM.w> b(List<n> list) {
            Intrinsics.j(list, "<this>");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                HM.w wVarA = n.INSTANCE.a((n) it.next());
                if (wVarA != null) {
                    arrayList.add(wVarA);
                }
            }
            return arrayList;
        }

        public Companion() {
        }
    }

    public n(String str, int i, String str2, String str3) {
        Intrinsics.j(str, "itemCode");
        this.itemCode = str;
        this.emotIdx = i;
        this.itemResource = str2;
        this.v = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getEmotIdx() {
        return this.emotIdx;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getItemCode() {
        return this.itemCode;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getItemResource() {
        return this.itemResource;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getV() {
        return this.v;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(HM.w wVar) {
        this(wVar.j(), wVar.n(), wVar.v().i().toString(), "");
        Intrinsics.j(wVar, "itemResource");
    }
}
