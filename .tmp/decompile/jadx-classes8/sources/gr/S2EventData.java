package gr;

import com.kakao.talk.core.tracker.data.model.S2EventRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: gr.d, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: S2EventData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lgr/d;", "", "Lcom/kakao/talk/core/tracker/data/model/S2EventRequest;", "s2Event", "", "", "idsForDelete", "<init>", "(Lcom/kakao/talk/core/tracker/data/model/S2EventRequest;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/core/tracker/data/model/S2EventRequest;", "b", "()Lcom/kakao/talk/core/tracker/data/model/S2EventRequest;", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class S2EventData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final S2EventRequest s2Event;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List<Long> idsForDelete;

    public S2EventData(S2EventRequest s2EventRequest, List<Long> list) {
        Intrinsics.j(s2EventRequest, "s2Event");
        Intrinsics.j(list, "idsForDelete");
        this.s2Event = s2EventRequest;
        this.idsForDelete = list;
    }

    public final List<Long> a() {
        return this.idsForDelete;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final S2EventRequest getS2Event() {
        return this.s2Event;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof S2EventData)) {
            return false;
        }
        S2EventData s2EventData = (S2EventData) other;
        return Intrinsics.e(this.s2Event, s2EventData.s2Event) && Intrinsics.e(this.idsForDelete, s2EventData.idsForDelete);
    }

    public int hashCode() {
        return (this.s2Event.hashCode() * 31) + this.idsForDelete.hashCode();
    }

    public String toString() {
        return "S2EventData(s2Event=" + this.s2Event + ", idsForDelete=" + this.idsForDelete + ")";
    }
}
