package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: cs.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EmoticonKeywordDictionaryEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\fB;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0013\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0014\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcs/j;", "", "", "keywordId", "", "keyword", "matchingTexts", "hintIcon", "relatedIds", "v", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "I", "c", "()I", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "d", "e", "f", "g", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1923j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int keywordId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String keyword;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String matchingTexts;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String hintIcon;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String relatedIds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String v;

    public C1923j(int i, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.j(str, "keyword");
        Intrinsics.j(str2, "matchingTexts");
        Intrinsics.j(str4, "relatedIds");
        this.keywordId = i;
        this.keyword = str;
        this.matchingTexts = str2;
        this.hintIcon = str3;
        this.relatedIds = str4;
        this.v = str5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getHintIcon() {
        return this.hintIcon;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getKeyword() {
        return this.keyword;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getKeywordId() {
        return this.keywordId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getMatchingTexts() {
        return this.matchingTexts;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getRelatedIds() {
        return this.relatedIds;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getV() {
        return this.v;
    }
}
