package wn;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: wn.j, reason: from toString */
/* JADX INFO: compiled from: UniversalViewData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJZ\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b\u001f\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b%\u0010\u0011R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b&\u0010\u0011¨\u0006'"}, d2 = {"Lwn/j;", "", "", "tid", "Lwn/f;", "layoutData", "Lwn/b;", "contentData", "", "children", "validCid", "searchableTexts", "<init>", "(Ljava/lang/String;Lwn/f;Lwn/b;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "a", "(Ljava/lang/String;Lwn/f;Lwn/b;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lwn/j;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "b", "Lwn/f;", "e", "()Lwn/f;", "c", "Lwn/b;", "d", "()Lwn/b;", "Ljava/util/List;", "()Ljava/util/List;", "h", "f", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalViewData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String tid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final UniversalLayoutData layoutData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final UniversalContentData contentData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final List<UniversalViewData> children;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String validCid;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String searchableTexts;

    public UniversalViewData(String str, UniversalLayoutData universalLayoutData, UniversalContentData universalContentData, List<UniversalViewData> list, String str2, String str3) {
        Intrinsics.j(str, "tid");
        Intrinsics.j(universalLayoutData, "layoutData");
        this.tid = str;
        this.layoutData = universalLayoutData;
        this.contentData = universalContentData;
        this.children = list;
        this.validCid = str2;
        this.searchableTexts = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UniversalViewData b(UniversalViewData universalViewData, String str, UniversalLayoutData universalLayoutData, UniversalContentData universalContentData, List list, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = universalViewData.tid;
        }
        if ((i & 2) != 0) {
            universalLayoutData = universalViewData.layoutData;
        }
        if ((i & 4) != 0) {
            universalContentData = universalViewData.contentData;
        }
        if ((i & 8) != 0) {
            list = universalViewData.children;
        }
        if ((i & 16) != 0) {
            str2 = universalViewData.validCid;
        }
        if ((i & 32) != 0) {
            str3 = universalViewData.searchableTexts;
        }
        String str4 = str2;
        String str5 = str3;
        return universalViewData.a(str, universalLayoutData, universalContentData, list, str4, str5);
    }

    public final UniversalViewData a(String tid, UniversalLayoutData layoutData, UniversalContentData contentData, List<UniversalViewData> children, String validCid, String searchableTexts) {
        Intrinsics.j(tid, "tid");
        Intrinsics.j(layoutData, "layoutData");
        return new UniversalViewData(tid, layoutData, contentData, children, validCid, searchableTexts);
    }

    public final List<UniversalViewData> c() {
        return this.children;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final UniversalContentData getContentData() {
        return this.contentData;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final UniversalLayoutData getLayoutData() {
        return this.layoutData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalViewData)) {
            return false;
        }
        UniversalViewData universalViewData = (UniversalViewData) other;
        return Intrinsics.e(this.tid, universalViewData.tid) && Intrinsics.e(this.layoutData, universalViewData.layoutData) && Intrinsics.e(this.contentData, universalViewData.contentData) && Intrinsics.e(this.children, universalViewData.children) && Intrinsics.e(this.validCid, universalViewData.validCid) && Intrinsics.e(this.searchableTexts, universalViewData.searchableTexts);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSearchableTexts() {
        return this.searchableTexts;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTid() {
        return this.tid;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getValidCid() {
        return this.validCid;
    }

    public int hashCode() {
        int iHashCode = ((this.tid.hashCode() * 31) + this.layoutData.hashCode()) * 31;
        UniversalContentData universalContentData = this.contentData;
        int iHashCode2 = (iHashCode + (universalContentData == null ? 0 : universalContentData.hashCode())) * 31;
        List<UniversalViewData> list = this.children;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.validCid;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.searchableTexts;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "UniversalViewData(tid=" + this.tid + ", layoutData=" + this.layoutData + ", contentData=" + this.contentData + ", children=" + this.children + ", validCid=" + this.validCid + ", searchableTexts=" + this.searchableTexts + ")";
    }

    public /* synthetic */ UniversalViewData(String str, UniversalLayoutData universalLayoutData, UniversalContentData universalContentData, List list, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, universalLayoutData, (i & 4) != 0 ? null : universalContentData, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3);
    }
}
