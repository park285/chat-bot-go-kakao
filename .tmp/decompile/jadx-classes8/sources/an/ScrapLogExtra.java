package an;

import com.kakao.talk.bubble.log.LogItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: an.g, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ScrapLogExtra.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0012\u0010\n\"\u0004\b\u0019\u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, d2 = {"Lan/g;", "", "Lcom/kakao/talk/bubble/log/LogItem;", "logItem", "", "boostUrl", "rawScrapUrl", "<init>", "(Lcom/kakao/talk/bubble/log/LogItem;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/bubble/log/LogItem;", "b", "()Lcom/kakao/talk/bubble/log/LogItem;", "setLogItem", "(Lcom/kakao/talk/bubble/log/LogItem;)V", "Ljava/lang/String;", "setBoostUrl", "(Ljava/lang/String;)V", "c", "setRawScrapUrl", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ScrapLogExtra {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public LogItem logItem;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String boostUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String rawScrapUrl;

    public ScrapLogExtra(LogItem logItem, String str, String str2) {
        Intrinsics.j(logItem, "logItem");
        this.logItem = logItem;
        this.boostUrl = str;
        this.rawScrapUrl = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBoostUrl() {
        return this.boostUrl;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final LogItem getLogItem() {
        return this.logItem;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getRawScrapUrl() {
        return this.rawScrapUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScrapLogExtra)) {
            return false;
        }
        ScrapLogExtra scrapLogExtra = (ScrapLogExtra) other;
        return Intrinsics.e(this.logItem, scrapLogExtra.logItem) && Intrinsics.e(this.boostUrl, scrapLogExtra.boostUrl) && Intrinsics.e(this.rawScrapUrl, scrapLogExtra.rawScrapUrl);
    }

    public int hashCode() {
        int iHashCode = this.logItem.hashCode() * 31;
        String str = this.boostUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.rawScrapUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ScrapLogExtra(logItem=" + this.logItem + ", boostUrl=" + this.boostUrl + ", rawScrapUrl=" + this.rawScrapUrl + ")";
    }
}
