package wn;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: wn.d, reason: from toString */
/* JADX INFO: compiled from: UniversalElementData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001c"}, d2 = {"Lwn/d;", "", "", "tid", "Lwn/f;", "layoutData", "", "Lwn/b;", "contentData", "<init>", "(Ljava/lang/String;Lwn/f;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Lwn/f;", "()Lwn/f;", "Ljava/util/Map;", "()Ljava/util/Map;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalElementData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String tid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final UniversalLayoutData layoutData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Map<String, UniversalContentData> contentData;

    public UniversalElementData(String str, UniversalLayoutData universalLayoutData, Map<String, UniversalContentData> map) {
        Intrinsics.j(str, "tid");
        Intrinsics.j(universalLayoutData, "layoutData");
        Intrinsics.j(map, "contentData");
        this.tid = str;
        this.layoutData = universalLayoutData;
        this.contentData = map;
    }

    public final Map<String, UniversalContentData> a() {
        return this.contentData;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final UniversalLayoutData getLayoutData() {
        return this.layoutData;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTid() {
        return this.tid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalElementData)) {
            return false;
        }
        UniversalElementData universalElementData = (UniversalElementData) other;
        return Intrinsics.e(this.tid, universalElementData.tid) && Intrinsics.e(this.layoutData, universalElementData.layoutData) && Intrinsics.e(this.contentData, universalElementData.contentData);
    }

    public int hashCode() {
        return (((this.tid.hashCode() * 31) + this.layoutData.hashCode()) * 31) + this.contentData.hashCode();
    }

    public String toString() {
        return "UniversalElementData(tid=" + this.tid + ", layoutData=" + this.layoutData + ", contentData=" + this.contentData + ")";
    }
}
