package Ro;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatBotWelcomeMessageUiModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\b\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\f\u0010\u000b¨\u0006\r"}, d2 = {"LRo/m;", "LRo/e;", "", "bannerTitle", "bannerSubtitle", "botInfoUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m extends e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String bannerTitle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String bannerSubtitle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String botInfoUrl;

    public m(String str, String str2, String str3) {
        Intrinsics.j(str, "bannerTitle");
        Intrinsics.j(str2, "bannerSubtitle");
        Intrinsics.j(str3, "botInfoUrl");
        this.bannerTitle = str;
        this.bannerSubtitle = str2;
        this.botInfoUrl = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBannerSubtitle() {
        return this.bannerSubtitle;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBannerTitle() {
        return this.bannerTitle;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBotInfoUrl() {
        return this.botInfoUrl;
    }
}
