package cq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cq.n, reason: from toString */
/* JADX INFO: compiled from: OpenLinkCategoryName.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lcq/n;", "", "", "korean", "english", "japanese", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "loco-model_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OpenLinkCategoryName {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String korean;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String english;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String japanese;

    public OpenLinkCategoryName(String str, String str2, String str3) {
        this.korean = str;
        this.english = str2;
        this.japanese = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEnglish() {
        return this.english;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getJapanese() {
        return this.japanese;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getKorean() {
        return this.korean;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpenLinkCategoryName)) {
            return false;
        }
        OpenLinkCategoryName openLinkCategoryName = (OpenLinkCategoryName) other;
        return Intrinsics.e(this.korean, openLinkCategoryName.korean) && Intrinsics.e(this.english, openLinkCategoryName.english) && Intrinsics.e(this.japanese, openLinkCategoryName.japanese);
    }

    public int hashCode() {
        String str = this.korean;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.english;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.japanese;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "OpenLinkCategoryName(korean=" + this.korean + ", english=" + this.english + ", japanese=" + this.japanese + ")";
    }
}
